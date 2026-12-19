// File generated from our OpenAPI spec by Stainless.

package com.turbopuffer.services.blocking

import com.turbopuffer.client.okhttp.TurbopufferOkHttpClient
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

internal class NamespaceServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun branchFrom() {
        val client = TurbopufferOkHttpClient.builder().apiKey("tpuf_A1...").build()
        val namespaceService = client.namespaces()

        val response =
            namespaceService.branchFrom(
                NamespaceBranchFromParams.builder()
                    .namespace("namespace")
                    .sourceNamespace("source_namespace")
                    .build()
            )

        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun cancelCopyFrom() {
        val client = TurbopufferOkHttpClient.builder().apiKey("tpuf_A1...").build()
        val namespaceService = client.namespaces()

        val operationCancellation =
            namespaceService.cancelCopyFrom(
                NamespaceCancelCopyFromParams.builder()
                    .namespace("namespace")
                    .token("token")
                    .build()
            )

        operationCancellation.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun cancelOperation() {
        val client = TurbopufferOkHttpClient.builder().apiKey("tpuf_A1...").build()
        val namespaceService = client.namespaces()

        val operationCancellation =
            namespaceService.cancelOperation(
                NamespaceCancelOperationParams.builder()
                    .namespace("namespace")
                    .token("token")
                    .build()
            )

        operationCancellation.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun copyFrom() {
        val client = TurbopufferOkHttpClient.builder().apiKey("tpuf_A1...").build()
        val namespaceService = client.namespaces()

        val response =
            namespaceService.copyFrom(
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

        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun deleteAll() {
        val client = TurbopufferOkHttpClient.builder().apiKey("tpuf_A1...").build()
        val namespaceService = client.namespaces()

        val response =
            namespaceService.deleteAll(
                NamespaceDeleteAllParams.builder().namespace("namespace").build()
            )

        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun explainQuery() {
        val client = TurbopufferOkHttpClient.builder().apiKey("tpuf_A1...").build()
        val namespaceService = client.namespaces()

        val response =
            namespaceService.explainQuery(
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

        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun hintCacheWarm() {
        val client = TurbopufferOkHttpClient.builder().apiKey("tpuf_A1...").build()
        val namespaceService = client.namespaces()

        val response =
            namespaceService.hintCacheWarm(
                NamespaceHintCacheWarmParams.builder().namespace("namespace").build()
            )

        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun metadata() {
        val client = TurbopufferOkHttpClient.builder().apiKey("tpuf_A1...").build()
        val namespaceService = client.namespaces()

        val namespaceMetadata =
            namespaceService.metadata(
                NamespaceMetadataParams.builder().namespace("namespace").build()
            )

        namespaceMetadata.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun multiQuery() {
        val client = TurbopufferOkHttpClient.builder().apiKey("tpuf_A1...").build()
        val namespaceService = client.namespaces()

        val response =
            namespaceService.multiQuery(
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

        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun pollCopyFrom() {
        val client = TurbopufferOkHttpClient.builder().apiKey("tpuf_A1...").build()
        val namespaceService = client.namespaces()

        val copyFromNamespaceOperation =
            namespaceService.pollCopyFrom(
                NamespacePollCopyFromParams.builder().namespace("namespace").token("token").build()
            )

        copyFromNamespaceOperation.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun query() {
        val client = TurbopufferOkHttpClient.builder().apiKey("tpuf_A1...").build()
        val namespaceService = client.namespaces()

        val response =
            namespaceService.query(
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

        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun recall() {
        val client = TurbopufferOkHttpClient.builder().apiKey("tpuf_A1...").build()
        val namespaceService = client.namespaces()

        val response =
            namespaceService.recall(
                NamespaceRecallParams.builder()
                    .namespace("namespace")
                    .filters(JsonValue.from(mapOf<String, Any>()))
                    .includeGroundTruth(true)
                    .num(0L)
                    .rankBy(JsonValue.from(mapOf<String, Any>()))
                    .topK(0L)
                    .build()
            )

        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun schema() {
        val client = TurbopufferOkHttpClient.builder().apiKey("tpuf_A1...").build()
        val namespaceService = client.namespaces()

        val response =
            namespaceService.schema(NamespaceSchemaParams.builder().namespace("namespace").build())

        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun startCopyFrom() {
        val client = TurbopufferOkHttpClient.builder().apiKey("tpuf_A1...").build()
        val namespaceService = client.namespaces()

        val response =
            namespaceService.startCopyFrom(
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

        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun updateMetadata() {
        val client = TurbopufferOkHttpClient.builder().apiKey("tpuf_A1...").build()
        val namespaceService = client.namespaces()

        val namespaceMetadata =
            namespaceService.updateMetadata(
                NamespaceUpdateMetadataParams.builder()
                    .namespace("namespace")
                    .namespaceMetadataPatch(
                        NamespaceMetadataPatch.builder().pinning(true).readOnly(true).build()
                    )
                    .build()
            )

        namespaceMetadata.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun updateSchema() {
        val client = TurbopufferOkHttpClient.builder().apiKey("tpuf_A1...").build()
        val namespaceService = client.namespaces()

        val response =
            namespaceService.updateSchema(
                NamespaceUpdateSchemaParams.builder()
                    .namespace("namespace")
                    .schema(
                        NamespaceUpdateSchemaParams.Schema.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .build()
            )

        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun write() {
        val client = TurbopufferOkHttpClient.builder().apiKey("tpuf_A1...").build()
        val namespaceService = client.namespaces()

        val response =
            namespaceService.write(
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

        response.validate()
    }
}
