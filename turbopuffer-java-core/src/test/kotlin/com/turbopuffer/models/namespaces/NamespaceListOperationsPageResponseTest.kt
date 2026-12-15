// File generated from our OpenAPI spec by Stainless.

package com.turbopuffer.models.namespaces

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.turbopuffer.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class NamespaceListOperationsPageResponseTest {

    @Test
    fun create() {
        val namespaceListOperationsPageResponse =
            NamespaceListOperationsPageResponse.builder()
                .nextCursor("next_cursor")
                .addOperation(
                    OperationSummary.builder()
                        .token("token")
                        .startTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .status(OperationSummary.Status.RUNNING)
                        .type("type")
                        .finishTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .build()

        assertThat(namespaceListOperationsPageResponse.nextCursor()).contains("next_cursor")
        assertThat(namespaceListOperationsPageResponse.operations())
            .containsExactly(
                OperationSummary.builder()
                    .token("token")
                    .startTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .status(OperationSummary.Status.RUNNING)
                    .type("type")
                    .finishTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val namespaceListOperationsPageResponse =
            NamespaceListOperationsPageResponse.builder()
                .nextCursor("next_cursor")
                .addOperation(
                    OperationSummary.builder()
                        .token("token")
                        .startTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .status(OperationSummary.Status.RUNNING)
                        .type("type")
                        .finishTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .build()

        val roundtrippedNamespaceListOperationsPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(namespaceListOperationsPageResponse),
                jacksonTypeRef<NamespaceListOperationsPageResponse>(),
            )

        assertThat(roundtrippedNamespaceListOperationsPageResponse)
            .isEqualTo(namespaceListOperationsPageResponse)
    }
}
