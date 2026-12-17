// File generated from our OpenAPI spec by Stainless.

package com.turbopuffer.models.namespaces

import com.turbopuffer.core.AutoPagerAsync
import com.turbopuffer.core.PageAsync
import com.turbopuffer.core.checkRequired
import com.turbopuffer.services.async.NamespaceServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrNull

/** @see NamespaceServiceAsync.operations */
class NamespaceOperationsPageAsync
private constructor(
    private val service: NamespaceServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: NamespaceOperationsParams,
    private val response: NamespaceOperationsPageResponse,
) : PageAsync<OperationSummary> {

    /**
     * Delegates to [NamespaceOperationsPageResponse], but gracefully handles missing data.
     *
     * @see NamespaceOperationsPageResponse.operations
     */
    fun operations(): List<OperationSummary> =
        response._operations().getOptional("operations").getOrNull() ?: emptyList()

    /**
     * Delegates to [NamespaceOperationsPageResponse], but gracefully handles missing data.
     *
     * @see NamespaceOperationsPageResponse.nextCursor
     */
    fun nextCursor(): Optional<String> = response._nextCursor().getOptional("next_cursor")

    override fun items(): List<OperationSummary> = operations()

    override fun hasNextPage(): Boolean = items().isNotEmpty() && nextCursor().isPresent

    fun nextPageParams(): NamespaceOperationsParams {
        val nextCursor =
            nextCursor().getOrNull()
                ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().cursor(nextCursor).build()
    }

    override fun nextPage(): CompletableFuture<NamespaceOperationsPageAsync> =
        service.operations(nextPageParams())

    fun autoPager(): AutoPagerAsync<OperationSummary> =
        AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): NamespaceOperationsParams = params

    /** The response that this page was parsed from. */
    fun response(): NamespaceOperationsPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [NamespaceOperationsPageAsync].
         *
         * The following fields are required:
         * ```java
         * .service()
         * .streamHandlerExecutor()
         * .params()
         * .response()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [NamespaceOperationsPageAsync]. */
    class Builder internal constructor() {

        private var service: NamespaceServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: NamespaceOperationsParams? = null
        private var response: NamespaceOperationsPageResponse? = null

        @JvmSynthetic
        internal fun from(namespaceOperationsPageAsync: NamespaceOperationsPageAsync) = apply {
            service = namespaceOperationsPageAsync.service
            streamHandlerExecutor = namespaceOperationsPageAsync.streamHandlerExecutor
            params = namespaceOperationsPageAsync.params
            response = namespaceOperationsPageAsync.response
        }

        fun service(service: NamespaceServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: NamespaceOperationsParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: NamespaceOperationsPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [NamespaceOperationsPageAsync].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .service()
         * .streamHandlerExecutor()
         * .params()
         * .response()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): NamespaceOperationsPageAsync =
            NamespaceOperationsPageAsync(
                checkRequired("service", service),
                checkRequired("streamHandlerExecutor", streamHandlerExecutor),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is NamespaceOperationsPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "NamespaceOperationsPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}
