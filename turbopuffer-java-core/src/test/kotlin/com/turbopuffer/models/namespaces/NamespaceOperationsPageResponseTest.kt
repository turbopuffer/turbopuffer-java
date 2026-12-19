// File generated from our OpenAPI spec by Stainless.

package com.turbopuffer.models.namespaces

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.turbopuffer.core.JsonValue
import com.turbopuffer.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class NamespaceOperationsPageResponseTest {

    @Test
    fun create() {
        val namespaceOperationsPageResponse =
            NamespaceOperationsPageResponse.builder()
                .nextCursor("next_cursor")
                .addOperation(
                    Operation.builder()
                        .token("token")
                        .status(Operation.Status.RUNNING)
                        .type("type")
                        .finishTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .progress("progress")
                        .progressPercent(0.0)
                        .result(
                            OperationResult.Success.builder()
                                .success(JsonValue.from(mapOf<String, Any>()))
                                .build()
                        )
                        .startTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .build()

        assertThat(namespaceOperationsPageResponse.nextCursor()).contains("next_cursor")
        assertThat(namespaceOperationsPageResponse.operations())
            .containsExactly(
                Operation.builder()
                    .token("token")
                    .status(Operation.Status.RUNNING)
                    .type("type")
                    .finishTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .progress("progress")
                    .progressPercent(0.0)
                    .result(
                        OperationResult.Success.builder()
                            .success(JsonValue.from(mapOf<String, Any>()))
                            .build()
                    )
                    .startTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val namespaceOperationsPageResponse =
            NamespaceOperationsPageResponse.builder()
                .nextCursor("next_cursor")
                .addOperation(
                    Operation.builder()
                        .token("token")
                        .status(Operation.Status.RUNNING)
                        .type("type")
                        .finishTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .progress("progress")
                        .progressPercent(0.0)
                        .result(
                            OperationResult.Success.builder()
                                .success(JsonValue.from(mapOf<String, Any>()))
                                .build()
                        )
                        .startTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .build()

        val roundtrippedNamespaceOperationsPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(namespaceOperationsPageResponse),
                jacksonTypeRef<NamespaceOperationsPageResponse>(),
            )

        assertThat(roundtrippedNamespaceOperationsPageResponse)
            .isEqualTo(namespaceOperationsPageResponse)
    }
}
