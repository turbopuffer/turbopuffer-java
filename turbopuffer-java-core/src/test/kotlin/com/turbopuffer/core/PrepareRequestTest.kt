package com.turbopuffer.core

import com.turbopuffer.core.http.Headers
import com.turbopuffer.core.http.HttpClient
import com.turbopuffer.core.http.HttpMethod
import com.turbopuffer.core.http.HttpRequest
import com.turbopuffer.core.http.HttpRequestBody
import com.turbopuffer.core.http.QueryParams
import com.turbopuffer.core.http.json
import java.io.ByteArrayOutputStream
import java.io.OutputStream
import java.util.zip.GZIPInputStream
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.mockito.kotlin.mock

internal class PrepareRequestTest {

    private val params =
        object : Params {
            override fun _headers(): Headers = Headers.builder().build()

            override fun _queryParams(): QueryParams = QueryParams.builder().build()
        }

    private fun clientOptions(compression: Boolean): ClientOptions =
        ClientOptions.builder()
            .httpClient(mock<HttpClient>())
            .apiKey("tpuf_A1...")
            .baseUrl("https://example.com")
            .compression(compression)
            .build()

    private fun request(body: HttpRequestBody?): HttpRequest =
        HttpRequest.builder()
            .method(HttpMethod.POST)
            .baseUrl("https://example.com")
            .addPathSegments("v2", "namespaces", "ns")
            .apply { body?.let { body(it) } }
            .build()

    private fun largeJson(): Map<String, Any> =
        mapOf("upsert_rows" to (0 until 200).map { mapOf("id" to it, "text" to "row $it") })

    private fun HttpRequestBody.bytes(): ByteArray =
        ByteArrayOutputStream().also { writeTo(it) }.toByteArray()

    @Test
    fun prepare_compressionDisabled_doesNotCompressBody() {
        val body = json(jsonMapper(), largeJson())
        val prepared = request(body).prepare(clientOptions(compression = false), params)

        assertThat(prepared.headers.values("Accept-Encoding")).containsExactly("identity")
        assertThat(prepared.headers.values("Content-Encoding")).isEmpty()
        assertThat(prepared.body).isSameAs(body)
    }

    @Test
    fun prepare_compressionEnabled_gzipsLargeBody() {
        val body = json(jsonMapper(), largeJson())
        val uncompressed = body.bytes()
        val prepared = request(body).prepare(clientOptions(compression = true), params)

        assertThat(prepared.headers.values("Content-Encoding")).containsExactly("gzip")
        val preparedBody = prepared.body!!
        assertThat(preparedBody.contentType()).isEqualTo("application/json")
        assertThat(preparedBody.repeatable()).isTrue()
        val compressed = preparedBody.bytes()
        assertThat(compressed.size.toLong()).isEqualTo(preparedBody.contentLength())
        assertThat(compressed.size).isLessThan(uncompressed.size)
        assertThat(GZIPInputStream(compressed.inputStream()).readBytes()).isEqualTo(uncompressed)
    }

    @Test
    fun prepare_compressionEnabled_compressesOnceAcrossRetries() {
        val inner = json(jsonMapper(), largeJson())
        var writes = 0
        val body =
            object : HttpRequestBody by inner {
                override fun writeTo(outputStream: OutputStream) {
                    writes++
                    inner.writeTo(outputStream)
                }
            }
        val prepared = request(body).prepare(clientOptions(compression = true), params)

        val first = prepared.body!!.bytes()
        val second = prepared.body!!.bytes()

        assertThat(second).isEqualTo(first)
        assertThat(writes).isEqualTo(1)
    }

    @Test
    fun prepare_compressionEnabled_doesNotCompressSmallBody() {
        val body = json(jsonMapper(), mapOf("top_k" to 10))
        val prepared = request(body).prepare(clientOptions(compression = true), params)

        assertThat(prepared.headers.values("Content-Encoding")).isEmpty()
        assertThat(prepared.body).isSameAs(body)
    }

    @Test
    fun prepare_compressionEnabled_doesNotCompressNonRepeatableBody() {
        val inner = json(jsonMapper(), largeJson())
        val body =
            object : HttpRequestBody by inner {
                override fun repeatable(): Boolean = false
            }
        val prepared = request(body).prepare(clientOptions(compression = true), params)

        assertThat(prepared.headers.values("Content-Encoding")).isEmpty()
        assertThat(prepared.body).isSameAs(body)
    }

    @Test
    fun prepare_compressionEnabled_noBody() {
        val prepared = request(null).prepare(clientOptions(compression = true), params)

        assertThat(prepared.headers.values("Content-Encoding")).isEmpty()
        assertThat(prepared.body).isNull()
    }
}
