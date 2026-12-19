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

internal class OperationCancellationTest {

    @Test
    fun ofAccepted() {
        val accepted = OperationCancellation.Accepted.builder().token("token").build()

        val operationCancellation = OperationCancellation.ofAccepted(accepted)

        assertThat(operationCancellation.accepted()).contains(accepted)
        assertThat(operationCancellation.finished()).isEmpty
    }

    @Test
    fun ofAcceptedRoundtrip() {
        val jsonMapper = jsonMapper()
        val operationCancellation =
            OperationCancellation.ofAccepted(
                OperationCancellation.Accepted.builder().token("token").build()
            )

        val roundtrippedOperationCancellation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(operationCancellation),
                jacksonTypeRef<OperationCancellation>(),
            )

        assertThat(roundtrippedOperationCancellation).isEqualTo(operationCancellation)
    }

    @Test
    fun ofFinished() {
        val operationCancellation = OperationCancellation.ofFinished()

        assertThat(operationCancellation.accepted()).isEmpty
        assertThat(operationCancellation.finished())
            .contains(JsonValue.from(mapOf("status" to "OK")))
    }

    @Test
    fun ofFinishedRoundtrip() {
        val jsonMapper = jsonMapper()
        val operationCancellation = OperationCancellation.ofFinished()

        val roundtrippedOperationCancellation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(operationCancellation),
                jacksonTypeRef<OperationCancellation>(),
            )

        assertThat(roundtrippedOperationCancellation).isEqualTo(operationCancellation)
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
        val operationCancellation =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<OperationCancellation>())

        val e = assertThrows<TurbopufferInvalidDataException> { operationCancellation.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
