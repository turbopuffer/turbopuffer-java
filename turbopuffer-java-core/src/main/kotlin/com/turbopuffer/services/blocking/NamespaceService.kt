// File generated from our OpenAPI spec by Stainless.

package com.turbopuffer.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.turbopuffer.core.ClientOptions
import com.turbopuffer.core.RequestOptions
import com.turbopuffer.core.http.HttpResponseFor
import com.turbopuffer.models.namespaces.CopyFromNamespaceOperation
import com.turbopuffer.models.namespaces.NamespaceBranchFromParams
import com.turbopuffer.models.namespaces.NamespaceBranchFromResponse
import com.turbopuffer.models.namespaces.NamespaceCancelCopyFromParams
import com.turbopuffer.models.namespaces.NamespaceCancelOperationParams
import com.turbopuffer.models.namespaces.NamespaceCopyFromParams
import com.turbopuffer.models.namespaces.NamespaceCopyFromResponse
import com.turbopuffer.models.namespaces.NamespaceDeleteAllParams
import com.turbopuffer.models.namespaces.NamespaceDeleteAllResponse
import com.turbopuffer.models.namespaces.NamespaceExplainQueryParams
import com.turbopuffer.models.namespaces.NamespaceExplainQueryResponse
import com.turbopuffer.models.namespaces.NamespaceHintCacheWarmParams
import com.turbopuffer.models.namespaces.NamespaceHintCacheWarmResponse
import com.turbopuffer.models.namespaces.NamespaceMetadata
import com.turbopuffer.models.namespaces.NamespaceMetadataParams
import com.turbopuffer.models.namespaces.NamespaceMetadataPatch
import com.turbopuffer.models.namespaces.NamespaceMultiQueryParams
import com.turbopuffer.models.namespaces.NamespaceMultiQueryResponse
import com.turbopuffer.models.namespaces.NamespacePollCopyFromParams
import com.turbopuffer.models.namespaces.NamespaceQueryParams
import com.turbopuffer.models.namespaces.NamespaceQueryResponse
import com.turbopuffer.models.namespaces.NamespaceRecallParams
import com.turbopuffer.models.namespaces.NamespaceRecallResponse
import com.turbopuffer.models.namespaces.NamespaceSchemaParams
import com.turbopuffer.models.namespaces.NamespaceSchemaResponse
import com.turbopuffer.models.namespaces.NamespaceStartCopyFromParams
import com.turbopuffer.models.namespaces.NamespaceStartCopyFromResponse
import com.turbopuffer.models.namespaces.NamespaceUpdateMetadataParams
import com.turbopuffer.models.namespaces.NamespaceUpdateSchemaParams
import com.turbopuffer.models.namespaces.NamespaceUpdateSchemaResponse
import com.turbopuffer.models.namespaces.NamespaceWriteParams
import com.turbopuffer.models.namespaces.NamespaceWriteResponse
import com.turbopuffer.models.namespaces.OperationCancellation
import java.util.function.Consumer

interface NamespaceService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): NamespaceService

    /** Returns the ID of the namespace. */
    fun id(): String

    /**
     * Create an instant, copy-on-write clone of a namespace. See
     * https://turbopuffer.com/docs/branching.
     */
    fun branchFrom(params: NamespaceBranchFromParams): NamespaceBranchFromResponse =
        branchFrom(params, RequestOptions.none())

    /** @see branchFrom */
    fun branchFrom(
        params: NamespaceBranchFromParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NamespaceBranchFromResponse

    /**
     * Request cancellation of an asynchronous copy. Only `copy_from_namespace` supports
     * cancellation currently. Requires write access to the destination namespace. Poll with the
     * same token to check the outcome. A cancelled copy has `result.error.status_code` set to 410.
     * The copy can still succeed if it finishes before cancellation takes effect. Cancellation does
     * not undo committed writes or their charges.
     */
    fun cancelCopyFrom(token: String): OperationCancellation =
        cancelCopyFrom(token, NamespaceCancelCopyFromParams.none())

    /** @see cancelCopyFrom */
    fun cancelCopyFrom(
        token: String,
        params: NamespaceCancelCopyFromParams = NamespaceCancelCopyFromParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): OperationCancellation =
        cancelCopyFrom(params.toBuilder().token(token).build(), requestOptions)

    /** @see cancelCopyFrom */
    fun cancelCopyFrom(
        token: String,
        params: NamespaceCancelCopyFromParams = NamespaceCancelCopyFromParams.none(),
    ): OperationCancellation = cancelCopyFrom(token, params, RequestOptions.none())

    /** @see cancelCopyFrom */
    fun cancelCopyFrom(
        params: NamespaceCancelCopyFromParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): OperationCancellation

    /** @see cancelCopyFrom */
    fun cancelCopyFrom(params: NamespaceCancelCopyFromParams): OperationCancellation =
        cancelCopyFrom(params, RequestOptions.none())

    /** @see cancelCopyFrom */
    fun cancelCopyFrom(token: String, requestOptions: RequestOptions): OperationCancellation =
        cancelCopyFrom(token, NamespaceCancelCopyFromParams.none(), requestOptions)

    /**
     * Request cancellation of an asynchronous operation. Requires write access to the namespace.
     * Currently, only `copy_from_namespace` supports cancellation. Other operation types return
     * HTTP 400. The operation can finish before cancellation takes effect. Poll with the same token
     * until `status` is `finished`. If the operation was cancelled, `result.error.status_code`
     * is 410. Cancellation does not undo committed writes or their charges. See
     * https://turbopuffer.com/docs/api-overview#cancelling-an-operation.
     */
    fun cancelOperation(token: String): OperationCancellation =
        cancelOperation(token, NamespaceCancelOperationParams.none())

    /** @see cancelOperation */
    fun cancelOperation(
        token: String,
        params: NamespaceCancelOperationParams = NamespaceCancelOperationParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): OperationCancellation =
        cancelOperation(params.toBuilder().token(token).build(), requestOptions)

    /** @see cancelOperation */
    fun cancelOperation(
        token: String,
        params: NamespaceCancelOperationParams = NamespaceCancelOperationParams.none(),
    ): OperationCancellation = cancelOperation(token, params, RequestOptions.none())

    /** @see cancelOperation */
    fun cancelOperation(
        params: NamespaceCancelOperationParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): OperationCancellation

    /** @see cancelOperation */
    fun cancelOperation(params: NamespaceCancelOperationParams): OperationCancellation =
        cancelOperation(params, RequestOptions.none())

    /** @see cancelOperation */
    fun cancelOperation(token: String, requestOptions: RequestOptions): OperationCancellation =
        cancelOperation(token, NamespaceCancelOperationParams.none(), requestOptions)

    /**
     * Copy all documents from another namespace into this one. See
     * https://turbopuffer.com/docs/write#param-copy_from_namespace.
     */
    fun copyFrom(params: NamespaceCopyFromParams): NamespaceCopyFromResponse =
        copyFrom(params, RequestOptions.none())

    /** @see copyFrom */
    fun copyFrom(
        params: NamespaceCopyFromParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NamespaceCopyFromResponse

    /**
     * Delete a namespace and all of its documents. This can't be undone. See
     * https://turbopuffer.com/docs/delete-namespace.
     */
    fun deleteAll(): NamespaceDeleteAllResponse = deleteAll(NamespaceDeleteAllParams.none())

    /** @see deleteAll */
    fun deleteAll(
        params: NamespaceDeleteAllParams = NamespaceDeleteAllParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NamespaceDeleteAllResponse

    /** @see deleteAll */
    fun deleteAll(
        params: NamespaceDeleteAllParams = NamespaceDeleteAllParams.none()
    ): NamespaceDeleteAllResponse = deleteAll(params, RequestOptions.none())

    /** @see deleteAll */
    fun deleteAll(requestOptions: RequestOptions): NamespaceDeleteAllResponse =
        deleteAll(NamespaceDeleteAllParams.none(), requestOptions)

    /** Explain a query plan. */
    fun explainQuery(): NamespaceExplainQueryResponse =
        explainQuery(NamespaceExplainQueryParams.none())

    /** @see explainQuery */
    fun explainQuery(
        params: NamespaceExplainQueryParams = NamespaceExplainQueryParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NamespaceExplainQueryResponse

    /** @see explainQuery */
    fun explainQuery(
        params: NamespaceExplainQueryParams = NamespaceExplainQueryParams.none()
    ): NamespaceExplainQueryResponse = explainQuery(params, RequestOptions.none())

    /** @see explainQuery */
    fun explainQuery(requestOptions: RequestOptions): NamespaceExplainQueryResponse =
        explainQuery(NamespaceExplainQueryParams.none(), requestOptions)

    /**
     * Signal turbopuffer to prepare for low-latency requests. See
     * https://turbopuffer.com/docs/warm-cache.
     */
    fun hintCacheWarm(): NamespaceHintCacheWarmResponse =
        hintCacheWarm(NamespaceHintCacheWarmParams.none())

    /** @see hintCacheWarm */
    fun hintCacheWarm(
        params: NamespaceHintCacheWarmParams = NamespaceHintCacheWarmParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NamespaceHintCacheWarmResponse

    /** @see hintCacheWarm */
    fun hintCacheWarm(
        params: NamespaceHintCacheWarmParams = NamespaceHintCacheWarmParams.none()
    ): NamespaceHintCacheWarmResponse = hintCacheWarm(params, RequestOptions.none())

    /** @see hintCacheWarm */
    fun hintCacheWarm(requestOptions: RequestOptions): NamespaceHintCacheWarmResponse =
        hintCacheWarm(NamespaceHintCacheWarmParams.none(), requestOptions)

    /** Get metadata about a namespace. See https://turbopuffer.com/docs/metadata. */
    fun metadata(): NamespaceMetadata = metadata(NamespaceMetadataParams.none())

    /** @see metadata */
    fun metadata(
        params: NamespaceMetadataParams = NamespaceMetadataParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NamespaceMetadata

    /** @see metadata */
    fun metadata(
        params: NamespaceMetadataParams = NamespaceMetadataParams.none()
    ): NamespaceMetadata = metadata(params, RequestOptions.none())

    /** @see metadata */
    fun metadata(requestOptions: RequestOptions): NamespaceMetadata =
        metadata(NamespaceMetadataParams.none(), requestOptions)

    /**
     * Run multiple queries against a namespace concurrently, such as for a hybrid search. Returns
     * each query's results separately, or a single combined list when `rerank_by` is set. See
     * https://turbopuffer.com/docs/query#multi-queries.
     */
    fun multiQuery(params: NamespaceMultiQueryParams): NamespaceMultiQueryResponse =
        multiQuery(params, RequestOptions.none())

    /** @see multiQuery */
    fun multiQuery(
        params: NamespaceMultiQueryParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NamespaceMultiQueryResponse

    /**
     * Retrieve the current status of a copy operation. See
     * https://turbopuffer.com/docs/api-overview#asynchronous-requests.
     */
    fun pollCopyFrom(token: String): CopyFromNamespaceOperation =
        pollCopyFrom(token, NamespacePollCopyFromParams.none())

    /** @see pollCopyFrom */
    fun pollCopyFrom(
        token: String,
        params: NamespacePollCopyFromParams = NamespacePollCopyFromParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CopyFromNamespaceOperation =
        pollCopyFrom(params.toBuilder().token(token).build(), requestOptions)

    /** @see pollCopyFrom */
    fun pollCopyFrom(
        token: String,
        params: NamespacePollCopyFromParams = NamespacePollCopyFromParams.none(),
    ): CopyFromNamespaceOperation = pollCopyFrom(token, params, RequestOptions.none())

    /** @see pollCopyFrom */
    fun pollCopyFrom(
        params: NamespacePollCopyFromParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CopyFromNamespaceOperation

    /** @see pollCopyFrom */
    fun pollCopyFrom(params: NamespacePollCopyFromParams): CopyFromNamespaceOperation =
        pollCopyFrom(params, RequestOptions.none())

    /** @see pollCopyFrom */
    fun pollCopyFrom(token: String, requestOptions: RequestOptions): CopyFromNamespaceOperation =
        pollCopyFrom(token, NamespacePollCopyFromParams.none(), requestOptions)

    /**
     * Query, filter, full-text search and vector search documents. See
     * https://turbopuffer.com/docs/query.
     */
    fun query(): NamespaceQueryResponse = query(NamespaceQueryParams.none())

    /** @see query */
    fun query(
        params: NamespaceQueryParams = NamespaceQueryParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NamespaceQueryResponse

    /** @see query */
    fun query(params: NamespaceQueryParams = NamespaceQueryParams.none()): NamespaceQueryResponse =
        query(params, RequestOptions.none())

    /** @see query */
    fun query(requestOptions: RequestOptions): NamespaceQueryResponse =
        query(NamespaceQueryParams.none(), requestOptions)

    /**
     * Evaluate recall. Runs a sample of approximate nearest neighbor (ANN) searches alongside
     * exhaustive searches for the same query vectors, and reports how many of the true nearest
     * neighbors the ANN searches found. See https://turbopuffer.com/docs/recall.
     */
    fun recall(): NamespaceRecallResponse = recall(NamespaceRecallParams.none())

    /** @see recall */
    fun recall(
        params: NamespaceRecallParams = NamespaceRecallParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NamespaceRecallResponse

    /** @see recall */
    fun recall(
        params: NamespaceRecallParams = NamespaceRecallParams.none()
    ): NamespaceRecallResponse = recall(params, RequestOptions.none())

    /** @see recall */
    fun recall(requestOptions: RequestOptions): NamespaceRecallResponse =
        recall(NamespaceRecallParams.none(), requestOptions)

    /** Get namespace schema. See https://turbopuffer.com/docs/schema. */
    fun schema(): NamespaceSchemaResponse = schema(NamespaceSchemaParams.none())

    /** @see schema */
    fun schema(
        params: NamespaceSchemaParams = NamespaceSchemaParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NamespaceSchemaResponse

    /** @see schema */
    fun schema(
        params: NamespaceSchemaParams = NamespaceSchemaParams.none()
    ): NamespaceSchemaResponse = schema(params, RequestOptions.none())

    /** @see schema */
    fun schema(requestOptions: RequestOptions): NamespaceSchemaResponse =
        schema(NamespaceSchemaParams.none(), requestOptions)

    /**
     * Start copying all documents from another namespace into this one. Returns an operation token
     * without waiting for the copy to finish. Use the token to poll for progress and the result or
     * to request cancellation. See https://turbopuffer.com/docs/api-overview#asynchronous-requests.
     */
    fun startCopyFrom(params: NamespaceStartCopyFromParams): NamespaceStartCopyFromResponse =
        startCopyFrom(params, RequestOptions.none())

    /** @see startCopyFrom */
    fun startCopyFrom(
        params: NamespaceStartCopyFromParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NamespaceStartCopyFromResponse

    /**
     * Update metadata configuration for a namespace. See
     * https://turbopuffer.com/docs/metadata#change-metadata.
     */
    fun updateMetadata(): NamespaceMetadata = updateMetadata(NamespaceUpdateMetadataParams.none())

    /** @see updateMetadata */
    fun updateMetadata(
        params: NamespaceUpdateMetadataParams = NamespaceUpdateMetadataParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NamespaceMetadata

    /** @see updateMetadata */
    fun updateMetadata(
        params: NamespaceUpdateMetadataParams = NamespaceUpdateMetadataParams.none()
    ): NamespaceMetadata = updateMetadata(params, RequestOptions.none())

    /** @see updateMetadata */
    fun updateMetadata(
        namespaceMetadataPatch: NamespaceMetadataPatch,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NamespaceMetadata =
        updateMetadata(
            NamespaceUpdateMetadataParams.builder()
                .namespaceMetadataPatch(namespaceMetadataPatch)
                .build(),
            requestOptions,
        )

    /** @see updateMetadata */
    fun updateMetadata(namespaceMetadataPatch: NamespaceMetadataPatch): NamespaceMetadata =
        updateMetadata(namespaceMetadataPatch, RequestOptions.none())

    /** @see updateMetadata */
    fun updateMetadata(requestOptions: RequestOptions): NamespaceMetadata =
        updateMetadata(NamespaceUpdateMetadataParams.none(), requestOptions)

    /** Update namespace schema. See https://turbopuffer.com/docs/schema#change-the-schema. */
    fun updateSchema(): NamespaceUpdateSchemaResponse =
        updateSchema(NamespaceUpdateSchemaParams.none())

    /** @see updateSchema */
    fun updateSchema(
        params: NamespaceUpdateSchemaParams = NamespaceUpdateSchemaParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NamespaceUpdateSchemaResponse

    /** @see updateSchema */
    fun updateSchema(
        params: NamespaceUpdateSchemaParams = NamespaceUpdateSchemaParams.none()
    ): NamespaceUpdateSchemaResponse = updateSchema(params, RequestOptions.none())

    /** @see updateSchema */
    fun updateSchema(
        schema: com.turbopuffer.models.namespaces.Schema,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NamespaceUpdateSchemaResponse =
        updateSchema(NamespaceUpdateSchemaParams.builder().schema(schema).build(), requestOptions)

    /** @see updateSchema */
    fun updateSchema(
        schema: com.turbopuffer.models.namespaces.Schema
    ): NamespaceUpdateSchemaResponse = updateSchema(schema, RequestOptions.none())

    /** @see updateSchema */
    fun updateSchema(requestOptions: RequestOptions): NamespaceUpdateSchemaResponse =
        updateSchema(NamespaceUpdateSchemaParams.none(), requestOptions)

    /** Create, update, or delete documents. See https://turbopuffer.com/docs/write. */
    fun write(): NamespaceWriteResponse = write(NamespaceWriteParams.none())

    /** @see write */
    fun write(
        params: NamespaceWriteParams = NamespaceWriteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NamespaceWriteResponse

    /** @see write */
    fun write(params: NamespaceWriteParams = NamespaceWriteParams.none()): NamespaceWriteResponse =
        write(params, RequestOptions.none())

    /** @see write */
    fun write(requestOptions: RequestOptions): NamespaceWriteResponse =
        write(NamespaceWriteParams.none(), requestOptions)

    /** A view of [NamespaceService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): NamespaceService.WithRawResponse

        /** Returns the ID of the namespace. */
        fun id(): String

        /**
         * Returns a raw HTTP response for `post
         * /v2/namespaces/{namespace}?stainless_overload=branchFrom`, but is otherwise the same as
         * [NamespaceService.branchFrom].
         */
        @MustBeClosed
        fun branchFrom(
            params: NamespaceBranchFromParams
        ): HttpResponseFor<NamespaceBranchFromResponse> = branchFrom(params, RequestOptions.none())

        /** @see branchFrom */
        @MustBeClosed
        fun branchFrom(
            params: NamespaceBranchFromParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NamespaceBranchFromResponse>

        /**
         * Returns a raw HTTP response for `delete
         * /v1/namespaces/{namespace}/operations/{token}?stainless_overload=cancelCopyFrom`, but is
         * otherwise the same as [NamespaceService.cancelCopyFrom].
         */
        @MustBeClosed
        fun cancelCopyFrom(token: String): HttpResponseFor<OperationCancellation> =
            cancelCopyFrom(token, NamespaceCancelCopyFromParams.none())

        /** @see cancelCopyFrom */
        @MustBeClosed
        fun cancelCopyFrom(
            token: String,
            params: NamespaceCancelCopyFromParams = NamespaceCancelCopyFromParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<OperationCancellation> =
            cancelCopyFrom(params.toBuilder().token(token).build(), requestOptions)

        /** @see cancelCopyFrom */
        @MustBeClosed
        fun cancelCopyFrom(
            token: String,
            params: NamespaceCancelCopyFromParams = NamespaceCancelCopyFromParams.none(),
        ): HttpResponseFor<OperationCancellation> =
            cancelCopyFrom(token, params, RequestOptions.none())

        /** @see cancelCopyFrom */
        @MustBeClosed
        fun cancelCopyFrom(
            params: NamespaceCancelCopyFromParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<OperationCancellation>

        /** @see cancelCopyFrom */
        @MustBeClosed
        fun cancelCopyFrom(
            params: NamespaceCancelCopyFromParams
        ): HttpResponseFor<OperationCancellation> = cancelCopyFrom(params, RequestOptions.none())

        /** @see cancelCopyFrom */
        @MustBeClosed
        fun cancelCopyFrom(
            token: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<OperationCancellation> =
            cancelCopyFrom(token, NamespaceCancelCopyFromParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /v1/namespaces/{namespace}/operations/{token}`,
         * but is otherwise the same as [NamespaceService.cancelOperation].
         */
        @MustBeClosed
        fun cancelOperation(token: String): HttpResponseFor<OperationCancellation> =
            cancelOperation(token, NamespaceCancelOperationParams.none())

        /** @see cancelOperation */
        @MustBeClosed
        fun cancelOperation(
            token: String,
            params: NamespaceCancelOperationParams = NamespaceCancelOperationParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<OperationCancellation> =
            cancelOperation(params.toBuilder().token(token).build(), requestOptions)

        /** @see cancelOperation */
        @MustBeClosed
        fun cancelOperation(
            token: String,
            params: NamespaceCancelOperationParams = NamespaceCancelOperationParams.none(),
        ): HttpResponseFor<OperationCancellation> =
            cancelOperation(token, params, RequestOptions.none())

        /** @see cancelOperation */
        @MustBeClosed
        fun cancelOperation(
            params: NamespaceCancelOperationParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<OperationCancellation>

        /** @see cancelOperation */
        @MustBeClosed
        fun cancelOperation(
            params: NamespaceCancelOperationParams
        ): HttpResponseFor<OperationCancellation> = cancelOperation(params, RequestOptions.none())

        /** @see cancelOperation */
        @MustBeClosed
        fun cancelOperation(
            token: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<OperationCancellation> =
            cancelOperation(token, NamespaceCancelOperationParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post
         * /v2/namespaces/{namespace}?stainless_overload=copyFrom`, but is otherwise the same as
         * [NamespaceService.copyFrom].
         */
        @MustBeClosed
        fun copyFrom(params: NamespaceCopyFromParams): HttpResponseFor<NamespaceCopyFromResponse> =
            copyFrom(params, RequestOptions.none())

        /** @see copyFrom */
        @MustBeClosed
        fun copyFrom(
            params: NamespaceCopyFromParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NamespaceCopyFromResponse>

        /**
         * Returns a raw HTTP response for `delete /v2/namespaces/{namespace}`, but is otherwise the
         * same as [NamespaceService.deleteAll].
         */
        @MustBeClosed
        fun deleteAll(): HttpResponseFor<NamespaceDeleteAllResponse> =
            deleteAll(NamespaceDeleteAllParams.none())

        /** @see deleteAll */
        @MustBeClosed
        fun deleteAll(
            params: NamespaceDeleteAllParams = NamespaceDeleteAllParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NamespaceDeleteAllResponse>

        /** @see deleteAll */
        @MustBeClosed
        fun deleteAll(
            params: NamespaceDeleteAllParams = NamespaceDeleteAllParams.none()
        ): HttpResponseFor<NamespaceDeleteAllResponse> = deleteAll(params, RequestOptions.none())

        /** @see deleteAll */
        @MustBeClosed
        fun deleteAll(requestOptions: RequestOptions): HttpResponseFor<NamespaceDeleteAllResponse> =
            deleteAll(NamespaceDeleteAllParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /v2/namespaces/{namespace}/explain_query`, but is
         * otherwise the same as [NamespaceService.explainQuery].
         */
        @MustBeClosed
        fun explainQuery(): HttpResponseFor<NamespaceExplainQueryResponse> =
            explainQuery(NamespaceExplainQueryParams.none())

        /** @see explainQuery */
        @MustBeClosed
        fun explainQuery(
            params: NamespaceExplainQueryParams = NamespaceExplainQueryParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NamespaceExplainQueryResponse>

        /** @see explainQuery */
        @MustBeClosed
        fun explainQuery(
            params: NamespaceExplainQueryParams = NamespaceExplainQueryParams.none()
        ): HttpResponseFor<NamespaceExplainQueryResponse> =
            explainQuery(params, RequestOptions.none())

        /** @see explainQuery */
        @MustBeClosed
        fun explainQuery(
            requestOptions: RequestOptions
        ): HttpResponseFor<NamespaceExplainQueryResponse> =
            explainQuery(NamespaceExplainQueryParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /v1/namespaces/{namespace}/hint_cache_warm`, but is
         * otherwise the same as [NamespaceService.hintCacheWarm].
         */
        @MustBeClosed
        fun hintCacheWarm(): HttpResponseFor<NamespaceHintCacheWarmResponse> =
            hintCacheWarm(NamespaceHintCacheWarmParams.none())

        /** @see hintCacheWarm */
        @MustBeClosed
        fun hintCacheWarm(
            params: NamespaceHintCacheWarmParams = NamespaceHintCacheWarmParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NamespaceHintCacheWarmResponse>

        /** @see hintCacheWarm */
        @MustBeClosed
        fun hintCacheWarm(
            params: NamespaceHintCacheWarmParams = NamespaceHintCacheWarmParams.none()
        ): HttpResponseFor<NamespaceHintCacheWarmResponse> =
            hintCacheWarm(params, RequestOptions.none())

        /** @see hintCacheWarm */
        @MustBeClosed
        fun hintCacheWarm(
            requestOptions: RequestOptions
        ): HttpResponseFor<NamespaceHintCacheWarmResponse> =
            hintCacheWarm(NamespaceHintCacheWarmParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /v2/namespaces/{namespace}/metadata`, but is
         * otherwise the same as [NamespaceService.metadata].
         */
        @MustBeClosed
        fun metadata(): HttpResponseFor<NamespaceMetadata> =
            metadata(NamespaceMetadataParams.none())

        /** @see metadata */
        @MustBeClosed
        fun metadata(
            params: NamespaceMetadataParams = NamespaceMetadataParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NamespaceMetadata>

        /** @see metadata */
        @MustBeClosed
        fun metadata(
            params: NamespaceMetadataParams = NamespaceMetadataParams.none()
        ): HttpResponseFor<NamespaceMetadata> = metadata(params, RequestOptions.none())

        /** @see metadata */
        @MustBeClosed
        fun metadata(requestOptions: RequestOptions): HttpResponseFor<NamespaceMetadata> =
            metadata(NamespaceMetadataParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post
         * /v2/namespaces/{namespace}/query?stainless_overload=multiQuery`, but is otherwise the
         * same as [NamespaceService.multiQuery].
         */
        @MustBeClosed
        fun multiQuery(
            params: NamespaceMultiQueryParams
        ): HttpResponseFor<NamespaceMultiQueryResponse> = multiQuery(params, RequestOptions.none())

        /** @see multiQuery */
        @MustBeClosed
        fun multiQuery(
            params: NamespaceMultiQueryParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NamespaceMultiQueryResponse>

        /**
         * Returns a raw HTTP response for `get
         * /v1/namespaces/{namespace}/operations/{token}?stainless_overload=pollCopyFrom`, but is
         * otherwise the same as [NamespaceService.pollCopyFrom].
         */
        @MustBeClosed
        fun pollCopyFrom(token: String): HttpResponseFor<CopyFromNamespaceOperation> =
            pollCopyFrom(token, NamespacePollCopyFromParams.none())

        /** @see pollCopyFrom */
        @MustBeClosed
        fun pollCopyFrom(
            token: String,
            params: NamespacePollCopyFromParams = NamespacePollCopyFromParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CopyFromNamespaceOperation> =
            pollCopyFrom(params.toBuilder().token(token).build(), requestOptions)

        /** @see pollCopyFrom */
        @MustBeClosed
        fun pollCopyFrom(
            token: String,
            params: NamespacePollCopyFromParams = NamespacePollCopyFromParams.none(),
        ): HttpResponseFor<CopyFromNamespaceOperation> =
            pollCopyFrom(token, params, RequestOptions.none())

        /** @see pollCopyFrom */
        @MustBeClosed
        fun pollCopyFrom(
            params: NamespacePollCopyFromParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CopyFromNamespaceOperation>

        /** @see pollCopyFrom */
        @MustBeClosed
        fun pollCopyFrom(
            params: NamespacePollCopyFromParams
        ): HttpResponseFor<CopyFromNamespaceOperation> = pollCopyFrom(params, RequestOptions.none())

        /** @see pollCopyFrom */
        @MustBeClosed
        fun pollCopyFrom(
            token: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<CopyFromNamespaceOperation> =
            pollCopyFrom(token, NamespacePollCopyFromParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /v2/namespaces/{namespace}/query`, but is otherwise
         * the same as [NamespaceService.query].
         */
        @MustBeClosed
        fun query(): HttpResponseFor<NamespaceQueryResponse> = query(NamespaceQueryParams.none())

        /** @see query */
        @MustBeClosed
        fun query(
            params: NamespaceQueryParams = NamespaceQueryParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NamespaceQueryResponse>

        /** @see query */
        @MustBeClosed
        fun query(
            params: NamespaceQueryParams = NamespaceQueryParams.none()
        ): HttpResponseFor<NamespaceQueryResponse> = query(params, RequestOptions.none())

        /** @see query */
        @MustBeClosed
        fun query(requestOptions: RequestOptions): HttpResponseFor<NamespaceQueryResponse> =
            query(NamespaceQueryParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /v1/namespaces/{namespace}/_debug/recall`, but is
         * otherwise the same as [NamespaceService.recall].
         */
        @MustBeClosed
        fun recall(): HttpResponseFor<NamespaceRecallResponse> =
            recall(NamespaceRecallParams.none())

        /** @see recall */
        @MustBeClosed
        fun recall(
            params: NamespaceRecallParams = NamespaceRecallParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NamespaceRecallResponse>

        /** @see recall */
        @MustBeClosed
        fun recall(
            params: NamespaceRecallParams = NamespaceRecallParams.none()
        ): HttpResponseFor<NamespaceRecallResponse> = recall(params, RequestOptions.none())

        /** @see recall */
        @MustBeClosed
        fun recall(requestOptions: RequestOptions): HttpResponseFor<NamespaceRecallResponse> =
            recall(NamespaceRecallParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /v1/namespaces/{namespace}/schema`, but is otherwise
         * the same as [NamespaceService.schema].
         */
        @MustBeClosed
        fun schema(): HttpResponseFor<NamespaceSchemaResponse> =
            schema(NamespaceSchemaParams.none())

        /** @see schema */
        @MustBeClosed
        fun schema(
            params: NamespaceSchemaParams = NamespaceSchemaParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NamespaceSchemaResponse>

        /** @see schema */
        @MustBeClosed
        fun schema(
            params: NamespaceSchemaParams = NamespaceSchemaParams.none()
        ): HttpResponseFor<NamespaceSchemaResponse> = schema(params, RequestOptions.none())

        /** @see schema */
        @MustBeClosed
        fun schema(requestOptions: RequestOptions): HttpResponseFor<NamespaceSchemaResponse> =
            schema(NamespaceSchemaParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post
         * /v2/namespaces/{namespace}/async?stainless_overload=startCopyFrom`, but is otherwise the
         * same as [NamespaceService.startCopyFrom].
         */
        @MustBeClosed
        fun startCopyFrom(
            params: NamespaceStartCopyFromParams
        ): HttpResponseFor<NamespaceStartCopyFromResponse> =
            startCopyFrom(params, RequestOptions.none())

        /** @see startCopyFrom */
        @MustBeClosed
        fun startCopyFrom(
            params: NamespaceStartCopyFromParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NamespaceStartCopyFromResponse>

        /**
         * Returns a raw HTTP response for `patch /v1/namespaces/{namespace}/metadata`, but is
         * otherwise the same as [NamespaceService.updateMetadata].
         */
        @MustBeClosed
        fun updateMetadata(): HttpResponseFor<NamespaceMetadata> =
            updateMetadata(NamespaceUpdateMetadataParams.none())

        /** @see updateMetadata */
        @MustBeClosed
        fun updateMetadata(
            params: NamespaceUpdateMetadataParams = NamespaceUpdateMetadataParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NamespaceMetadata>

        /** @see updateMetadata */
        @MustBeClosed
        fun updateMetadata(
            params: NamespaceUpdateMetadataParams = NamespaceUpdateMetadataParams.none()
        ): HttpResponseFor<NamespaceMetadata> = updateMetadata(params, RequestOptions.none())

        /** @see updateMetadata */
        @MustBeClosed
        fun updateMetadata(
            namespaceMetadataPatch: NamespaceMetadataPatch,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NamespaceMetadata> =
            updateMetadata(
                NamespaceUpdateMetadataParams.builder()
                    .namespaceMetadataPatch(namespaceMetadataPatch)
                    .build(),
                requestOptions,
            )

        /** @see updateMetadata */
        @MustBeClosed
        fun updateMetadata(
            namespaceMetadataPatch: NamespaceMetadataPatch
        ): HttpResponseFor<NamespaceMetadata> =
            updateMetadata(namespaceMetadataPatch, RequestOptions.none())

        /** @see updateMetadata */
        @MustBeClosed
        fun updateMetadata(requestOptions: RequestOptions): HttpResponseFor<NamespaceMetadata> =
            updateMetadata(NamespaceUpdateMetadataParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /v1/namespaces/{namespace}/schema`, but is
         * otherwise the same as [NamespaceService.updateSchema].
         */
        @MustBeClosed
        fun updateSchema(): HttpResponseFor<NamespaceUpdateSchemaResponse> =
            updateSchema(NamespaceUpdateSchemaParams.none())

        /** @see updateSchema */
        @MustBeClosed
        fun updateSchema(
            params: NamespaceUpdateSchemaParams = NamespaceUpdateSchemaParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NamespaceUpdateSchemaResponse>

        /** @see updateSchema */
        @MustBeClosed
        fun updateSchema(
            params: NamespaceUpdateSchemaParams = NamespaceUpdateSchemaParams.none()
        ): HttpResponseFor<NamespaceUpdateSchemaResponse> =
            updateSchema(params, RequestOptions.none())

        /** @see updateSchema */
        @MustBeClosed
        fun updateSchema(
            schema: com.turbopuffer.models.namespaces.Schema,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NamespaceUpdateSchemaResponse> =
            updateSchema(
                NamespaceUpdateSchemaParams.builder().schema(schema).build(),
                requestOptions,
            )

        /** @see updateSchema */
        @MustBeClosed
        fun updateSchema(
            schema: com.turbopuffer.models.namespaces.Schema
        ): HttpResponseFor<NamespaceUpdateSchemaResponse> =
            updateSchema(schema, RequestOptions.none())

        /** @see updateSchema */
        @MustBeClosed
        fun updateSchema(
            requestOptions: RequestOptions
        ): HttpResponseFor<NamespaceUpdateSchemaResponse> =
            updateSchema(NamespaceUpdateSchemaParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /v2/namespaces/{namespace}`, but is otherwise the
         * same as [NamespaceService.write].
         */
        @MustBeClosed
        fun write(): HttpResponseFor<NamespaceWriteResponse> = write(NamespaceWriteParams.none())

        /** @see write */
        @MustBeClosed
        fun write(
            params: NamespaceWriteParams = NamespaceWriteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NamespaceWriteResponse>

        /** @see write */
        @MustBeClosed
        fun write(
            params: NamespaceWriteParams = NamespaceWriteParams.none()
        ): HttpResponseFor<NamespaceWriteResponse> = write(params, RequestOptions.none())

        /** @see write */
        @MustBeClosed
        fun write(requestOptions: RequestOptions): HttpResponseFor<NamespaceWriteResponse> =
            write(NamespaceWriteParams.none(), requestOptions)
    }
}
