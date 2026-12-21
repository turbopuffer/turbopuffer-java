package com.turbopuffer.models.namespaces

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AggregateExprTest {

    @Test
    fun aggregateByExpressions() {
        assertThat(AggregateBy.sum("price").toString()).isEqualTo("""["Sum","price"]""")
        assertThat(AggregateBy.sum(AggregateExpr.attr("price")).toString())
            .isEqualTo("""["Sum","price"]""")
        assertThat(
                AggregateBy.avg(
                        AggregateExpr.sub(
                            AggregateExpr.attr("finished_at"),
                            AggregateExpr.attr("created_at"),
                        )
                    )
                    .toString()
            )
            .isEqualTo("""["Avg",["Sub","finished_at","created_at"]]""")
        assertThat(
                AggregateBy.approxPercentile(
                        AggregateExpr.mul(
                            AggregateExpr.attr("price"),
                            AggregateExprOperand.literal(100),
                        ),
                        0.99,
                    )
                    .toString()
            )
            .isEqualTo("""["ApproxPercentile",["Mul","price",100],0.99]""")
        assertThat(
                AggregateExpr.div(AggregateExpr.attr("total"), AggregateExprOperand.literal(2.5))
                    .toString()
            )
            .isEqualTo("""["Div","total",2.5]""")
        assertThat(
                AggregateBy.sum(
                        AggregateExpr.add(
                            AggregateExpr.attr("quantity"),
                            AggregateExpr.cast(NumericType.INT, "bonus"),
                        )
                    )
                    .toString()
            )
            .isEqualTo("""["Sum",["Add","quantity",["Cast","int","bonus"]]]""")
    }

    @Test
    fun groupByExpressions() {
        assertThat(
                GroupBy.expr(
                        "hour",
                        GroupByFunction.aggregateExpr(
                            AggregateExpr.dateTrunc(DateUnit.HOUR, "created_at")
                        ),
                    )
                    .toString()
            )
            .isEqualTo("""{"hour":["DateTrunc","hour","created_at"]}""")
        assertThat(GroupBy.expr("tag", GroupByFunction.forEachUnique("tags")).toString())
            .isEqualTo("""{"tag":["ForEachUnique","tags"]}""")
    }
}
