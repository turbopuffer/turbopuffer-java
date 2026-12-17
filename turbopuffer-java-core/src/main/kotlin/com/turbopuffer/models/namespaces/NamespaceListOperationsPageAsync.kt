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

/** @see NamespaceServiceAsync.listOperations */
class NamespaceListOperationsPageAsync
private constructor(
    private val service: NamespaceServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: NamespaceListOperationsParams,
    private val response: NamespaceListOperationsPageResponse,
) : PageAsync<OperationSummary> {

    /**
     * Delegates to [NamespaceListOperationsPageResponse], but gracefully handles missing data.
     *
     * @see NamespaceListOperationsPageResponse.operations
     */
    fun operations(): List<OperationSummary> =
        response._operations().getOptional("operations").getOrNull() ?: emptyList()

    /**
     * Delegates to [NamespaceListOperationsPageResponse], but gracefully handles missing data.
     *
     * @see NamespaceListOperationsPageResponse.nextCursor
     */
    fun nextCursor(): Optional<String> = response._nextCursor().getOptional("next_cursor")

    override fun items(): List<OperationSummary> = operations()

    override fun hasNextPage(): Boolean = items().isNotEmpty() && nextCursor().isPresent

    fun nextPageParams(): NamespaceListOperationsParams {
        val nextCursor =
            nextCursor().getOrNull()
                ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().cursor(nextCursor).build()
    }

    override fun nextPage(): CompletableFuture<NamespaceListOperationsPageAsync> =
        service.listOperations(nextPageParams())

    fun autoPager(): AutoPagerAsync<OperationSummary> =
        AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): NamespaceListOperationsParams = params

    /** The response that this page was parsed from. */
    fun response(): NamespaceListOperationsPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of
         * [NamespaceListOperationsPageAsync].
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

    /** A builder for [NamespaceListOperationsPageAsync]. */
    class Builder internal constructor() {

        private var service: NamespaceServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: NamespaceListOperationsParams? = null
        private var response: NamespaceListOperationsPageResponse? = null

        @JvmSynthetic
        internal fun from(namespaceListOperationsPageAsync: NamespaceListOperationsPageAsync) =
            apply {
                service = namespaceListOperationsPageAsync.service
                streamHandlerExecutor = namespaceListOperationsPageAsync.streamHandlerExecutor
                params = namespaceListOperationsPageAsync.params
                response = namespaceListOperationsPageAsync.response
            }

        fun service(service: NamespaceServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: NamespaceListOperationsParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: NamespaceListOperationsPageResponse) = apply {
            this.response = response
        }

        /**
         * Returns an immutable instance of [NamespaceListOperationsPageAsync].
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
        fun build(): NamespaceListOperationsPageAsync =
            NamespaceListOperationsPageAsync(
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

        return other is NamespaceListOperationsPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "NamespaceListOperationsPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}
