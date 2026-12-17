// File generated from our OpenAPI spec by Stainless.

package com.turbopuffer.models.namespaces

import com.turbopuffer.core.AutoPager
import com.turbopuffer.core.Page
import com.turbopuffer.core.checkRequired
import com.turbopuffer.services.blocking.NamespaceService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** @see NamespaceService.operations */
class NamespaceOperationsPage
private constructor(
    private val service: NamespaceService,
    private val params: NamespaceOperationsParams,
    private val response: NamespaceOperationsPageResponse,
) : Page<OperationSummary> {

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

    override fun nextPage(): NamespaceOperationsPage = service.operations(nextPageParams())

    fun autoPager(): AutoPager<OperationSummary> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): NamespaceOperationsParams = params

    /** The response that this page was parsed from. */
    fun response(): NamespaceOperationsPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [NamespaceOperationsPage].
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

    /** A builder for [NamespaceOperationsPage]. */
    class Builder internal constructor() {

        private var service: NamespaceService? = null
        private var params: NamespaceOperationsParams? = null
        private var response: NamespaceOperationsPageResponse? = null

        @JvmSynthetic
        internal fun from(namespaceOperationsPage: NamespaceOperationsPage) = apply {
            service = namespaceOperationsPage.service
            params = namespaceOperationsPage.params
            response = namespaceOperationsPage.response
        }

        fun service(service: NamespaceService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: NamespaceOperationsParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: NamespaceOperationsPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [NamespaceOperationsPage].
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
        fun build(): NamespaceOperationsPage =
            NamespaceOperationsPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is NamespaceOperationsPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "NamespaceOperationsPage{service=$service, params=$params, response=$response}"
}
