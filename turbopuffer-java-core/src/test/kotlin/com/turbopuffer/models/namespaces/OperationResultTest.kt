// File generated from our OpenAPI spec by Stainless.

package com.turbopuffer.models.namespaces

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.turbopuffer.core.JsonValue
import com.turbopuffer.core.jsonMapper
import com.turbopuffer.errors.TurbopufferInvalidDataException
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class OperationResultTest {

    @Test
    fun ofSuccess() {
        val success =
            OperationResult.Success.builder().success(JsonValue.from(mapOf<String, Any>())).build()

        val operationResult = OperationResult.ofSuccess(success)

        assertThat(operationResult.success()).contains(success)
        assertThat(operationResult.error()).isEmpty
    }

    @Test
    fun ofSuccessRoundtrip() {
        val jsonMapper = jsonMapper()
        val operationResult =
            OperationResult.ofSuccess(
                OperationResult.Success.builder()
                    .success(JsonValue.from(mapOf<String, Any>()))
                    .build()
            )

        val roundtrippedOperationResult =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(operationResult),
                jacksonTypeRef<OperationResult>(),
            )

        assertThat(roundtrippedOperationResult).isEqualTo(operationResult)
    }

    @Test
    fun ofError() {
        val error =
            OperationResult.Error.builder()
                .error(
                    OperationError.builder()
                        .detail(
                            OperationError.Detail.builder()
                                .error("error")
                                .helpUrl("help_url")
                                .build()
                        )
                        .statusCode(0L)
                        .build()
                )
                .build()

        val operationResult = OperationResult.ofError(error)

        assertThat(operationResult.success()).isEmpty
        assertThat(operationResult.error()).contains(error)
    }

    @Test
    fun ofErrorRoundtrip() {
        val jsonMapper = jsonMapper()
        val operationResult =
            OperationResult.ofError(
                OperationResult.Error.builder()
                    .error(
                        OperationError.builder()
                            .detail(
                                OperationError.Detail.builder()
                                    .error("error")
                                    .helpUrl("help_url")
                                    .build()
                            )
                            .statusCode(0L)
                            .build()
                    )
                    .build()
            )

        val roundtrippedOperationResult =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(operationResult),
                jacksonTypeRef<OperationResult>(),
            )

        assertThat(roundtrippedOperationResult).isEqualTo(operationResult)
    }

    enum class IncompatibleJsonShapeTestCase(val value: JsonValue) {
        BOOLEAN(JsonValue.from(false)),
        STRING(JsonValue.from("invalid")),
        INTEGER(JsonValue.from(-1)),
        FLOAT(JsonValue.from(3.14)),
        ARRAY(JsonValue.from(listOf("invalid", "array"))),
    }

    @ParameterizedTest
    @EnumSource
    fun incompatibleJsonShapeDeserializesToUnknown(testCase: IncompatibleJsonShapeTestCase) {
        val operationResult =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<OperationResult>())

        val e = assertThrows<TurbopufferInvalidDataException> { operationResult.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
