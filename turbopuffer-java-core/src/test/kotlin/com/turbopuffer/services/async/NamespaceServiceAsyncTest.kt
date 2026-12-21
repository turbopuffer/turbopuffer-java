// File generated from our OpenAPI spec by Stainless.

package com.turbopuffer.services.async

import com.turbopuffer.client.okhttp.TurbopufferOkHttpClientAsync
import com.turbopuffer.core.JsonValue
import com.turbopuffer.models.namespaces.Columns
import com.turbopuffer.models.namespaces.DistanceMetric
import com.turbopuffer.models.namespaces.Encryption
import com.turbopuffer.models.namespaces.NamespaceBranchFromParams
import com.turbopuffer.models.namespaces.NamespaceCancelCopyFromParams
import com.turbopuffer.models.namespaces.NamespaceCancelOperationParams
import com.turbopuffer.models.namespaces.NamespaceCopyFromParams
import com.turbopuffer.models.namespaces.NamespaceDeleteAllParams
import com.turbopuffer.models.namespaces.NamespaceExplainQueryParams
import com.turbopuffer.models.namespaces.NamespaceHintCacheWarmParams
import com.turbopuffer.models.namespaces.NamespaceMetadataParams
import com.turbopuffer.models.namespaces.NamespaceMetadataPatch
import com.turbopuffer.models.namespaces.NamespaceMultiQueryParams
import com.turbopuffer.models.namespaces.NamespacePollCopyFromParams
import com.turbopuffer.models.namespaces.NamespaceQueryParams
import com.turbopuffer.models.namespaces.NamespaceRecallParams
import com.turbopuffer.models.namespaces.NamespaceSchemaParams
import com.turbopuffer.models.namespaces.NamespaceStartCopyFromParams
import com.turbopuffer.models.namespaces.NamespaceUpdateMetadataParams
import com.turbopuffer.models.namespaces.NamespaceUpdateSchemaParams
import com.turbopuffer.models.namespaces.NamespaceWriteParams
import com.turbopuffer.models.namespaces.RerankModelParams
import com.turbopuffer.models.namespaces.Row
import com.turbopuffer.models.namespaces.ShardingConfig
import com.turbopuffer.models.namespaces.Vector
import com.turbopuffer.models.namespaces.VectorEncoding
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class NamespaceServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun branchFrom() {
        val client = TurbopufferOkHttpClientAsync.builder().apiKey("tpuf_A1...").build()
        val namespaceServiceAsync = client.namespaces()

        val responseFuture =
            namespaceServiceAsync.branchFrom(
                NamespaceBranchFromParams.builder()
                    .namespace("namespace")
                    .sourceNamespace("source_namespace")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun cancelCopyFrom() {
        val client = TurbopufferOkHttpClientAsync.builder().apiKey("tpuf_A1...").build()
        val namespaceServiceAsync = client.namespaces()

        val operationCancellationFuture =
            namespaceServiceAsync.cancelCopyFrom(
                NamespaceCancelCopyFromParams.builder()
                    .namespace("namespace")
                    .token("token")
                    .build()
            )

        val operationCancellation = operationCancellationFuture.get()
        operationCancellation.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun cancelOperation() {
        val client = TurbopufferOkHttpClientAsync.builder().apiKey("tpuf_A1...").build()
        val namespaceServiceAsync = client.namespaces()

        val operationCancellationFuture =
            namespaceServiceAsync.cancelOperation(
                NamespaceCancelOperationParams.builder()
                    .namespace("namespace")
                    .token("token")
                    .build()
            )

        val operationCancellation = operationCancellationFuture.get()
        operationCancellation.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun copyFrom() {
        val client = TurbopufferOkHttpClientAsync.builder().apiKey("tpuf_A1...").build()
        val namespaceServiceAsync = client.namespaces()

        val responseFuture =
            namespaceServiceAsync.copyFrom(
                NamespaceCopyFromParams.builder()
                    .namespace("namespace")
                    .sourceNamespace("source_namespace")
                    .destEncryption(
                        Encryption.CustomerManaged.builder()
                            .keyName("key_name")
                            .encryptionContext(
                                Encryption.CustomerManaged.EncryptionContext.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("string"))
                                    .build()
                            )
                            .build()
                    )
                    .sourceApiKey("source_api_key")
                    .sourceRegion("source_region")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun deleteAll() {
        val client = TurbopufferOkHttpClientAsync.builder().apiKey("tpuf_A1...").build()
        val namespaceServiceAsync = client.namespaces()

        val responseFuture =
            namespaceServiceAsync.deleteAll(
                NamespaceDeleteAllParams.builder().namespace("namespace").build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun explainQuery() {
        val client = TurbopufferOkHttpClientAsync.builder().apiKey("tpuf_A1...").build()
        val namespaceServiceAsync = client.namespaces()

        val responseFuture =
            namespaceServiceAsync.explainQuery(
                NamespaceExplainQueryParams.builder()
                    .namespace("namespace")
                    .aggregateBy(
                        NamespaceExplainQueryParams.AggregateBy.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .computeAttributes(
                        NamespaceExplainQueryParams.ComputeAttributes.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .consistencyStrong()
                    .distanceMetric(DistanceMetric.COSINE_DISTANCE)
                    .addExcludeAttribute("string")
                    .filters(JsonValue.from(mapOf<String, Any>()))
                    .addGroupBy(JsonValue.from(mapOf<String, Any>()))
                    .includeAttributes(true)
                    .limit(0L)
                    .offset(0L)
                    .rankBy(JsonValue.from(mapOf<String, Any>()))
                    .topK(0L)
                    .vectorEncoding(VectorEncoding.FLOAT)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun hintCacheWarm() {
        val client = TurbopufferOkHttpClientAsync.builder().apiKey("tpuf_A1...").build()
        val namespaceServiceAsync = client.namespaces()

        val responseFuture =
            namespaceServiceAsync.hintCacheWarm(
                NamespaceHintCacheWarmParams.builder().namespace("namespace").build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun metadata() {
        val client = TurbopufferOkHttpClientAsync.builder().apiKey("tpuf_A1...").build()
        val namespaceServiceAsync = client.namespaces()

        val namespaceMetadataFuture =
            namespaceServiceAsync.metadata(
                NamespaceMetadataParams.builder().namespace("namespace").build()
            )

        val namespaceMetadata = namespaceMetadataFuture.get()
        namespaceMetadata.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun multiQuery() {
        val client = TurbopufferOkHttpClientAsync.builder().apiKey("tpuf_A1...").build()
        val namespaceServiceAsync = client.namespaces()

        val responseFuture =
            namespaceServiceAsync.multiQuery(
                NamespaceMultiQueryParams.builder()
                    .namespace("namespace")
                    .addQuery(
                        NamespaceMultiQueryParams.Query.builder()
                            .aggregateBy(
                                NamespaceMultiQueryParams.Query.AggregateBy.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                                    .build()
                            )
                            .computeAttributes(
                                NamespaceMultiQueryParams.Query.ComputeAttributes.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                                    .build()
                            )
                            .distanceMetric(DistanceMetric.COSINE_DISTANCE)
                            .addExcludeAttribute("string")
                            .filters(JsonValue.from(mapOf<String, Any>()))
                            .addGroupBy(JsonValue.from(mapOf<String, Any>()))
                            .includeAttributes(true)
                            .limit(0L)
                            .offset(0L)
                            .rankBy(JsonValue.from(mapOf<String, Any>()))
                            .topK(0L)
                            .build()
                    )
                    .consistencyStrong()
                    .limit(0L)
                    .offset(0L)
                    .rerankBy(JsonValue.from(mapOf<String, Any>()))
                    .vectorEncoding(VectorEncoding.FLOAT)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun pollCopyFrom() {
        val client = TurbopufferOkHttpClientAsync.builder().apiKey("tpuf_A1...").build()
        val namespaceServiceAsync = client.namespaces()

        val copyFromNamespaceOperationFuture =
            namespaceServiceAsync.pollCopyFrom(
                NamespacePollCopyFromParams.builder().namespace("namespace").token("token").build()
            )

        val copyFromNamespaceOperation = copyFromNamespaceOperationFuture.get()
        copyFromNamespaceOperation.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun query() {
        val client = TurbopufferOkHttpClientAsync.builder().apiKey("tpuf_A1...").build()
        val namespaceServiceAsync = client.namespaces()

        val responseFuture =
            namespaceServiceAsync.query(
                NamespaceQueryParams.builder()
                    .namespace("namespace")
                    .aggregateBy(
                        NamespaceQueryParams.AggregateBy.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .computeAttributes(
                        NamespaceQueryParams.ComputeAttributes.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .consistencyStrong()
                    .distanceMetric(DistanceMetric.COSINE_DISTANCE)
                    .addExcludeAttribute("string")
                    .filters(JsonValue.from(mapOf<String, Any>()))
                    .addGroupBy(JsonValue.from(mapOf<String, Any>()))
                    .includeAttributes(true)
                    .limit(0L)
                    .offset(0L)
                    .rankBy(JsonValue.from(mapOf<String, Any>()))
                    .rerankBy(
                        RerankModelParams.builder()
                            .attribute("attribute")
                            .model("model")
                            .query("query")
                            .build()
                    )
                    .topK(0L)
                    .vectorEncoding(VectorEncoding.FLOAT)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun recall() {
        val client = TurbopufferOkHttpClientAsync.builder().apiKey("tpuf_A1...").build()
        val namespaceServiceAsync = client.namespaces()

        val responseFuture =
            namespaceServiceAsync.recall(
                NamespaceRecallParams.builder()
                    .namespace("namespace")
                    .filters(JsonValue.from(mapOf<String, Any>()))
                    .includeGroundTruth(true)
                    .num(0L)
                    .rankBy(JsonValue.from(mapOf<String, Any>()))
                    .topK(0L)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun schema() {
        val client = TurbopufferOkHttpClientAsync.builder().apiKey("tpuf_A1...").build()
        val namespaceServiceAsync = client.namespaces()

        val responseFuture =
            namespaceServiceAsync.schema(
                NamespaceSchemaParams.builder().namespace("namespace").build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun startCopyFrom() {
        val client = TurbopufferOkHttpClientAsync.builder().apiKey("tpuf_A1...").build()
        val namespaceServiceAsync = client.namespaces()

        val responseFuture =
            namespaceServiceAsync.startCopyFrom(
                NamespaceStartCopyFromParams.builder()
                    .namespace("namespace")
                    .sourceNamespace("source_namespace")
                    .destEncryption(
                        Encryption.CustomerManaged.builder()
                            .keyName("key_name")
                            .encryptionContext(
                                Encryption.CustomerManaged.EncryptionContext.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("string"))
                                    .build()
                            )
                            .build()
                    )
                    .sourceApiKey("source_api_key")
                    .sourceRegion("source_region")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun updateMetadata() {
        val client = TurbopufferOkHttpClientAsync.builder().apiKey("tpuf_A1...").build()
        val namespaceServiceAsync = client.namespaces()

        val namespaceMetadataFuture =
            namespaceServiceAsync.updateMetadata(
                NamespaceUpdateMetadataParams.builder()
                    .namespace("namespace")
                    .namespaceMetadataPatch(
                        NamespaceMetadataPatch.builder().pinning(true).readOnly(true).build()
                    )
                    .build()
            )

        val namespaceMetadata = namespaceMetadataFuture.get()
        namespaceMetadata.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun updateSchema() {
        val client = TurbopufferOkHttpClientAsync.builder().apiKey("tpuf_A1...").build()
        val namespaceServiceAsync = client.namespaces()

        val responseFuture =
            namespaceServiceAsync.updateSchema(
                NamespaceUpdateSchemaParams.builder()
                    .namespace("namespace")
                    .schema(
                        NamespaceUpdateSchemaParams.Schema.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun write() {
        val client = TurbopufferOkHttpClientAsync.builder().apiKey("tpuf_A1...").build()
        val namespaceServiceAsync = client.namespaces()

        val responseFuture =
            namespaceServiceAsync.write(
                NamespaceWriteParams.builder()
                    .namespace("namespace")
                    .branchFromNamespace("string")
                    .copyFromNamespace("string")
                    .createNamespace(true)
                    .deleteByFilter(JsonValue.from(mapOf<String, Any>()))
                    .deleteByFilterAllowPartial(true)
                    .deleteCondition(JsonValue.from(mapOf<String, Any>()))
                    .addDelete("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .disableBackpressure(true)
                    .distanceMetric(DistanceMetric.COSINE_DISTANCE)
                    .encryption(
                        Encryption.CustomerManaged.builder()
                            .keyName("key_name")
                            .encryptionContext(
                                Encryption.CustomerManaged.EncryptionContext.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("string"))
                                    .build()
                            )
                            .build()
                    )
                    .patchByFilter(
                        NamespaceWriteParams.PatchByFilter.builder()
                            .filters(JsonValue.from(mapOf<String, Any>()))
                            .patch(
                                NamespaceWriteParams.PatchByFilter.Patch.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                                    .build()
                            )
                            .build()
                    )
                    .patchByFilterAllowPartial(true)
                    .patchColumns(
                        Columns.builder()
                            .addId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                            .vectorOfVectors(listOf(Vector.ofNumber(listOf(0.0))))
                            .build()
                    )
                    .patchCondition(JsonValue.from(mapOf<String, Any>()))
                    .addPatchRow(
                        Row.builder()
                            .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                            .vectorOfNumber(listOf(0.0))
                            .build()
                    )
                    .returnAffectedIds(true)
                    .schema(
                        NamespaceWriteParams.Schema.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .sharding(ShardingConfig.builder().numShards(1).build())
                    .upsertColumns(
                        Columns.builder()
                            .addId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                            .vectorOfVectors(listOf(Vector.ofNumber(listOf(0.0))))
                            .build()
                    )
                    .upsertCondition(JsonValue.from(mapOf<String, Any>()))
                    .addUpsertRow(
                        Row.builder()
                            .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                            .vectorOfNumber(listOf(0.0))
                            .build()
                    )
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }
}
