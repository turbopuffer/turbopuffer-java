// File generated from our OpenAPI spec by Stainless.

package com.turbopuffer.services.async

import com.turbopuffer.core.ClientOptions
import com.turbopuffer.core.RequestOptions
import com.turbopuffer.core.checkRequired
import com.turbopuffer.core.handlers.errorBodyHandler
import com.turbopuffer.core.handlers.errorHandler
import com.turbopuffer.core.handlers.jsonHandler
import com.turbopuffer.core.http.HttpMethod
import com.turbopuffer.core.http.HttpRequest
import com.turbopuffer.core.http.HttpResponse
import com.turbopuffer.core.http.HttpResponse.Handler
import com.turbopuffer.core.http.HttpResponseFor
import com.turbopuffer.core.http.json
import com.turbopuffer.core.http.parseable
import com.turbopuffer.core.prepareAsync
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
import kotlin.jvm.optionals.getOrNull

class NamespaceServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    com.turbopuffer.client.NamespaceAsync {

    private val withRawResponse: NamespaceServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): NamespaceServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): NamespaceServiceAsync =
        NamespaceServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun id(): String = withRawResponse.id()

    override fun branchFrom(
        params: NamespaceBranchFromParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<NamespaceBranchFromResponse> =
        // post /v2/namespaces/{namespace}?stainless_overload=branchFrom
        withRawResponse().branchFrom(params, requestOptions).thenApply { it.parse() }

    override fun cancelCopyFrom(
        params: NamespaceCancelCopyFromParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<OperationCancellation> =
        // delete /v1/namespaces/{namespace}/operations/{token}?stainless_overload=cancelCopyFrom
        withRawResponse().cancelCopyFrom(params, requestOptions).thenApply { it.parse() }

    override fun cancelOperation(
        params: NamespaceCancelOperationParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<OperationCancellation> =
        // delete /v1/namespaces/{namespace}/operations/{token}
        withRawResponse().cancelOperation(params, requestOptions).thenApply { it.parse() }

    override fun copyFrom(
        params: NamespaceCopyFromParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<NamespaceCopyFromResponse> =
        // post /v2/namespaces/{namespace}?stainless_overload=copyFrom
        withRawResponse().copyFrom(params, requestOptions).thenApply { it.parse() }

    override fun deleteAll(
        params: NamespaceDeleteAllParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<NamespaceDeleteAllResponse> =
        // delete /v2/namespaces/{namespace}
        withRawResponse().deleteAll(params, requestOptions).thenApply { it.parse() }

    override fun explainQuery(
        params: NamespaceExplainQueryParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<NamespaceExplainQueryResponse> =
        // post /v2/namespaces/{namespace}/explain_query
        withRawResponse().explainQuery(params, requestOptions).thenApply { it.parse() }

    override fun hintCacheWarm(
        params: NamespaceHintCacheWarmParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<NamespaceHintCacheWarmResponse> =
        // get /v1/namespaces/{namespace}/hint_cache_warm
        withRawResponse().hintCacheWarm(params, requestOptions).thenApply { it.parse() }

    override fun metadata(
        params: NamespaceMetadataParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<NamespaceMetadata> =
        // get /v2/namespaces/{namespace}/metadata
        withRawResponse().metadata(params, requestOptions).thenApply { it.parse() }

    override fun multiQuery(
        params: NamespaceMultiQueryParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<NamespaceMultiQueryResponse> =
        // post /v2/namespaces/{namespace}/query?stainless_overload=multiQuery
        withRawResponse().multiQuery(params, requestOptions).thenApply { it.parse() }

    override fun pollCopyFrom(
        params: NamespacePollCopyFromParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<CopyFromNamespaceOperation> =
        // get /v1/namespaces/{namespace}/operations/{token}?stainless_overload=pollCopyFrom
        withRawResponse().pollCopyFrom(params, requestOptions).thenApply { it.parse() }

    override fun query(
        params: NamespaceQueryParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<NamespaceQueryResponse> =
        // post /v2/namespaces/{namespace}/query
        withRawResponse().query(params, requestOptions).thenApply { it.parse() }

    override fun recall(
        params: NamespaceRecallParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<NamespaceRecallResponse> =
        // post /v1/namespaces/{namespace}/_debug/recall
        withRawResponse().recall(params, requestOptions).thenApply { it.parse() }

    override fun schema(
        params: NamespaceSchemaParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<NamespaceSchemaResponse> =
        // get /v1/namespaces/{namespace}/schema
        withRawResponse().schema(params, requestOptions).thenApply { it.parse() }

    override fun startCopyFrom(
        params: NamespaceStartCopyFromParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<NamespaceStartCopyFromResponse> =
        // post /v2/namespaces/{namespace}/async?stainless_overload=startCopyFrom
        withRawResponse().startCopyFrom(params, requestOptions).thenApply { it.parse() }

    override fun updateMetadata(
        params: NamespaceUpdateMetadataParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<NamespaceMetadata> =
        // patch /v1/namespaces/{namespace}/metadata
        withRawResponse().updateMetadata(params, requestOptions).thenApply { it.parse() }

    override fun updateSchema(
        params: NamespaceUpdateSchemaParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<NamespaceUpdateSchemaResponse> =
        // post /v1/namespaces/{namespace}/schema
        withRawResponse().updateSchema(params, requestOptions).thenApply { it.parse() }

    override fun write(
        params: NamespaceWriteParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<NamespaceWriteResponse> =
        // post /v2/namespaces/{namespace}
        withRawResponse().write(params, requestOptions).thenApply { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        com.turbopuffer.client.NamespaceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): NamespaceServiceAsync.WithRawResponse =
            NamespaceServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val branchFromHandler: Handler<NamespaceBranchFromResponse> =
            jsonHandler<NamespaceBranchFromResponse>(clientOptions.jsonMapper)

        override fun branchFrom(
            params: NamespaceBranchFromParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<NamespaceBranchFromResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "v2",
                        "namespaces",
                        checkRequired(
                            "namespace",
                            params._pathParam(0).ifBlank {
                                clientOptions.defaultNamespace().getOrNull()
                            },
                        ),
                    )
                    .putQueryParam("stainless_overload", "branchFrom")
                    .pathQuery("stainless_overload=branchFrom")
                    .body(
                        json(
                            clientOptions.jsonMapper,
                            mapOf("branch_from_namespace" to params._body()),
                        )
                    )
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { branchFromHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val cancelCopyFromHandler: Handler<OperationCancellation> =
            jsonHandler<OperationCancellation>(clientOptions.jsonMapper)

        override fun cancelCopyFrom(
            params: NamespaceCancelCopyFromParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<OperationCancellation>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("token", params.token().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "v1",
                        "namespaces",
                        checkRequired(
                            "namespace",
                            params._pathParam(0).ifBlank {
                                clientOptions.defaultNamespace().getOrNull()
                            },
                        ),
                        "operations",
                        params._pathParam(1),
                    )
                    .putQueryParam("stainless_overload", "cancelCopyFrom")
                    .pathQuery("stainless_overload=cancelCopyFrom")
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { cancelCopyFromHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val cancelOperationHandler: Handler<OperationCancellation> =
            jsonHandler<OperationCancellation>(clientOptions.jsonMapper)

        override fun cancelOperation(
            params: NamespaceCancelOperationParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<OperationCancellation>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("token", params.token().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "v1",
                        "namespaces",
                        checkRequired(
                            "namespace",
                            params._pathParam(0).ifBlank {
                                clientOptions.defaultNamespace().getOrNull()
                            },
                        ),
                        "operations",
                        params._pathParam(1),
                    )
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { cancelOperationHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val copyFromHandler: Handler<NamespaceCopyFromResponse> =
            jsonHandler<NamespaceCopyFromResponse>(clientOptions.jsonMapper)

        override fun copyFrom(
            params: NamespaceCopyFromParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<NamespaceCopyFromResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "v2",
                        "namespaces",
                        checkRequired(
                            "namespace",
                            params._pathParam(0).ifBlank {
                                clientOptions.defaultNamespace().getOrNull()
                            },
                        ),
                    )
                    .putQueryParam("stainless_overload", "copyFrom")
                    .pathQuery("stainless_overload=copyFrom")
                    .body(
                        json(
                            clientOptions.jsonMapper,
                            mapOf("copy_from_namespace" to params._body()),
                        )
                    )
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { copyFromHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        override fun id(): String =
            clientOptions.defaultNamespace().orElseThrow {
                IllegalArgumentException("clientOptions missing namespace ID")
            }

        private val deleteAllHandler: Handler<NamespaceDeleteAllResponse> =
            jsonHandler<NamespaceDeleteAllResponse>(clientOptions.jsonMapper)

        override fun deleteAll(
            params: NamespaceDeleteAllParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<NamespaceDeleteAllResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "v2",
                        "namespaces",
                        checkRequired(
                            "namespace",
                            params._pathParam(0).ifBlank {
                                clientOptions.defaultNamespace().getOrNull()
                            },
                        ),
                    )
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { deleteAllHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val explainQueryHandler: Handler<NamespaceExplainQueryResponse> =
            jsonHandler<NamespaceExplainQueryResponse>(clientOptions.jsonMapper)

        override fun explainQuery(
            params: NamespaceExplainQueryParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<NamespaceExplainQueryResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "v2",
                        "namespaces",
                        checkRequired(
                            "namespace",
                            params._pathParam(0).ifBlank {
                                clientOptions.defaultNamespace().getOrNull()
                            },
                        ),
                        "explain_query",
                    )
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { explainQueryHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val hintCacheWarmHandler: Handler<NamespaceHintCacheWarmResponse> =
            jsonHandler<NamespaceHintCacheWarmResponse>(clientOptions.jsonMapper)

        override fun hintCacheWarm(
            params: NamespaceHintCacheWarmParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<NamespaceHintCacheWarmResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "v1",
                        "namespaces",
                        checkRequired(
                            "namespace",
                            params._pathParam(0).ifBlank {
                                clientOptions.defaultNamespace().getOrNull()
                            },
                        ),
                        "hint_cache_warm",
                    )
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { hintCacheWarmHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val metadataHandler: Handler<NamespaceMetadata> =
            jsonHandler<NamespaceMetadata>(clientOptions.jsonMapper)

        override fun metadata(
            params: NamespaceMetadataParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<NamespaceMetadata>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "v2",
                        "namespaces",
                        checkRequired(
                            "namespace",
                            params._pathParam(0).ifBlank {
                                clientOptions.defaultNamespace().getOrNull()
                            },
                        ),
                        "metadata",
                    )
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { metadataHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val multiQueryHandler: Handler<NamespaceMultiQueryResponse> =
            jsonHandler<NamespaceMultiQueryResponse>(clientOptions.jsonMapper)

        override fun multiQuery(
            params: NamespaceMultiQueryParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<NamespaceMultiQueryResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "v2",
                        "namespaces",
                        checkRequired(
                            "namespace",
                            params._pathParam(0).ifBlank {
                                clientOptions.defaultNamespace().getOrNull()
                            },
                        ),
                        "query",
                    )
                    .putQueryParam("stainless_overload", "multiQuery")
                    .pathQuery("stainless_overload=multiQuery")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { multiQueryHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val pollCopyFromHandler: Handler<CopyFromNamespaceOperation> =
            jsonHandler<CopyFromNamespaceOperation>(clientOptions.jsonMapper)

        override fun pollCopyFrom(
            params: NamespacePollCopyFromParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<CopyFromNamespaceOperation>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("token", params.token().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "v1",
                        "namespaces",
                        checkRequired(
                            "namespace",
                            params._pathParam(0).ifBlank {
                                clientOptions.defaultNamespace().getOrNull()
                            },
                        ),
                        "operations",
                        params._pathParam(1),
                    )
                    .putQueryParam("stainless_overload", "pollCopyFrom")
                    .pathQuery("stainless_overload=pollCopyFrom")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { pollCopyFromHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val queryHandler: Handler<NamespaceQueryResponse> =
            jsonHandler<NamespaceQueryResponse>(clientOptions.jsonMapper)

        override fun query(
            params: NamespaceQueryParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<NamespaceQueryResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "v2",
                        "namespaces",
                        checkRequired(
                            "namespace",
                            params._pathParam(0).ifBlank {
                                clientOptions.defaultNamespace().getOrNull()
                            },
                        ),
                        "query",
                    )
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { queryHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val recallHandler: Handler<NamespaceRecallResponse> =
            jsonHandler<NamespaceRecallResponse>(clientOptions.jsonMapper)

        override fun recall(
            params: NamespaceRecallParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<NamespaceRecallResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "v1",
                        "namespaces",
                        checkRequired(
                            "namespace",
                            params._pathParam(0).ifBlank {
                                clientOptions.defaultNamespace().getOrNull()
                            },
                        ),
                        "_debug",
                        "recall",
                    )
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { recallHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val schemaHandler: Handler<NamespaceSchemaResponse> =
            jsonHandler<NamespaceSchemaResponse>(clientOptions.jsonMapper)

        override fun schema(
            params: NamespaceSchemaParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<NamespaceSchemaResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "v1",
                        "namespaces",
                        checkRequired(
                            "namespace",
                            params._pathParam(0).ifBlank {
                                clientOptions.defaultNamespace().getOrNull()
                            },
                        ),
                        "schema",
                    )
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { schemaHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.values.forEach { it.validate() }
                                }
                            }
                    }
                }
        }

        private val startCopyFromHandler: Handler<NamespaceStartCopyFromResponse> =
            jsonHandler<NamespaceStartCopyFromResponse>(clientOptions.jsonMapper)

        override fun startCopyFrom(
            params: NamespaceStartCopyFromParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<NamespaceStartCopyFromResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "v2",
                        "namespaces",
                        checkRequired(
                            "namespace",
                            params._pathParam(0).ifBlank {
                                clientOptions.defaultNamespace().getOrNull()
                            },
                        ),
                        "async",
                    )
                    .putQueryParam("stainless_overload", "startCopyFrom")
                    .pathQuery("stainless_overload=startCopyFrom")
                    .body(
                        json(
                            clientOptions.jsonMapper,
                            mapOf("copy_from_namespace" to params._body()),
                        )
                    )
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { startCopyFromHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val updateMetadataHandler: Handler<NamespaceMetadata> =
            jsonHandler<NamespaceMetadata>(clientOptions.jsonMapper)

        override fun updateMetadata(
            params: NamespaceUpdateMetadataParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<NamespaceMetadata>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.PATCH)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "v1",
                        "namespaces",
                        checkRequired(
                            "namespace",
                            params._pathParam(0).ifBlank {
                                clientOptions.defaultNamespace().getOrNull()
                            },
                        ),
                        "metadata",
                    )
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { updateMetadataHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val updateSchemaHandler: Handler<NamespaceUpdateSchemaResponse> =
            jsonHandler<NamespaceUpdateSchemaResponse>(clientOptions.jsonMapper)

        override fun updateSchema(
            params: NamespaceUpdateSchemaParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<NamespaceUpdateSchemaResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "v1",
                        "namespaces",
                        checkRequired(
                            "namespace",
                            params._pathParam(0).ifBlank {
                                clientOptions.defaultNamespace().getOrNull()
                            },
                        ),
                        "schema",
                    )
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { updateSchemaHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.values.forEach { it.validate() }
                                }
                            }
                    }
                }
        }

        private val writeHandler: Handler<NamespaceWriteResponse> =
            jsonHandler<NamespaceWriteResponse>(clientOptions.jsonMapper)

        override fun write(
            params: NamespaceWriteParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<NamespaceWriteResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "v2",
                        "namespaces",
                        checkRequired(
                            "namespace",
                            params._pathParam(0).ifBlank {
                                clientOptions.defaultNamespace().getOrNull()
                            },
                        ),
                    )
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { writeHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }
    }
}
