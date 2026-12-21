package com.turbopuffer.models.namespaces

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.turbopuffer.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class OrderByCustomTest {

    private val mapper = jsonMapper()

    private fun assertJson(value: Any, expected: String) {
        assertThat(mapper.readTree(mapper.writeValueAsString(value)))
            .isEqualTo(mapper.readTree(expected))
    }

    @Test
    fun queryParams() {
        val params =
            NamespaceQueryParams.builder()
                .orderBy(RankBy.attribute("ts", RankByAttributeOrder.DESC))
                .topK(3L)
                .build()

        assertJson(params._body(), """{"order_by":["ts","desc"],"top_k":3}""")
        assertThat(params.orderBy()).isPresent
        assertThat(params.rankBy()).isEmpty
    }

    @Test
    fun queryParamsRoundtrip() {
        val body =
            NamespaceQueryParams.Body.builder()
                .orderBy(RankBy.attribute("ts", RankByAttributeOrder.ASC))
                .build()

        val roundtripped =
            mapper.readValue(
                mapper.writeValueAsString(body),
                jacksonTypeRef<NamespaceQueryParams.Body>(),
            )

        // RankBy values don't implement equals, so compare the JSON instead.
        assertThat(roundtripped.orderBy()).isPresent
        assertJson(roundtripped, """{"order_by":["ts","asc"]}""")
    }

    @Test
    fun explainQueryParams() {
        val params =
            NamespaceExplainQueryParams.builder()
                .orderBy(RankBy.attribute("ts", RankByAttributeOrder.ASC))
                .build()

        assertJson(params._body(), """{"order_by":["ts","asc"]}""")
    }

    @Test
    fun multiQuery() {
        val query =
            NamespaceMultiQueryParams.Query.builder()
                .orderBy(RankBy.attribute("ts", RankByAttributeOrder.DESC))
                .topK(1L)
                .build()

        assertJson(query, """{"order_by":["ts","desc"],"top_k":1}""")
    }
}
