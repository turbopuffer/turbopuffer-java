package com.turbopuffer.models.namespaces

import com.turbopuffer.core.JsonValue
import com.turbopuffer.errors.TurbopufferInvalidDataException
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.util.Base64
import kotlin.jvm.optionals.getOrNull

/**
 * Helpers for encoding and decoding dense vectors in turbopuffer's base64 wire format.
 *
 * ## Writes
 *
 * The API accepts a dense vector as a base64 string (standard alphabet, padded) of the vector's
 * little-endian f32 bytes. This is much smaller and faster to produce than a JSON array of numbers.
 * [Row.Builder.put] and [Columns.Builder.put] send a [FloatArray] for the `vector` attribute in
 * this format automatically. Use [Row.Builder.putVector] and [Columns.Builder.putVectors] for other
 * vector attributes. A [FloatArray] for any other attribute is sent as an array of numbers, as
 * `[]float` attributes require. [encode] produces the format directly.
 *
 * ## Queries
 *
 * Set [VectorEncoding.BASE64] as the `vector_encoding` of a query to have the server return vectors
 * as base64 strings instead of arrays of numbers. The server encodes each vector in its own dtype
 * (see [Dtype]), so decode with the dtype of the vector attribute:
 * ```java
 * NamespaceQueryResponse response = ns.query(NamespaceQueryParams.builder()
 *     .rankBy(RankBy.vector("vector", List.of(0.1f, 0.2f)))
 *     .topK(10)
 *     .includeAttributes("vector")
 *     .vectorEncoding(VectorEncoding.BASE64)
 *     .build());
 * float[] vector = Vectors.decode(response.rows().get().get(0).get("vector"));
 * ```
 */
object Vectors {

    /** The element type of a vector, which determines its base64 byte layout. */
    enum class Dtype(internal val bytesPerElement: Int) {
        /** 32-bit IEEE 754 float, 4 bytes little-endian per element. */
        F32(4),

        /** 16-bit IEEE 754 half-precision float, 2 bytes little-endian per element. */
        F16(2),

        /** Signed 8-bit integer, 1 byte per element. */
        I8(1),
    }

    /**
     * Encodes [vector] as a base64 string of its little-endian f32 bytes, the format the API
     * accepts for dense vectors on write.
     */
    @JvmStatic
    fun encode(vector: FloatArray): String {
        val buffer = ByteBuffer.allocate(vector.size * 4).order(ByteOrder.LITTLE_ENDIAN)
        buffer.asFloatBuffer().put(vector)
        return Base64.getEncoder().encodeToString(buffer.array())
    }

    /**
     * Decodes a vector returned by the API.
     *
     * [value] is either a base64 string, as returned when a query sets `vector_encoding` to
     * `base64`, or a JSON array of numbers, as returned by default. [dtype] is the vector's dtype,
     * and only matters for base64 strings.
     *
     * @throws TurbopufferInvalidDataException if [value] isn't a valid vector of [dtype].
     */
    @JvmStatic
    @JvmOverloads
    fun decode(value: JsonValue, dtype: Dtype = Dtype.F32): FloatArray {
        value.asString().getOrNull()?.let {
            return decode(it, dtype)
        }
        value.asArray().getOrNull()?.let { elements ->
            return FloatArray(elements.size) { i ->
                elements[i]
                    .asNumber()
                    .orElseThrow {
                        TurbopufferInvalidDataException(
                            "Vector element at index $i is not a number: ${elements[i]}"
                        )
                    }
                    .toFloat()
            }
        }
        throw TurbopufferInvalidDataException(
            "Vector is not a base64 string or an array of numbers: $value"
        )
    }

    /**
     * Decodes a vector returned by the API, either a base64 string or an array of numbers. See
     * [decode].
     */
    @JvmStatic
    @JvmOverloads
    fun decode(value: Vector, dtype: Dtype = Dtype.F32): FloatArray =
        value
            .string()
            .map { decode(it, dtype) }
            .orElseGet {
                value
                    .number()
                    .map { numbers -> FloatArray(numbers.size) { numbers[it].toFloat() } }
                    .orElseGet { decode(value._json().orElse(JsonValue.from(null)), dtype) }
            }

    /**
     * Decodes a base64 vector of the given [dtype], as returned when a query sets `vector_encoding`
     * to `base64`.
     *
     * @throws TurbopufferInvalidDataException if [base64] isn't valid base64, or its length isn't a
     *   multiple of the dtype's element size.
     */
    @JvmStatic
    @JvmOverloads
    fun decode(base64: String, dtype: Dtype = Dtype.F32): FloatArray {
        val bytes =
            try {
                Base64.getDecoder().decode(base64)
            } catch (e: IllegalArgumentException) {
                throw TurbopufferInvalidDataException("Vector is not valid base64", e)
            }
        if (bytes.size % dtype.bytesPerElement != 0) {
            throw TurbopufferInvalidDataException(
                "Vector of ${bytes.size} bytes is not a multiple of ${dtype.bytesPerElement} " +
                    "bytes for dtype $dtype"
            )
        }
        val buffer = ByteBuffer.wrap(bytes).order(ByteOrder.LITTLE_ENDIAN)
        return when (dtype) {
            Dtype.F32 -> FloatArray(bytes.size / 4).also { buffer.asFloatBuffer().get(it) }
            Dtype.F16 -> {
                val shorts = buffer.asShortBuffer()
                FloatArray(bytes.size / 2) { float16ToFloat(shorts.get(it)) }
            }
            Dtype.I8 -> FloatArray(bytes.size) { bytes[it].toFloat() }
        }
    }

    /** Converts IEEE 754 half-precision bits to a float (`Float.float16ToFloat` needs JDK 20). */
    private fun float16ToFloat(bits: Short): Float {
        val h = bits.toInt() and 0xffff
        val sign = (h and 0x8000) shl 16
        val exponent = (h ushr 10) and 0x1f
        val mantissa = h and 0x3ff
        return when (exponent) {
            0 -> {
                // Zero or subnormal: mantissa * 2^-24, exactly representable as a float.
                val magnitude = mantissa * (1.0f / (1 shl 24))
                if (sign != 0) -magnitude else magnitude
            }
            0x1f -> Float.fromBits(sign or 0x7f800000 or (mantissa shl 13))
            else -> Float.fromBits(sign or ((exponent + 112) shl 23) or (mantissa shl 13))
        }
    }
}
