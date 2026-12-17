package com.turbopuffer.models.namespaces

import com.turbopuffer.core.JsonString
import com.turbopuffer.core.JsonValue
import com.turbopuffer.core.jsonMapper
import com.turbopuffer.errors.TurbopufferInvalidDataException
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.util.Base64
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test

internal class VectorsTest {

    @Test
    fun encodeKnownValues() {
        assertThat(Vectors.encode(floatArrayOf(0.5f, -1.25f, 3.0f))).isEqualTo("AAAAPwAAoL8AAEBA")
        assertThat(Vectors.encode(floatArrayOf(1.0f))).isEqualTo("AACAPw==")
        assertThat(Vectors.encode(floatArrayOf(1.0f, 2.0f))).isEqualTo("AACAPwAAAEA=")
        assertThat(Vectors.encode(floatArrayOf())).isEqualTo("")
    }

    @Test
    fun rowBuilderEncodesFloatArray() {
        val row =
            Row.builder()
                .put("id", 1)
                .put("vector", floatArrayOf(0.5f, -1.25f, 3.0f))
                .put("floats", floatArrayOf(0.5f, 0.1f))
                .put("list", listOf(1.0, 2.0))
                .build()

        assertThat(row["vector"]).isEqualTo(JsonString.of("AAAAPwAAoL8AAEBA"))
        // A FloatArray for any other key, like a []float attribute, stays an array of numbers.
        assertThat(row["floats"]!!.asArray().get().map { it.asNumber().get().toFloat() })
            .containsExactly(0.5f, 0.1f)
        // Existing inputs serialize as before.
        assertThat(row["list"]).isEqualTo(JsonValue.from(listOf(1.0, 2.0)))
        assertThat(jsonMapper().writeValueAsString(row))
            .isEqualTo(
                """{"id":1,"vector":"AAAAPwAAoL8AAEBA","floats":[0.5,0.1],"list":[1.0,2.0]}"""
            )
    }

    @Test
    fun rowBuilderPutVector() {
        val row = Row.builder().putVector("image_vector", floatArrayOf(1.0f)).build()
        assertThat(row["image_vector"]).isEqualTo(JsonString.of("AACAPw=="))
    }

    @Test
    fun rowBuilderVector() {
        val row = Row.builder().put("id", 1).vector(floatArrayOf(1.0f, 2.0f)).build()
        assertThat(row["vector"]).isEqualTo(JsonString.of("AACAPwAAAEA="))
    }

    @Test
    fun rowBuilderPutAllEncodesFloatArray() {
        val row = Row.builder().putAll(mapOf("vector" to floatArrayOf(1.0f))).build()
        assertThat(row["vector"]).isEqualTo(JsonString.of("AACAPw=="))
    }

    @Test
    fun columnsBuilderEncodesFloatArrays() {
        val expected = listOf(JsonString.of("AACAPw=="), JsonString.of("AACAPwAAAEA="))
        val vectors = listOf(floatArrayOf(1.0f), floatArrayOf(1.0f, 2.0f))

        assertThat(Columns.builder().put("vector", vectors).build()["vector"]).isEqualTo(expected)
        assertThat(Columns.builder().put("vector", vectors.toTypedArray()).build()["vector"])
            .isEqualTo(expected)
        assertThat(Columns.builder().vector(vectors).build()["vector"]).isEqualTo(expected)
        assertThat(Columns.builder().vector(vectors.toTypedArray()).build()["vector"])
            .isEqualTo(expected)
        assertThat(Columns.builder().putAll(mapOf("vector" to vectors)).build()["vector"])
            .isEqualTo(expected)

        // Existing inputs serialize as before.
        assertThat(Columns.builder().put("vector", listOf(listOf(1.0, 2.0))).build()["vector"])
            .isEqualTo(listOf(JsonValue.from(listOf(1.0, 2.0))))
    }

    @Test
    fun columnsBuilderPutVectors() {
        val expected = listOf(JsonString.of("AACAPw=="), JsonString.of("AACAPwAAAEA="))
        val vectors = listOf(floatArrayOf(1.0f), floatArrayOf(1.0f, 2.0f))

        assertThat(Columns.builder().putVectors("image_vector", vectors).build()["image_vector"])
            .isEqualTo(expected)
        assertThat(
                Columns.builder()
                    .putVectors("image_vector", vectors.toTypedArray())
                    .build()["image_vector"]
            )
            .isEqualTo(expected)
    }

    @Test
    fun columnsBuilderKeepsOtherFloatArraysAsNumbers() {
        val vectors = arrayOf(floatArrayOf(0.5f), floatArrayOf(0.5f, 0.1f))
        val columns =
            Columns.builder().put("floats", vectors).put("floats2", vectors.asList()).build()

        assertThat(jsonMapper().writeValueAsString(columns["floats"]))
            .isEqualTo("[[0.5],[0.5,0.1]]")
        assertThat(columns["floats2"]).isEqualTo(columns["floats"])
    }

    @Test
    fun decodeF32() {
        val vector = floatArrayOf(0.5f, -1.25f, 3.0f, Float.MIN_VALUE, Float.MAX_VALUE, -0.0f)
        val encoded = Vectors.encode(vector)
        assertThat(Vectors.decode(encoded)).isEqualTo(vector)
        assertThat(Vectors.decode(encoded, Vectors.Dtype.F32)).isEqualTo(vector)
        assertThat(Vectors.decode(JsonString.of(encoded))).isEqualTo(vector)
        assertThat(Vectors.decode(Vector.ofString(encoded))).isEqualTo(vector)
        assertThat(Vectors.decode("AAAAPwAAoL8AAEBA")).isEqualTo(floatArrayOf(0.5f, -1.25f, 3.0f))
    }

    @Test
    fun decodeF32RoundTripThroughRow() {
        val vector = FloatArray(768) { it * 0.001f - 0.3f }
        val json = jsonMapper().writeValueAsString(Row.builder().vector(vector).build())
        val row = jsonMapper().readValue(json, Row::class.java)
        assertThat(Vectors.decode(row["vector"]!!)).isEqualTo(vector)
    }

    @Test
    fun decodeF16() {
        // 1.0, -2.0, 0.5, 65504 (max), smallest subnormal, -0.0, +inf, 0.0999755859375
        val halves =
            shortArrayOf(
                0x3c00,
                0xc000.toShort(),
                0x3800,
                0x7bff,
                0x0001,
                0x8000.toShort(),
                0x7c00,
                0x2e66,
            )
        val buffer = ByteBuffer.allocate(halves.size * 2).order(ByteOrder.LITTLE_ENDIAN)
        halves.forEach { buffer.putShort(it) }
        val encoded = Base64.getEncoder().encodeToString(buffer.array())

        assertThat(Vectors.decode(encoded, Vectors.Dtype.F16))
            .isEqualTo(
                floatArrayOf(
                    1.0f,
                    -2.0f,
                    0.5f,
                    65504.0f,
                    5.9604645e-8f,
                    -0.0f,
                    Float.POSITIVE_INFINITY,
                    0.0999755859375f,
                )
            )
        assertThat(Vectors.decode(JsonString.of(encoded), Vectors.Dtype.F16)[0]).isEqualTo(1.0f)

        // NaN
        assertThat(
                Vectors.decode(
                        Base64.getEncoder().encodeToString(byteArrayOf(0x00, 0x7e)),
                        Vectors.Dtype.F16,
                    )[0]
            )
            .isNaN()
    }

    @Test
    fun decodeI8() {
        val encoded = Base64.getEncoder().encodeToString(byteArrayOf(0, 1, -1, 127, -128))
        assertThat(Vectors.decode(encoded, Vectors.Dtype.I8))
            .isEqualTo(floatArrayOf(0f, 1f, -1f, 127f, -128f))
    }

    @Test
    fun decodeArray() {
        val value = JsonValue.from(listOf(0.5, -1.25, 3))
        assertThat(Vectors.decode(value)).isEqualTo(floatArrayOf(0.5f, -1.25f, 3.0f))
        // dtype doesn't affect arrays of numbers.
        assertThat(Vectors.decode(value, Vectors.Dtype.I8))
            .isEqualTo(floatArrayOf(0.5f, -1.25f, 3.0f))
        assertThat(Vectors.decode(Vector.ofNumber(listOf(0.5, 2.0))))
            .isEqualTo(floatArrayOf(0.5f, 2.0f))
    }

    @Test
    fun decodeInvalid() {
        assertThatThrownBy { Vectors.decode("AAAAPw=") }
            .isInstanceOf(TurbopufferInvalidDataException::class.java)
        assertThatThrownBy { Vectors.decode("not base64!") }
            .isInstanceOf(TurbopufferInvalidDataException::class.java)
        // 3 bytes isn't a whole number of f32 or f16 elements.
        assertThatThrownBy { Vectors.decode("AAAA") }
            .isInstanceOf(TurbopufferInvalidDataException::class.java)
        assertThatThrownBy { Vectors.decode("AAAA", Vectors.Dtype.F16) }
            .isInstanceOf(TurbopufferInvalidDataException::class.java)
        assertThatThrownBy { Vectors.decode(JsonValue.from(listOf("a"))) }
            .isInstanceOf(TurbopufferInvalidDataException::class.java)
        assertThatThrownBy { Vectors.decode(JsonValue.from(1)) }
            .isInstanceOf(TurbopufferInvalidDataException::class.java)
    }
}
