// File generated from our OpenAPI spec by Stainless.

package com.turbopuffer.models.namespaces

import com.turbopuffer.core.AutoPager
import com.turbopuffer.core.Page
import com.turbopuffer.core.checkRequired
import com.turbopuffer.services.blocking.NamespaceService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** @see NamespaceService.listOperations */
class NamespaceListOperationsPage
private constructor(
    private val service: NamespaceService,
    private val params: NamespaceListOperationsParams,
    private val response: NamespaceListOperationsPageResponse,
) : Page<OperationSummary> {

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

    override fun nextPage(): NamespaceListOperationsPage = service.listOperations(nextPageParams())

    fun autoPager(): AutoPager<OperationSummary> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): NamespaceListOperationsParams = params

    /** The response that this page was parsed from. */
    fun response(): NamespaceListOperationsPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [NamespaceListOperationsPage].
         *
         * The following fields are required:
         * ```java
         * .service()
         * .params()
         * .response()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [NamespaceListOperationsPage]. */
    class Builder internal constructor() {

        private var service: NamespaceService? = null
        private var params: NamespaceListOperationsParams? = null
        private var response: NamespaceListOperationsPageResponse? = null

        @JvmSynthetic
        internal fun from(namespaceListOperationsPage: NamespaceListOperationsPage) = apply {
            service = namespaceListOperationsPage.service
            params = namespaceListOperationsPage.params
            response = namespaceListOperationsPage.response
        }

        fun service(service: NamespaceService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: NamespaceListOperationsParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: NamespaceListOperationsPageResponse) = apply {
            this.response = response
        }

        /**
         * Returns an immutable instance of [NamespaceListOperationsPage].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .service()
         * .params()
         * .response()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): NamespaceListOperationsPage =
            NamespaceListOperationsPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is NamespaceListOperationsPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "NamespaceListOperationsPage{service=$service, params=$params, response=$response}"
}
