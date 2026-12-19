// File generated from our OpenAPI spec by Stainless.

package com.turbopuffer.core

import com.fasterxml.jackson.databind.json.JsonMapper
import com.turbopuffer.core.http.AsyncStreamResponse
import com.turbopuffer.core.http.Headers
import com.turbopuffer.core.http.HttpClient
import com.turbopuffer.core.http.LoggingHttpClient
import com.turbopuffer.core.http.PhantomReachableClosingHttpClient
import com.turbopuffer.core.http.QueryParams
import com.turbopuffer.core.http.RequestObserver
import com.turbopuffer.core.http.RespondAsyncHttpClient
import com.turbopuffer.core.http.RetryingHttpClient
import com.turbopuffer.core.http.TelemetryObserver
import com.turbopuffer.core.http.resolveTelemetryEnabled
import com.turbopuffer.core.http.telemetryBuffer
import java.time.Clock
import java.time.Duration
import java.util.Optional
import java.util.concurrent.Executor
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors
import java.util.concurrent.ThreadFactory
import java.util.concurrent.atomic.AtomicLong
import kotlin.jvm.optionals.getOrNull

/** A class representing the SDK client configuration. */
class ClientOptions
private constructor(
    private val originalHttpClient: HttpClient,
    /**
     * The HTTP client to use in the SDK.
     *
     * Use the one published in `turbopuffer-java-client-okhttp` or implement your own.
     *
     * This class takes ownership of the client and closes it when closed.
     */
    @get:JvmName("httpClient") val httpClient: HttpClient,
    /**
     * Whether to throw an exception if any of the Jackson versions detected at runtime are
     * incompatible with the SDK's minimum supported Jackson version (2.13.4).
     *
     * Defaults to true. Use extreme caution when disabling this option. There is no guarantee that
     * the SDK will work correctly when using an incompatible Jackson version.
     */
    @get:JvmName("checkJacksonVersionCompatibility") val checkJacksonVersionCompatibility: Boolean,
    /**
     * The Jackson JSON mapper to use for serializing and deserializing JSON.
     *
     * Defaults to [com.turbopuffer.core.jsonMapper]. The default is usually sufficient and rarely
     * needs to be overridden.
     */
    @get:JvmName("jsonMapper") val jsonMapper: JsonMapper,
    /**
     * The executor to use for running [AsyncStreamResponse.Handler] callbacks.
     *
     * Defaults to a dedicated cached thread pool.
     *
     * This class takes ownership of the executor. If it's an [ExecutorService], then it's shut down
     * when this class is closed or, on Java 9+, garbage collected. To keep using an executor
     * service elsewhere, pass `executorService::execute` instead, which is never shut down.
     */
    @get:JvmName("streamHandlerExecutor") val streamHandlerExecutor: Executor,
    /**
     * The interface to use for delaying execution, like during retries.
     *
     * This is primarily useful for using fake delays in tests.
     *
     * Defaults to real execution delays.
     *
     * This class takes ownership of the sleeper and closes it when closed.
     */
    @get:JvmName("sleeper") val sleeper: Sleeper,
    /**
     * The clock to use for operations that require timing, like retries.
     *
     * This is primarily useful for using a fake clock in tests.
     *
     * Defaults to [Clock.systemUTC].
     */
    @get:JvmName("clock") val clock: Clock,
    private val baseUrl: String?,
    /** Headers to send with the request. */
    @get:JvmName("headers") val headers: Headers,
    /** Query params to send with the request. */
    @get:JvmName("queryParams") val queryParams: QueryParams,
    /**
     * Whether to call `validate` on every response before returning it.
     *
     * Setting this to `true` is _not_ forwards compatible with new types from the API for existing
     * fields.
     *
     * Defaults to false, which means the shape of the response will not be validated upfront.
     * Instead, validation will only occur for the parts of the response that are accessed.
     */
    @get:JvmName("responseValidation") val responseValidation: Boolean,
    /**
     * Sets the maximum time allowed for various parts of an HTTP call's lifecycle, excluding
     * retries.
     *
     * Defaults to [Timeout.default].
     */
    @get:JvmName("timeout") val timeout: Timeout,
    /**
     * The maximum number of times to retry failed requests, with a short exponential backoff
     * between requests.
     *
     * Only the following error types are retried:
     * - Connection errors (for example, due to a network connectivity problem)
     * - 408 Request Timeout
     * - 409 Conflict
     * - 429 Rate Limit
     * - 5xx Internal
     *
     * The API may also explicitly instruct the SDK to retry or not retry a request.
     *
     * Defaults to 4.
     */
    @get:JvmName("maxRetries") val maxRetries: Int,
    /**
     * The level at which to log request and response information.
     *
     * [fromEnv] will set the level from environment variables. See [LogLevel.fromEnv].
     *
     * Defaults to [LogLevel.fromEnv].
     */
    @get:JvmName("logLevel") val logLevel: LogLevel,
    /** API key used for authentication. */
    @get:JvmName("apiKey") val apiKey: String,
    private val region: String?,
    private val defaultNamespace: String?,
    private val requestObserver: RequestObserver?,
    /**
     * Whether to compress requests and responses with gzip.
     *
     * Defaults to false. When the client is bandwidth constrained and not CPU limited you may want
     * to enable compression.
     */
    @get:JvmName("compression") val compression: Boolean,
    /**
     * Whether to send client-side request timings to turbopuffer, piggybacked on later requests.
     *
     * Defaults to the `TURBOPUFFER_TELEMETRY` environment variable, or false if it's unset.
     */
    @get:JvmName("telemetry") val telemetry: Boolean,
) {

    init {
        if (checkJacksonVersionCompatibility) {
            checkJacksonVersionCompatibility()
        }
    }

    /**
     * The base URL to use for every request.
     *
     * Defaults to the production environment: `https://{region}.turbopuffer.com`.
     */
    fun baseUrl(): String {
        var url = baseUrl ?: PRODUCTION_URL
        if (url.contains("{region}")) {
            // Builder ensures that region is not null if baseUrl contains {region}.
            url = url.replace("{region}", region!!)
        }
        return url
    }

    /** The turbopuffer region to use. */
    fun region(): Optional<String> = Optional.ofNullable(region)

    fun defaultNamespace(): Optional<String> = Optional.ofNullable(defaultNamespace)

    fun toBuilder() = Builder().from(this)

    companion object {

        const val PRODUCTION_URL = "https://{region}.turbopuffer.com"

        /**
         * Returns a mutable builder for constructing an instance of [ClientOptions].
         *
         * The following fields are required:
         * ```java
         * .httpClient()
         * .apiKey()
         * .region() (unless baseUrl is overridden)
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns options configured using system properties and environment variables.
         *
         * @see Builder.fromEnv
         */
        @JvmStatic fun fromEnv(): ClientOptions = builder().fromEnv().build()
    }

    /** A builder for [ClientOptions]. */
    class Builder internal constructor() {

        private var httpClient: HttpClient? = null
        private var checkJacksonVersionCompatibility: Boolean = true
        private var jsonMapper: JsonMapper = jsonMapper()
        private var streamHandlerExecutor: Executor? = null
        private var sleeper: Sleeper? = null
        private var clock: Clock = Clock.systemUTC()
        private var baseUrl: String? = null
        private var headers: Headers.Builder = Headers.builder()
        private var queryParams: QueryParams.Builder = QueryParams.builder()
        private var responseValidation: Boolean = false
        private var timeout: Timeout = Timeout.default()
        private var maxRetries: Int = 4
        private var logLevel: LogLevel = LogLevel.fromEnv()
        private var apiKey: String? = null
        private var region: String? = null
        private var defaultNamespace: String? = null
        private var requestObserver: RequestObserver? = null
        private var compression: Boolean = false
        private var telemetry: Boolean? = null

        @JvmSynthetic
        internal fun from(clientOptions: ClientOptions) = apply {
            httpClient = clientOptions.originalHttpClient
            checkJacksonVersionCompatibility = clientOptions.checkJacksonVersionCompatibility
            jsonMapper = clientOptions.jsonMapper
            streamHandlerExecutor = clientOptions.streamHandlerExecutor
            sleeper = clientOptions.sleeper
            clock = clientOptions.clock
            baseUrl = clientOptions.baseUrl
            headers = clientOptions.headers.toBuilder()
            queryParams = clientOptions.queryParams.toBuilder()
            responseValidation = clientOptions.responseValidation
            timeout = clientOptions.timeout
            maxRetries = clientOptions.maxRetries
            logLevel = clientOptions.logLevel
            apiKey = clientOptions.apiKey
            region = clientOptions.region
            defaultNamespace = clientOptions.defaultNamespace
            requestObserver = clientOptions.requestObserver
            compression = clientOptions.compression
            telemetry = clientOptions.telemetry
        }

        /**
         * The HTTP client to use in the SDK.
         *
         * Use the one published in `turbopuffer-java-client-okhttp` or implement your own.
         *
         * This class takes ownership of the client and closes it when closed.
         */
        fun httpClient(httpClient: HttpClient) = apply {
            this.httpClient = PhantomReachableClosingHttpClient(httpClient)
        }

        /**
         * Whether to throw an exception if any of the Jackson versions detected at runtime are
         * incompatible with the SDK's minimum supported Jackson version (2.13.4).
         *
         * Defaults to true. Use extreme caution when disabling this option. There is no guarantee
         * that the SDK will work correctly when using an incompatible Jackson version.
         */
        fun checkJacksonVersionCompatibility(checkJacksonVersionCompatibility: Boolean) = apply {
            this.checkJacksonVersionCompatibility = checkJacksonVersionCompatibility
        }

        /**
         * The Jackson JSON mapper to use for serializing and deserializing JSON.
         *
         * Defaults to [com.turbopuffer.core.jsonMapper]. The default is usually sufficient and
         * rarely needs to be overridden.
         */
        fun jsonMapper(jsonMapper: JsonMapper) = apply { this.jsonMapper = jsonMapper }

        /**
         * The executor to use for running [AsyncStreamResponse.Handler] callbacks.
         *
         * Defaults to a dedicated cached thread pool.
         *
         * This class takes ownership of the executor. If it's an [ExecutorService], then it's shut
         * down when this class is closed or, on Java 9+, garbage collected. To keep using an
         * executor service elsewhere, pass `executorService::execute` instead, which is never shut
         * down.
         */
        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor =
                if (streamHandlerExecutor is ExecutorService)
                    PhantomReachableExecutorService(streamHandlerExecutor)
                else streamHandlerExecutor
        }

        /**
         * The interface to use for delaying execution, like during retries.
         *
         * This is primarily useful for using fake delays in tests.
         *
         * Defaults to real execution delays.
         *
         * This class takes ownership of the sleeper and closes it when closed.
         */
        fun sleeper(sleeper: Sleeper) = apply { this.sleeper = PhantomReachableSleeper(sleeper) }

        /**
         * The clock to use for operations that require timing, like retries.
         *
         * This is primarily useful for using a fake clock in tests.
         *
         * Defaults to [Clock.systemUTC].
         */
        fun clock(clock: Clock) = apply { this.clock = clock }

        /**
         * The base URL to use for every request.
         *
         * Defaults to the production environment: `https://{region}.turbopuffer.com`.
         */
        fun baseUrl(baseUrl: String?) = apply { this.baseUrl = baseUrl }

        /** Alias for calling [Builder.baseUrl] with `baseUrl.orElse(null)`. */
        fun baseUrl(baseUrl: Optional<String>) = baseUrl(baseUrl.getOrNull())

        /**
         * Whether to call `validate` on every response before returning it.
         *
         * Setting this to `true` is _not_ forwards compatible with new types from the API for
         * existing fields.
         *
         * Defaults to false, which means the shape of the response will not be validated upfront.
         * Instead, validation will only occur for the parts of the response that are accessed.
         */
        fun responseValidation(responseValidation: Boolean) = apply {
            this.responseValidation = responseValidation
        }

        /**
         * Sets the maximum time allowed for various parts of an HTTP call's lifecycle, excluding
         * retries.
         *
         * Defaults to [Timeout.default].
         */
        fun timeout(timeout: Timeout) = apply { this.timeout = timeout }

        /**
         * Sets the maximum time allowed for a complete HTTP call, not including retries.
         *
         * See [Timeout.request] for more details.
         *
         * For fine-grained control, pass a [Timeout] object.
         */
        fun timeout(timeout: Duration) = timeout(Timeout.builder().request(timeout).build())

        /**
         * The maximum number of times to retry failed requests, with a short exponential backoff
         * between requests.
         *
         * Only the following error types are retried:
         * - Connection errors (for example, due to a network connectivity problem)
         * - 408 Request Timeout
         * - 409 Conflict
         * - 429 Rate Limit
         * - 5xx Internal
         *
         * The API may also explicitly instruct the SDK to retry or not retry a request.
         *
         * Defaults to 4.
         */
        fun maxRetries(maxRetries: Int) = apply { this.maxRetries = maxRetries }

        /**
         * The level at which to log request and response information.
         *
         * [fromEnv] will set the level from environment variables. See [LogLevel.fromEnv].
         *
         * Defaults to [LogLevel.fromEnv].
         */
        fun logLevel(logLevel: LogLevel) = apply { this.logLevel = logLevel }

        /** API key used for authentication. */
        fun apiKey(apiKey: String) = apply { this.apiKey = apiKey }

        /** The turbopuffer region to use. */
        fun region(region: String?) = apply { this.region = region }

        /** Alias for calling [Builder.region] with `region.orElse(null)`. */
        fun region(region: Optional<String>) = region(region.getOrNull())

        fun defaultNamespace(defaultNamespace: String?) = apply {
            this.defaultNamespace = defaultNamespace
        }

        /** Alias for calling [Builder.defaultNamespace] with `defaultNamespace.orElse(null)`. */
        fun defaultNamespace(defaultNamespace: Optional<String>) =
            defaultNamespace(defaultNamespace.getOrNull())

        /** Observes the requests the client makes, such as to record their timings. */
        @JvmSynthetic
        internal fun requestObserver(requestObserver: RequestObserver?) = apply {
            this.requestObserver = requestObserver
        }

        /**
         * Whether to compress requests and responses with gzip.
         *
         * Defaults to false. When the client is bandwidth constrained and not CPU limited you may
         * want to enable compression.
         */
        fun compression(compression: Boolean) = apply { this.compression = compression }

        /**
         * Whether to send client-side request timings to turbopuffer, piggybacked on later
         * requests.
         *
         * Defaults to the `TURBOPUFFER_TELEMETRY` environment variable, or false if it's unset.
         */
        fun telemetry(telemetry: Boolean) = apply { this.telemetry = telemetry }

        fun headers(headers: Headers) = apply {
            this.headers.clear()
            putAllHeaders(headers)
        }

        fun headers(headers: Map<String, Iterable<String>>) = apply {
            this.headers.clear()
            putAllHeaders(headers)
        }

        fun putHeader(name: String, value: String) = apply { headers.put(name, value) }

        fun putHeaders(name: String, values: Iterable<String>) = apply { headers.put(name, values) }

        fun putAllHeaders(headers: Headers) = apply { this.headers.putAll(headers) }

        fun putAllHeaders(headers: Map<String, Iterable<String>>) = apply {
            this.headers.putAll(headers)
        }

        fun replaceHeaders(name: String, value: String) = apply { headers.replace(name, value) }

        fun replaceHeaders(name: String, values: Iterable<String>) = apply {
            headers.replace(name, values)
        }

        fun replaceAllHeaders(headers: Headers) = apply { this.headers.replaceAll(headers) }

        fun replaceAllHeaders(headers: Map<String, Iterable<String>>) = apply {
            this.headers.replaceAll(headers)
        }

        fun removeHeaders(name: String) = apply { headers.remove(name) }

        fun removeAllHeaders(names: Set<String>) = apply { headers.removeAll(names) }

        fun queryParams(queryParams: QueryParams) = apply {
            this.queryParams.clear()
            putAllQueryParams(queryParams)
        }

        fun queryParams(queryParams: Map<String, Iterable<String>>) = apply {
            this.queryParams.clear()
            putAllQueryParams(queryParams)
        }

        fun putQueryParam(key: String, value: String) = apply { queryParams.put(key, value) }

        fun putQueryParams(key: String, values: Iterable<String>) = apply {
            queryParams.put(key, values)
        }

        fun putAllQueryParams(queryParams: QueryParams) = apply {
            this.queryParams.putAll(queryParams)
        }

        fun putAllQueryParams(queryParams: Map<String, Iterable<String>>) = apply {
            this.queryParams.putAll(queryParams)
        }

        fun replaceQueryParams(key: String, value: String) = apply {
            queryParams.replace(key, value)
        }

        fun replaceQueryParams(key: String, values: Iterable<String>) = apply {
            queryParams.replace(key, values)
        }

        fun replaceAllQueryParams(queryParams: QueryParams) = apply {
            this.queryParams.replaceAll(queryParams)
        }

        fun replaceAllQueryParams(queryParams: Map<String, Iterable<String>>) = apply {
            this.queryParams.replaceAll(queryParams)
        }

        fun removeQueryParams(key: String) = apply { queryParams.remove(key) }

        fun removeAllQueryParams(keys: Set<String>) = apply { queryParams.removeAll(keys) }

        fun timeout(): Timeout = timeout

        /**
         * Updates configuration using system properties and environment variables.
         *
         * See this table for the available options:
         *
         * |Setter   |System property      |Environment variable  |Required|Default value                       |
         * |---------|---------------------|----------------------|--------|------------------------------------|
         * |`apiKey` |`turbopuffer.apiKey` |`TURBOPUFFER_API_KEY` |true    |-                                   |
         * |`region` |`turbopuffer.region` |`TURBOPUFFER_REGION`  |false   |-                                   |
         * |`baseUrl`|`turbopuffer.baseUrl`|`TURBOPUFFER_BASE_URL`|true    |`"https://{region}.turbopuffer.com"`|
         *
         * System properties take precedence over environment variables.
         */
        fun fromEnv() = apply {
            logLevel(LogLevel.fromEnv())
            (System.getProperty("turbopuffer.baseUrl") ?: System.getenv("TURBOPUFFER_BASE_URL"))
                ?.let { baseUrl(it) }
            (System.getProperty("turbopuffer.apiKey") ?: System.getenv("TURBOPUFFER_API_KEY"))
                ?.let { apiKey(it) }
            (System.getProperty("turbopuffer.region") ?: System.getenv("TURBOPUFFER_REGION"))?.let {
                region(it)
            }
            System.getenv("TURBOPUFFER_CUSTOM_HEADERS")?.let { customHeadersEnv ->
                for (line in customHeadersEnv.split("\n")) {
                    val colon = line.indexOf(':')
                    if (colon >= 0) {
                        putHeader(line.substring(0, colon).trim(), line.substring(colon + 1).trim())
                    }
                }
            }
        }

        /**
         * Returns an immutable instance of [ClientOptions].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .httpClient()
         * .apiKey()
         * .region() (unless baseUrl is overridden)
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ClientOptions {
            val httpClient = checkRequired("httpClient", httpClient)
            val streamHandlerExecutor =
                streamHandlerExecutor
                    ?: PhantomReachableExecutorService(
                        Executors.newCachedThreadPool(
                            object : ThreadFactory {

                                private val threadFactory: ThreadFactory =
                                    Executors.defaultThreadFactory()
                                private val count = AtomicLong(0)

                                override fun newThread(runnable: Runnable): Thread =
                                    threadFactory.newThread(runnable).also {
                                        it.name =
                                            "turbopuffer-stream-handler-thread-${count.getAndIncrement()}"
                                    }
                            }
                        )
                    )
            val sleeper = sleeper ?: PhantomReachableSleeper(DefaultSleeper())
            val apiKey = checkRequired("apiKey", apiKey)

            // Check if region is required based on baseUrl.
            val finalBaseUrl = baseUrl ?: PRODUCTION_URL
            val hasRegionPlaceholder = finalBaseUrl.contains("{region}")
            if (hasRegionPlaceholder && region == null) {
                throw IllegalStateException(
                    "region is required, but not set (baseUrl has a {region} placeholder: ${finalBaseUrl})"
                )
            }
            if (!hasRegionPlaceholder && region != null) {
                throw IllegalStateException(
                    "region is set, but would be ignored (baseUrl does not contain {region} placeholder: ${finalBaseUrl})"
                )
            }

            val headers = Headers.builder()
            val queryParams = QueryParams.builder()
            headers.put("X-Stainless-Lang", "java")
            headers.put("X-Stainless-Arch", getOsArch())
            headers.put("X-Stainless-OS", getOsName())
            headers.put("X-Stainless-OS-Version", getOsVersion())
            headers.put("X-Stainless-Package-Version", getPackageVersion())
            headers.put("X-Stainless-Runtime", "JRE")
            headers.put("X-Stainless-Runtime-Version", getJavaVersion())
            headers.put("X-Stainless-Kotlin-Version", KotlinVersion.CURRENT.toString())
            // We replace after all the default headers to allow end-users to overwrite them.
            headers.replaceAll(this.headers.build())
            queryParams.replaceAll(this.queryParams.build())
            apiKey.let {
                if (!it.isEmpty()) {
                    headers.replace("Authorization", "Bearer $it")
                }
            }

            val clientHeaders = headers.build()
            // Copies keep the resolved setting rather than reading the environment again.
            val telemetry = resolveTelemetryEnabled(this.telemetry)
            // Telemetry is the only request observer, so it decides whether there is one.
            val requestObserver =
                if (telemetry)
                    TelemetryObserver(
                        telemetryBuffer(apiKey, finalBaseUrl.replace("{region}", region.orEmpty()))
                    )
                else null
            return ClientOptions(
                httpClient,
                RespondAsyncHttpClient(
                    RetryingHttpClient.builder()
                        .httpClient(
                            LoggingHttpClient.builder()
                                .httpClient(httpClient)
                                .clock(clock)
                                .level(logLevel)
                                .build()
                        )
                        .sleeper(sleeper)
                        .clock(clock)
                        .maxRetries(maxRetries)
                        .requestObserver(requestObserver)
                        .build(),
                    sleeper,
                    jsonMapper,
                    clientHeaders,
                ),
                checkJacksonVersionCompatibility,
                jsonMapper,
                streamHandlerExecutor,
                sleeper,
                clock,
                baseUrl,
                clientHeaders,
                queryParams.build(),
                responseValidation,
                timeout,
                maxRetries,
                logLevel,
                apiKey,
                region,
                defaultNamespace,
                requestObserver,
                compression,
                telemetry,
            )
        }
    }

    /**
     * Closes these client options, relinquishing any underlying resources.
     *
     * This is purposefully not inherited from [AutoCloseable] because the client options are
     * long-lived and usually should not be synchronously closed via try-with-resources.
     *
     * It's also usually not necessary to call this method at all. the default client automatically
     * releases threads and connections if they remain idle, but if you are writing an application
     * that needs to aggressively release unused resources, then you may call this method.
     */
    fun close() {
        httpClient.close()
        (streamHandlerExecutor as? ExecutorService)?.shutdown()
        sleeper.close()
    }
}
