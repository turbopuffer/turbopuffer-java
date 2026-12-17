// File generated from our OpenAPI spec by Stainless.

package com.turbopuffer.models.namespaces

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.turbopuffer.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class OperationSummaryTest {

    @Test
    fun create() {
        val operationSummary =
            OperationSummary.builder()
                .token("token")
                .startTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .status(OperationSummary.Status.RUNNING)
                .type("type")
                .finishTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .progress("progress")
                .build()

        assertThat(operationSummary.token()).isEqualTo("token")
        assertThat(operationSummary.startTime())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(operationSummary.status()).isEqualTo(OperationSummary.Status.RUNNING)
        assertThat(operationSummary.type()).isEqualTo("type")
        assertThat(operationSummary.finishTime())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(operationSummary.progress()).contains("progress")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val operationSummary =
            OperationSummary.builder()
                .token("token")
                .startTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .status(OperationSummary.Status.RUNNING)
                .type("type")
                .finishTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .progress("progress")
                .build()

        val roundtrippedOperationSummary =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(operationSummary),
                jacksonTypeRef<OperationSummary>(),
            )

        assertThat(roundtrippedOperationSummary).isEqualTo(operationSummary)
    }
}
