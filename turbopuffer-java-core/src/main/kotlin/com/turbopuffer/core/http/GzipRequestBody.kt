package com.turbopuffer.core.http

import java.io.ByteArrayOutputStream
import java.io.OutputStream
import java.util.zip.Deflater
import java.util.zip.GZIPOutputStream

/**
 * An [HttpRequestBody] that gzips [body] the first time it's needed, and reuses the compressed
 * bytes for every later attempt, so retries don't compress again.
 *
 * Compresses at [Deflater.BEST_SPEED]: on large write bodies that's several times faster than the
 * default level for only slightly larger output.
 */
internal class GzipRequestBody(private val body: HttpRequestBody) : HttpRequestBody {

    private val compressed: ByteArray by lazy {
        // JSON compresses to well under half its size; start there to avoid most regrowth.
        val bytes =
            ByteArrayOutputStream((body.contentLength() / 2).coerceIn(1024L, 1L shl 20).toInt())
        FastGzipOutputStream(bytes).use { body.writeTo(it) }
        bytes.toByteArray()
    }

    override fun writeTo(outputStream: OutputStream) = outputStream.write(compressed)

    override fun contentType(): String? = body.contentType()

    override fun contentLength(): Long = compressed.size.toLong()

    override fun repeatable(): Boolean = true

    override fun close() = body.close()

    private class FastGzipOutputStream(out: OutputStream) : GZIPOutputStream(out, 64 * 1024) {
        init {
            def.setLevel(Deflater.BEST_SPEED)
        }
    }

    companion object {
        /** Bodies at or below this many bytes aren't worth compressing. Matches the other SDKs. */
        internal const val MIN_SIZE = 1024L
    }
}
