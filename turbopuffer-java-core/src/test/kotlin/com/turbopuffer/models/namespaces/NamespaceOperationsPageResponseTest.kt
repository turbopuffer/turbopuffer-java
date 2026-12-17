// File generated from our OpenAPI spec by Stainless.

package com.turbopuffer.models.namespaces

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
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
                    OperationSummary.builder()
                        .token("token")
                        .startTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .status(OperationSummary.Status.RUNNING)
                        .type("type")
                        .finishTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .progress("progress")
                        .build()
                )
                .build()

        assertThat(namespaceOperationsPageResponse.nextCursor()).contains("next_cursor")
        assertThat(namespaceOperationsPageResponse.operations())
            .containsExactly(
                OperationSummary.builder()
                    .token("token")
                    .startTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .status(OperationSummary.Status.RUNNING)
                    .type("type")
                    .finishTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .progress("progress")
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
                    OperationSummary.builder()
                        .token("token")
                        .startTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .status(OperationSummary.Status.RUNNING)
                        .type("type")
                        .finishTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .progress("progress")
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
