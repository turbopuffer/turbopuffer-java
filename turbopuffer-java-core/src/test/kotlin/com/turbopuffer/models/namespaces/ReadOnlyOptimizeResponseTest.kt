// File generated from our OpenAPI spec by Stainless.

package com.turbopuffer.models.namespaces

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.turbopuffer.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ReadOnlyOptimizeResponseTest {

    @Test
    fun create() {
        val readOnlyOptimizeResponse =
            ReadOnlyOptimizeResponse.builder()
                .billing(
                    WriteBilling.builder()
                        .billableLogicalBytesWritten(0L)
                        .query(
                            QueryBilling.builder()
                                .billableLogicalBytesQueried(0L)
                                .billableLogicalBytesReturned(0L)
                                .build()
                        )
                        .build()
                )
                .status(ReadOnlyOptimizeResponse.Status.OK)
                .message("message")
                .build()

        assertThat(readOnlyOptimizeResponse.billing())
            .isEqualTo(
                WriteBilling.builder()
                    .billableLogicalBytesWritten(0L)
                    .query(
                        QueryBilling.builder()
                            .billableLogicalBytesQueried(0L)
                            .billableLogicalBytesReturned(0L)
                            .build()
                    )
                    .build()
            )
        assertThat(readOnlyOptimizeResponse.status()).isEqualTo(ReadOnlyOptimizeResponse.Status.OK)
        assertThat(readOnlyOptimizeResponse.message()).contains("message")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val readOnlyOptimizeResponse =
            ReadOnlyOptimizeResponse.builder()
                .billing(
                    WriteBilling.builder()
                        .billableLogicalBytesWritten(0L)
                        .query(
                            QueryBilling.builder()
                                .billableLogicalBytesQueried(0L)
                                .billableLogicalBytesReturned(0L)
                                .build()
                        )
                        .build()
                )
                .status(ReadOnlyOptimizeResponse.Status.OK)
                .message("message")
                .build()

        val roundtrippedReadOnlyOptimizeResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(readOnlyOptimizeResponse),
                jacksonTypeRef<ReadOnlyOptimizeResponse>(),
            )

        assertThat(roundtrippedReadOnlyOptimizeResponse).isEqualTo(readOnlyOptimizeResponse)
    }
}
