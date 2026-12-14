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

internal class CopyFromNamespaceCancellationTest {

    @Test
    fun ofAccepted() {
        val accepted = CopyFromNamespaceCancellation.Accepted.builder().token("token").build()

        val copyFromNamespaceCancellation = CopyFromNamespaceCancellation.ofAccepted(accepted)

        assertThat(copyFromNamespaceCancellation.accepted()).contains(accepted)
        assertThat(copyFromNamespaceCancellation.finished()).isEmpty
    }

    @Test
    fun ofAcceptedRoundtrip() {
        val jsonMapper = jsonMapper()
        val copyFromNamespaceCancellation =
            CopyFromNamespaceCancellation.ofAccepted(
                CopyFromNamespaceCancellation.Accepted.builder().token("token").build()
            )

        val roundtrippedCopyFromNamespaceCancellation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(copyFromNamespaceCancellation),
                jacksonTypeRef<CopyFromNamespaceCancellation>(),
            )

        assertThat(roundtrippedCopyFromNamespaceCancellation)
            .isEqualTo(copyFromNamespaceCancellation)
    }

    @Test
    fun ofFinished() {
        val copyFromNamespaceCancellation = CopyFromNamespaceCancellation.ofFinished()

        assertThat(copyFromNamespaceCancellation.accepted()).isEmpty
        assertThat(copyFromNamespaceCancellation.finished())
            .contains(JsonValue.from(mapOf("status" to "OK")))
    }

    @Test
    fun ofFinishedRoundtrip() {
        val jsonMapper = jsonMapper()
        val copyFromNamespaceCancellation = CopyFromNamespaceCancellation.ofFinished()

        val roundtrippedCopyFromNamespaceCancellation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(copyFromNamespaceCancellation),
                jacksonTypeRef<CopyFromNamespaceCancellation>(),
            )

        assertThat(roundtrippedCopyFromNamespaceCancellation)
            .isEqualTo(copyFromNamespaceCancellation)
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
        val copyFromNamespaceCancellation =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<CopyFromNamespaceCancellation>())

        val e =
            assertThrows<TurbopufferInvalidDataException> {
                copyFromNamespaceCancellation.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
