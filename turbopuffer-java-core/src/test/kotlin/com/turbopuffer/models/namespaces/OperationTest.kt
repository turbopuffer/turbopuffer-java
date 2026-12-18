// File generated from our OpenAPI spec by Stainless.

package com.turbopuffer.models.namespaces

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.turbopuffer.core.JsonValue
import com.turbopuffer.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class OperationTest {

    @Test
    fun create() {
        val operation =
            Operation.builder()
                .token("token")
                .startTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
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
                .build()

        assertThat(operation.token()).isEqualTo("token")
        assertThat(operation.startTime())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(operation.status()).isEqualTo(Operation.Status.RUNNING)
        assertThat(operation.type()).isEqualTo("type")
        assertThat(operation.finishTime())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(operation.progress()).contains("progress")
        assertThat(operation.progressPercent()).contains(0.0)
        assertThat(operation.result())
            .contains(
                OperationResult.ofSuccess(
                    OperationResult.Success.builder()
                        .success(JsonValue.from(mapOf<String, Any>()))
                        .build()
                )
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val operation =
            Operation.builder()
                .token("token")
                .startTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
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
                .build()

        val roundtrippedOperation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(operation),
                jacksonTypeRef<Operation>(),
            )

        assertThat(roundtrippedOperation).isEqualTo(operation)
    }
}
