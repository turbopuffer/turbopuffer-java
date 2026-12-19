// File generated from our OpenAPI spec by Stainless.

package com.turbopuffer.services.async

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
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface NamespaceServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): NamespaceServiceAsync

    /** Returns the ID of the namespace. */
    fun id(): String

    /**
     * Create an instant, copy-on-write clone of a namespace. See
     * https://turbopuffer.com/docs/branching.
     */
    fun branchFrom(
        params: NamespaceBranchFromParams
    ): CompletableFuture<NamespaceBranchFromResponse> = branchFrom(params, RequestOptions.none())

    /** @see branchFrom */
    fun branchFrom(
        params: NamespaceBranchFromParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<NamespaceBranchFromResponse>

    /**
     * Request cancellation of an asynchronous copy. Only `copy_from_namespace` supports
     * cancellation currently. Requires write access to the destination namespace. Poll with the
     * same token to check the outcome. A cancelled copy has `result.error.status_code` set to 410.
     * The copy can still succeed if it finishes before cancellation takes effect. Cancellation does
     * not undo committed writes or their charges.
     */
    fun cancelCopyFrom(token: String): CompletableFuture<OperationCancellation> =
        cancelCopyFrom(token, NamespaceCancelCopyFromParams.none())

    /** @see cancelCopyFrom */
    fun cancelCopyFrom(
        token: String,
        params: NamespaceCancelCopyFromParams = NamespaceCancelCopyFromParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<OperationCancellation> =
        cancelCopyFrom(params.toBuilder().token(token).build(), requestOptions)

    /** @see cancelCopyFrom */
    fun cancelCopyFrom(
        token: String,
        params: NamespaceCancelCopyFromParams = NamespaceCancelCopyFromParams.none(),
    ): CompletableFuture<OperationCancellation> =
        cancelCopyFrom(token, params, RequestOptions.none())

    /** @see cancelCopyFrom */
    fun cancelCopyFrom(
        params: NamespaceCancelCopyFromParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<OperationCancellation>

    /** @see cancelCopyFrom */
    fun cancelCopyFrom(
        params: NamespaceCancelCopyFromParams
    ): CompletableFuture<OperationCancellation> = cancelCopyFrom(params, RequestOptions.none())

    /** @see cancelCopyFrom */
    fun cancelCopyFrom(
        token: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<OperationCancellation> =
        cancelCopyFrom(token, NamespaceCancelCopyFromParams.none(), requestOptions)

    /**
     * Request cancellation of an asynchronous operation. Requires write access to the namespace.
     * Currently, only `copy_from_namespace` supports cancellation. Other operation types return
     * HTTP 400. The operation can finish before cancellation takes effect. Poll with the same token
     * until `status` is `finished`. If the operation was cancelled, `result.error.status_code`
     * is 410. Cancellation does not undo committed writes or their charges. See
     * https://turbopuffer.com/docs/api-overview#cancelling-an-operation.
     */
    fun cancelOperation(token: String): CompletableFuture<OperationCancellation> =
        cancelOperation(token, NamespaceCancelOperationParams.none())

    /** @see cancelOperation */
    fun cancelOperation(
        token: String,
        params: NamespaceCancelOperationParams = NamespaceCancelOperationParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<OperationCancellation> =
        cancelOperation(params.toBuilder().token(token).build(), requestOptions)

    /** @see cancelOperation */
    fun cancelOperation(
        token: String,
        params: NamespaceCancelOperationParams = NamespaceCancelOperationParams.none(),
    ): CompletableFuture<OperationCancellation> =
        cancelOperation(token, params, RequestOptions.none())

    /** @see cancelOperation */
    fun cancelOperation(
        params: NamespaceCancelOperationParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<OperationCancellation>

    /** @see cancelOperation */
    fun cancelOperation(
        params: NamespaceCancelOperationParams
    ): CompletableFuture<OperationCancellation> = cancelOperation(params, RequestOptions.none())

    /** @see cancelOperation */
    fun cancelOperation(
        token: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<OperationCancellation> =
        cancelOperation(token, NamespaceCancelOperationParams.none(), requestOptions)

    /**
     * Copy all documents from another namespace into this one. See
     * https://turbopuffer.com/docs/write#param-copy_from_namespace.
     */
    fun copyFrom(params: NamespaceCopyFromParams): CompletableFuture<NamespaceCopyFromResponse> =
        copyFrom(params, RequestOptions.none())

    /** @see copyFrom */
    fun copyFrom(
        params: NamespaceCopyFromParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<NamespaceCopyFromResponse>

    /**
     * Delete a namespace and all of its documents. This can't be undone. See
     * https://turbopuffer.com/docs/delete-namespace.
     */
    fun deleteAll(): CompletableFuture<NamespaceDeleteAllResponse> =
        deleteAll(NamespaceDeleteAllParams.none())

    /** @see deleteAll */
    fun deleteAll(
        params: NamespaceDeleteAllParams = NamespaceDeleteAllParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<NamespaceDeleteAllResponse>

    /** @see deleteAll */
    fun deleteAll(
        params: NamespaceDeleteAllParams = NamespaceDeleteAllParams.none()
    ): CompletableFuture<NamespaceDeleteAllResponse> = deleteAll(params, RequestOptions.none())

    /** @see deleteAll */
    fun deleteAll(requestOptions: RequestOptions): CompletableFuture<NamespaceDeleteAllResponse> =
        deleteAll(NamespaceDeleteAllParams.none(), requestOptions)

    /** Explain a query plan. */
    fun explainQuery(): CompletableFuture<NamespaceExplainQueryResponse> =
        explainQuery(NamespaceExplainQueryParams.none())

    /** @see explainQuery */
    fun explainQuery(
        params: NamespaceExplainQueryParams = NamespaceExplainQueryParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<NamespaceExplainQueryResponse>

    /** @see explainQuery */
    fun explainQuery(
        params: NamespaceExplainQueryParams = NamespaceExplainQueryParams.none()
    ): CompletableFuture<NamespaceExplainQueryResponse> =
        explainQuery(params, RequestOptions.none())

    /** @see explainQuery */
    fun explainQuery(
        requestOptions: RequestOptions
    ): CompletableFuture<NamespaceExplainQueryResponse> =
        explainQuery(NamespaceExplainQueryParams.none(), requestOptions)

    /**
     * Signal turbopuffer to prepare for low-latency requests. See
     * https://turbopuffer.com/docs/warm-cache.
     */
    fun hintCacheWarm(): CompletableFuture<NamespaceHintCacheWarmResponse> =
        hintCacheWarm(NamespaceHintCacheWarmParams.none())

    /** @see hintCacheWarm */
    fun hintCacheWarm(
        params: NamespaceHintCacheWarmParams = NamespaceHintCacheWarmParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<NamespaceHintCacheWarmResponse>

    /** @see hintCacheWarm */
    fun hintCacheWarm(
        params: NamespaceHintCacheWarmParams = NamespaceHintCacheWarmParams.none()
    ): CompletableFuture<NamespaceHintCacheWarmResponse> =
        hintCacheWarm(params, RequestOptions.none())

    /** @see hintCacheWarm */
    fun hintCacheWarm(
        requestOptions: RequestOptions
    ): CompletableFuture<NamespaceHintCacheWarmResponse> =
        hintCacheWarm(NamespaceHintCacheWarmParams.none(), requestOptions)

    /** Get metadata about a namespace. See https://turbopuffer.com/docs/metadata. */
    fun metadata(): CompletableFuture<NamespaceMetadata> = metadata(NamespaceMetadataParams.none())

    /** @see metadata */
    fun metadata(
        params: NamespaceMetadataParams = NamespaceMetadataParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<NamespaceMetadata>

    /** @see metadata */
    fun metadata(
        params: NamespaceMetadataParams = NamespaceMetadataParams.none()
    ): CompletableFuture<NamespaceMetadata> = metadata(params, RequestOptions.none())

    /** @see metadata */
    fun metadata(requestOptions: RequestOptions): CompletableFuture<NamespaceMetadata> =
        metadata(NamespaceMetadataParams.none(), requestOptions)

    /**
     * Run multiple queries against a namespace concurrently, such as for a hybrid search. Returns
     * each query's results separately, or a single combined list when `rerank_by` is set. See
     * https://turbopuffer.com/docs/query#multi-queries.
     */
    fun multiQuery(
        params: NamespaceMultiQueryParams
    ): CompletableFuture<NamespaceMultiQueryResponse> = multiQuery(params, RequestOptions.none())

    /** @see multiQuery */
    fun multiQuery(
        params: NamespaceMultiQueryParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<NamespaceMultiQueryResponse>

    /**
     * Retrieve the current status of a copy operation. See
     * https://turbopuffer.com/docs/api-overview#asynchronous-requests.
     */
    fun pollCopyFrom(token: String): CompletableFuture<CopyFromNamespaceOperation> =
        pollCopyFrom(token, NamespacePollCopyFromParams.none())

    /** @see pollCopyFrom */
    fun pollCopyFrom(
        token: String,
        params: NamespacePollCopyFromParams = NamespacePollCopyFromParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CopyFromNamespaceOperation> =
        pollCopyFrom(params.toBuilder().token(token).build(), requestOptions)

    /** @see pollCopyFrom */
    fun pollCopyFrom(
        token: String,
        params: NamespacePollCopyFromParams = NamespacePollCopyFromParams.none(),
    ): CompletableFuture<CopyFromNamespaceOperation> =
        pollCopyFrom(token, params, RequestOptions.none())

    /** @see pollCopyFrom */
    fun pollCopyFrom(
        params: NamespacePollCopyFromParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CopyFromNamespaceOperation>

    /** @see pollCopyFrom */
    fun pollCopyFrom(
        params: NamespacePollCopyFromParams
    ): CompletableFuture<CopyFromNamespaceOperation> = pollCopyFrom(params, RequestOptions.none())

    /** @see pollCopyFrom */
    fun pollCopyFrom(
        token: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<CopyFromNamespaceOperation> =
        pollCopyFrom(token, NamespacePollCopyFromParams.none(), requestOptions)

    /**
     * Query, filter, full-text search and vector search documents. See
     * https://turbopuffer.com/docs/query.
     */
    fun query(): CompletableFuture<NamespaceQueryResponse> = query(NamespaceQueryParams.none())

    /** @see query */
    fun query(
        params: NamespaceQueryParams = NamespaceQueryParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<NamespaceQueryResponse>

    /** @see query */
    fun query(
        params: NamespaceQueryParams = NamespaceQueryParams.none()
    ): CompletableFuture<NamespaceQueryResponse> = query(params, RequestOptions.none())

    /** @see query */
    fun query(requestOptions: RequestOptions): CompletableFuture<NamespaceQueryResponse> =
        query(NamespaceQueryParams.none(), requestOptions)

    /**
     * Evaluate recall. Runs a sample of approximate nearest neighbor (ANN) searches alongside
     * exhaustive searches for the same query vectors, and reports how many of the true nearest
     * neighbors the ANN searches found. See https://turbopuffer.com/docs/recall.
     */
    fun recall(): CompletableFuture<NamespaceRecallResponse> = recall(NamespaceRecallParams.none())

    /** @see recall */
    fun recall(
        params: NamespaceRecallParams = NamespaceRecallParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<NamespaceRecallResponse>

    /** @see recall */
    fun recall(
        params: NamespaceRecallParams = NamespaceRecallParams.none()
    ): CompletableFuture<NamespaceRecallResponse> = recall(params, RequestOptions.none())

    /** @see recall */
    fun recall(requestOptions: RequestOptions): CompletableFuture<NamespaceRecallResponse> =
        recall(NamespaceRecallParams.none(), requestOptions)

    /** Get namespace schema. See https://turbopuffer.com/docs/schema. */
    fun schema(): CompletableFuture<NamespaceSchemaResponse> = schema(NamespaceSchemaParams.none())

    /** @see schema */
    fun schema(
        params: NamespaceSchemaParams = NamespaceSchemaParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<NamespaceSchemaResponse>

    /** @see schema */
    fun schema(
        params: NamespaceSchemaParams = NamespaceSchemaParams.none()
    ): CompletableFuture<NamespaceSchemaResponse> = schema(params, RequestOptions.none())

    /** @see schema */
    fun schema(requestOptions: RequestOptions): CompletableFuture<NamespaceSchemaResponse> =
        schema(NamespaceSchemaParams.none(), requestOptions)

    /**
     * Start copying all documents from another namespace into this one. Returns an operation token
     * without waiting for the copy to finish. Use the token to poll for progress and the result or
     * to request cancellation. See https://turbopuffer.com/docs/api-overview#asynchronous-requests.
     */
    fun startCopyFrom(
        params: NamespaceStartCopyFromParams
    ): CompletableFuture<NamespaceStartCopyFromResponse> =
        startCopyFrom(params, RequestOptions.none())

    /** @see startCopyFrom */
    fun startCopyFrom(
        params: NamespaceStartCopyFromParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<NamespaceStartCopyFromResponse>

    /**
     * Update metadata configuration for a namespace. See
     * https://turbopuffer.com/docs/metadata#change-metadata.
     */
    fun updateMetadata(): CompletableFuture<NamespaceMetadata> =
        updateMetadata(NamespaceUpdateMetadataParams.none())

    /** @see updateMetadata */
    fun updateMetadata(
        params: NamespaceUpdateMetadataParams = NamespaceUpdateMetadataParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<NamespaceMetadata>

    /** @see updateMetadata */
    fun updateMetadata(
        params: NamespaceUpdateMetadataParams = NamespaceUpdateMetadataParams.none()
    ): CompletableFuture<NamespaceMetadata> = updateMetadata(params, RequestOptions.none())

    /** @see updateMetadata */
    fun updateMetadata(
        namespaceMetadataPatch: NamespaceMetadataPatch,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<NamespaceMetadata> =
        updateMetadata(
            NamespaceUpdateMetadataParams.builder()
                .namespaceMetadataPatch(namespaceMetadataPatch)
                .build(),
            requestOptions,
        )

    /** @see updateMetadata */
    fun updateMetadata(
        namespaceMetadataPatch: NamespaceMetadataPatch
    ): CompletableFuture<NamespaceMetadata> =
        updateMetadata(namespaceMetadataPatch, RequestOptions.none())

    /** @see updateMetadata */
    fun updateMetadata(requestOptions: RequestOptions): CompletableFuture<NamespaceMetadata> =
        updateMetadata(NamespaceUpdateMetadataParams.none(), requestOptions)

    /** Update namespace schema. See https://turbopuffer.com/docs/schema#change-the-schema. */
    fun updateSchema(): CompletableFuture<NamespaceUpdateSchemaResponse> =
        updateSchema(NamespaceUpdateSchemaParams.none())

    /** @see updateSchema */
    fun updateSchema(
        params: NamespaceUpdateSchemaParams = NamespaceUpdateSchemaParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<NamespaceUpdateSchemaResponse>

    /** @see updateSchema */
    fun updateSchema(
        params: NamespaceUpdateSchemaParams = NamespaceUpdateSchemaParams.none()
    ): CompletableFuture<NamespaceUpdateSchemaResponse> =
        updateSchema(params, RequestOptions.none())

    /** @see updateSchema */
    fun updateSchema(
        schema: com.turbopuffer.models.namespaces.Schema,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<NamespaceUpdateSchemaResponse> =
        updateSchema(NamespaceUpdateSchemaParams.builder().schema(schema).build(), requestOptions)

    /** @see updateSchema */
    fun updateSchema(
        schema: com.turbopuffer.models.namespaces.Schema
    ): CompletableFuture<NamespaceUpdateSchemaResponse> =
        updateSchema(schema, RequestOptions.none())

    /** @see updateSchema */
    fun updateSchema(
        requestOptions: RequestOptions
    ): CompletableFuture<NamespaceUpdateSchemaResponse> =
        updateSchema(NamespaceUpdateSchemaParams.none(), requestOptions)

    /** Create, update, or delete documents. See https://turbopuffer.com/docs/write. */
    fun write(): CompletableFuture<NamespaceWriteResponse> = write(NamespaceWriteParams.none())

    /** @see write */
    fun write(
        params: NamespaceWriteParams = NamespaceWriteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<NamespaceWriteResponse>

    /** @see write */
    fun write(
        params: NamespaceWriteParams = NamespaceWriteParams.none()
    ): CompletableFuture<NamespaceWriteResponse> = write(params, RequestOptions.none())

    /** @see write */
    fun write(requestOptions: RequestOptions): CompletableFuture<NamespaceWriteResponse> =
        write(NamespaceWriteParams.none(), requestOptions)

    /**
     * A view of [NamespaceServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): NamespaceServiceAsync.WithRawResponse

        /** Returns the ID of the namespace. */
        fun id(): String

        /**
         * Returns a raw HTTP response for `post
         * /v2/namespaces/{namespace}?stainless_overload=branchFrom`, but is otherwise the same as
         * [NamespaceServiceAsync.branchFrom].
         */
        fun branchFrom(
            params: NamespaceBranchFromParams
        ): CompletableFuture<HttpResponseFor<NamespaceBranchFromResponse>> =
            branchFrom(params, RequestOptions.none())

        /** @see branchFrom */
        fun branchFrom(
            params: NamespaceBranchFromParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<NamespaceBranchFromResponse>>

        /**
         * Returns a raw HTTP response for `delete
         * /v1/namespaces/{namespace}/operations/{token}?stainless_overload=cancelCopyFrom`, but is
         * otherwise the same as [NamespaceServiceAsync.cancelCopyFrom].
         */
        fun cancelCopyFrom(
            token: String
        ): CompletableFuture<HttpResponseFor<OperationCancellation>> =
            cancelCopyFrom(token, NamespaceCancelCopyFromParams.none())

        /** @see cancelCopyFrom */
        fun cancelCopyFrom(
            token: String,
            params: NamespaceCancelCopyFromParams = NamespaceCancelCopyFromParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<OperationCancellation>> =
            cancelCopyFrom(params.toBuilder().token(token).build(), requestOptions)

        /** @see cancelCopyFrom */
        fun cancelCopyFrom(
            token: String,
            params: NamespaceCancelCopyFromParams = NamespaceCancelCopyFromParams.none(),
        ): CompletableFuture<HttpResponseFor<OperationCancellation>> =
            cancelCopyFrom(token, params, RequestOptions.none())

        /** @see cancelCopyFrom */
        fun cancelCopyFrom(
            params: NamespaceCancelCopyFromParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<OperationCancellation>>

        /** @see cancelCopyFrom */
        fun cancelCopyFrom(
            params: NamespaceCancelCopyFromParams
        ): CompletableFuture<HttpResponseFor<OperationCancellation>> =
            cancelCopyFrom(params, RequestOptions.none())

        /** @see cancelCopyFrom */
        fun cancelCopyFrom(
            token: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<OperationCancellation>> =
            cancelCopyFrom(token, NamespaceCancelCopyFromParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /v1/namespaces/{namespace}/operations/{token}`,
         * but is otherwise the same as [NamespaceServiceAsync.cancelOperation].
         */
        fun cancelOperation(
            token: String
        ): CompletableFuture<HttpResponseFor<OperationCancellation>> =
            cancelOperation(token, NamespaceCancelOperationParams.none())

        /** @see cancelOperation */
        fun cancelOperation(
            token: String,
            params: NamespaceCancelOperationParams = NamespaceCancelOperationParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<OperationCancellation>> =
            cancelOperation(params.toBuilder().token(token).build(), requestOptions)

        /** @see cancelOperation */
        fun cancelOperation(
            token: String,
            params: NamespaceCancelOperationParams = NamespaceCancelOperationParams.none(),
        ): CompletableFuture<HttpResponseFor<OperationCancellation>> =
            cancelOperation(token, params, RequestOptions.none())

        /** @see cancelOperation */
        fun cancelOperation(
            params: NamespaceCancelOperationParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<OperationCancellation>>

        /** @see cancelOperation */
        fun cancelOperation(
            params: NamespaceCancelOperationParams
        ): CompletableFuture<HttpResponseFor<OperationCancellation>> =
            cancelOperation(params, RequestOptions.none())

        /** @see cancelOperation */
        fun cancelOperation(
            token: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<OperationCancellation>> =
            cancelOperation(token, NamespaceCancelOperationParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post
         * /v2/namespaces/{namespace}?stainless_overload=copyFrom`, but is otherwise the same as
         * [NamespaceServiceAsync.copyFrom].
         */
        fun copyFrom(
            params: NamespaceCopyFromParams
        ): CompletableFuture<HttpResponseFor<NamespaceCopyFromResponse>> =
            copyFrom(params, RequestOptions.none())

        /** @see copyFrom */
        fun copyFrom(
            params: NamespaceCopyFromParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<NamespaceCopyFromResponse>>

        /**
         * Returns a raw HTTP response for `delete /v2/namespaces/{namespace}`, but is otherwise the
         * same as [NamespaceServiceAsync.deleteAll].
         */
        fun deleteAll(): CompletableFuture<HttpResponseFor<NamespaceDeleteAllResponse>> =
            deleteAll(NamespaceDeleteAllParams.none())

        /** @see deleteAll */
        fun deleteAll(
            params: NamespaceDeleteAllParams = NamespaceDeleteAllParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<NamespaceDeleteAllResponse>>

        /** @see deleteAll */
        fun deleteAll(
            params: NamespaceDeleteAllParams = NamespaceDeleteAllParams.none()
        ): CompletableFuture<HttpResponseFor<NamespaceDeleteAllResponse>> =
            deleteAll(params, RequestOptions.none())

        /** @see deleteAll */
        fun deleteAll(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<NamespaceDeleteAllResponse>> =
            deleteAll(NamespaceDeleteAllParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /v2/namespaces/{namespace}/explain_query`, but is
         * otherwise the same as [NamespaceServiceAsync.explainQuery].
         */
        fun explainQuery(): CompletableFuture<HttpResponseFor<NamespaceExplainQueryResponse>> =
            explainQuery(NamespaceExplainQueryParams.none())

        /** @see explainQuery */
        fun explainQuery(
            params: NamespaceExplainQueryParams = NamespaceExplainQueryParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<NamespaceExplainQueryResponse>>

        /** @see explainQuery */
        fun explainQuery(
            params: NamespaceExplainQueryParams = NamespaceExplainQueryParams.none()
        ): CompletableFuture<HttpResponseFor<NamespaceExplainQueryResponse>> =
            explainQuery(params, RequestOptions.none())

        /** @see explainQuery */
        fun explainQuery(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<NamespaceExplainQueryResponse>> =
            explainQuery(NamespaceExplainQueryParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /v1/namespaces/{namespace}/hint_cache_warm`, but is
         * otherwise the same as [NamespaceServiceAsync.hintCacheWarm].
         */
        fun hintCacheWarm(): CompletableFuture<HttpResponseFor<NamespaceHintCacheWarmResponse>> =
            hintCacheWarm(NamespaceHintCacheWarmParams.none())

        /** @see hintCacheWarm */
        fun hintCacheWarm(
            params: NamespaceHintCacheWarmParams = NamespaceHintCacheWarmParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<NamespaceHintCacheWarmResponse>>

        /** @see hintCacheWarm */
        fun hintCacheWarm(
            params: NamespaceHintCacheWarmParams = NamespaceHintCacheWarmParams.none()
        ): CompletableFuture<HttpResponseFor<NamespaceHintCacheWarmResponse>> =
            hintCacheWarm(params, RequestOptions.none())

        /** @see hintCacheWarm */
        fun hintCacheWarm(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<NamespaceHintCacheWarmResponse>> =
            hintCacheWarm(NamespaceHintCacheWarmParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /v2/namespaces/{namespace}/metadata`, but is
         * otherwise the same as [NamespaceServiceAsync.metadata].
         */
        fun metadata(): CompletableFuture<HttpResponseFor<NamespaceMetadata>> =
            metadata(NamespaceMetadataParams.none())

        /** @see metadata */
        fun metadata(
            params: NamespaceMetadataParams = NamespaceMetadataParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<NamespaceMetadata>>

        /** @see metadata */
        fun metadata(
            params: NamespaceMetadataParams = NamespaceMetadataParams.none()
        ): CompletableFuture<HttpResponseFor<NamespaceMetadata>> =
            metadata(params, RequestOptions.none())

        /** @see metadata */
        fun metadata(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<NamespaceMetadata>> =
            metadata(NamespaceMetadataParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post
         * /v2/namespaces/{namespace}/query?stainless_overload=multiQuery`, but is otherwise the
         * same as [NamespaceServiceAsync.multiQuery].
         */
        fun multiQuery(
            params: NamespaceMultiQueryParams
        ): CompletableFuture<HttpResponseFor<NamespaceMultiQueryResponse>> =
            multiQuery(params, RequestOptions.none())

        /** @see multiQuery */
        fun multiQuery(
            params: NamespaceMultiQueryParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<NamespaceMultiQueryResponse>>

        /**
         * Returns a raw HTTP response for `get
         * /v1/namespaces/{namespace}/operations/{token}?stainless_overload=pollCopyFrom`, but is
         * otherwise the same as [NamespaceServiceAsync.pollCopyFrom].
         */
        fun pollCopyFrom(
            token: String
        ): CompletableFuture<HttpResponseFor<CopyFromNamespaceOperation>> =
            pollCopyFrom(token, NamespacePollCopyFromParams.none())

        /** @see pollCopyFrom */
        fun pollCopyFrom(
            token: String,
            params: NamespacePollCopyFromParams = NamespacePollCopyFromParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CopyFromNamespaceOperation>> =
            pollCopyFrom(params.toBuilder().token(token).build(), requestOptions)

        /** @see pollCopyFrom */
        fun pollCopyFrom(
            token: String,
            params: NamespacePollCopyFromParams = NamespacePollCopyFromParams.none(),
        ): CompletableFuture<HttpResponseFor<CopyFromNamespaceOperation>> =
            pollCopyFrom(token, params, RequestOptions.none())

        /** @see pollCopyFrom */
        fun pollCopyFrom(
            params: NamespacePollCopyFromParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CopyFromNamespaceOperation>>

        /** @see pollCopyFrom */
        fun pollCopyFrom(
            params: NamespacePollCopyFromParams
        ): CompletableFuture<HttpResponseFor<CopyFromNamespaceOperation>> =
            pollCopyFrom(params, RequestOptions.none())

        /** @see pollCopyFrom */
        fun pollCopyFrom(
            token: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<CopyFromNamespaceOperation>> =
            pollCopyFrom(token, NamespacePollCopyFromParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /v2/namespaces/{namespace}/query`, but is otherwise
         * the same as [NamespaceServiceAsync.query].
         */
        fun query(): CompletableFuture<HttpResponseFor<NamespaceQueryResponse>> =
            query(NamespaceQueryParams.none())

        /** @see query */
        fun query(
            params: NamespaceQueryParams = NamespaceQueryParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<NamespaceQueryResponse>>

        /** @see query */
        fun query(
            params: NamespaceQueryParams = NamespaceQueryParams.none()
        ): CompletableFuture<HttpResponseFor<NamespaceQueryResponse>> =
            query(params, RequestOptions.none())

        /** @see query */
        fun query(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<NamespaceQueryResponse>> =
            query(NamespaceQueryParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /v1/namespaces/{namespace}/_debug/recall`, but is
         * otherwise the same as [NamespaceServiceAsync.recall].
         */
        fun recall(): CompletableFuture<HttpResponseFor<NamespaceRecallResponse>> =
            recall(NamespaceRecallParams.none())

        /** @see recall */
        fun recall(
            params: NamespaceRecallParams = NamespaceRecallParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<NamespaceRecallResponse>>

        /** @see recall */
        fun recall(
            params: NamespaceRecallParams = NamespaceRecallParams.none()
        ): CompletableFuture<HttpResponseFor<NamespaceRecallResponse>> =
            recall(params, RequestOptions.none())

        /** @see recall */
        fun recall(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<NamespaceRecallResponse>> =
            recall(NamespaceRecallParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /v1/namespaces/{namespace}/schema`, but is otherwise
         * the same as [NamespaceServiceAsync.schema].
         */
        fun schema(): CompletableFuture<HttpResponseFor<NamespaceSchemaResponse>> =
            schema(NamespaceSchemaParams.none())

        /** @see schema */
        fun schema(
            params: NamespaceSchemaParams = NamespaceSchemaParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<NamespaceSchemaResponse>>

        /** @see schema */
        fun schema(
            params: NamespaceSchemaParams = NamespaceSchemaParams.none()
        ): CompletableFuture<HttpResponseFor<NamespaceSchemaResponse>> =
            schema(params, RequestOptions.none())

        /** @see schema */
        fun schema(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<NamespaceSchemaResponse>> =
            schema(NamespaceSchemaParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post
         * /v2/namespaces/{namespace}/async?stainless_overload=startCopyFrom`, but is otherwise the
         * same as [NamespaceServiceAsync.startCopyFrom].
         */
        fun startCopyFrom(
            params: NamespaceStartCopyFromParams
        ): CompletableFuture<HttpResponseFor<NamespaceStartCopyFromResponse>> =
            startCopyFrom(params, RequestOptions.none())

        /** @see startCopyFrom */
        fun startCopyFrom(
            params: NamespaceStartCopyFromParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<NamespaceStartCopyFromResponse>>

        /**
         * Returns a raw HTTP response for `patch /v1/namespaces/{namespace}/metadata`, but is
         * otherwise the same as [NamespaceServiceAsync.updateMetadata].
         */
        fun updateMetadata(): CompletableFuture<HttpResponseFor<NamespaceMetadata>> =
            updateMetadata(NamespaceUpdateMetadataParams.none())

        /** @see updateMetadata */
        fun updateMetadata(
            params: NamespaceUpdateMetadataParams = NamespaceUpdateMetadataParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<NamespaceMetadata>>

        /** @see updateMetadata */
        fun updateMetadata(
            params: NamespaceUpdateMetadataParams = NamespaceUpdateMetadataParams.none()
        ): CompletableFuture<HttpResponseFor<NamespaceMetadata>> =
            updateMetadata(params, RequestOptions.none())

        /** @see updateMetadata */
        fun updateMetadata(
            namespaceMetadataPatch: NamespaceMetadataPatch,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<NamespaceMetadata>> =
            updateMetadata(
                NamespaceUpdateMetadataParams.builder()
                    .namespaceMetadataPatch(namespaceMetadataPatch)
                    .build(),
                requestOptions,
            )

        /** @see updateMetadata */
        fun updateMetadata(
            namespaceMetadataPatch: NamespaceMetadataPatch
        ): CompletableFuture<HttpResponseFor<NamespaceMetadata>> =
            updateMetadata(namespaceMetadataPatch, RequestOptions.none())

        /** @see updateMetadata */
        fun updateMetadata(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<NamespaceMetadata>> =
            updateMetadata(NamespaceUpdateMetadataParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /v1/namespaces/{namespace}/schema`, but is
         * otherwise the same as [NamespaceServiceAsync.updateSchema].
         */
        fun updateSchema(): CompletableFuture<HttpResponseFor<NamespaceUpdateSchemaResponse>> =
            updateSchema(NamespaceUpdateSchemaParams.none())

        /** @see updateSchema */
        fun updateSchema(
            params: NamespaceUpdateSchemaParams = NamespaceUpdateSchemaParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<NamespaceUpdateSchemaResponse>>

        /** @see updateSchema */
        fun updateSchema(
            params: NamespaceUpdateSchemaParams = NamespaceUpdateSchemaParams.none()
        ): CompletableFuture<HttpResponseFor<NamespaceUpdateSchemaResponse>> =
            updateSchema(params, RequestOptions.none())

        /** @see updateSchema */
        fun updateSchema(
            schema: com.turbopuffer.models.namespaces.Schema,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<NamespaceUpdateSchemaResponse>> =
            updateSchema(
                NamespaceUpdateSchemaParams.builder().schema(schema).build(),
                requestOptions,
            )

        /** @see updateSchema */
        fun updateSchema(
            schema: com.turbopuffer.models.namespaces.Schema
        ): CompletableFuture<HttpResponseFor<NamespaceUpdateSchemaResponse>> =
            updateSchema(schema, RequestOptions.none())

        /** @see updateSchema */
        fun updateSchema(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<NamespaceUpdateSchemaResponse>> =
            updateSchema(NamespaceUpdateSchemaParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /v2/namespaces/{namespace}`, but is otherwise the
         * same as [NamespaceServiceAsync.write].
         */
        fun write(): CompletableFuture<HttpResponseFor<NamespaceWriteResponse>> =
            write(NamespaceWriteParams.none())

        /** @see write */
        fun write(
            params: NamespaceWriteParams = NamespaceWriteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<NamespaceWriteResponse>>

        /** @see write */
        fun write(
            params: NamespaceWriteParams = NamespaceWriteParams.none()
        ): CompletableFuture<HttpResponseFor<NamespaceWriteResponse>> =
            write(params, RequestOptions.none())

        /** @see write */
        fun write(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<NamespaceWriteResponse>> =
            write(NamespaceWriteParams.none(), requestOptions)
    }
}
