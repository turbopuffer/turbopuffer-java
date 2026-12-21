// File generated from our OpenAPI spec by Stainless.

package com.turbopuffer.models.namespaces

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.turbopuffer.core.BaseDeserializer
import com.turbopuffer.core.BaseSerializer
import com.turbopuffer.core.ExcludeMissing
import com.turbopuffer.core.JsonField
import com.turbopuffer.core.JsonMissing
import com.turbopuffer.core.JsonValue
import com.turbopuffer.core.Params
import com.turbopuffer.core.allMaxBy
import com.turbopuffer.core.checkKnown
import com.turbopuffer.core.getOrThrow
import com.turbopuffer.core.http.Headers
import com.turbopuffer.core.http.QueryParams
import com.turbopuffer.core.toImmutable
import com.turbopuffer.errors.TurbopufferInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Query, filter, full-text search and vector search documents. See
 * https://turbopuffer.com/docs/query.
 */
class NamespaceQueryParams
private constructor(
    private val namespace: String?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun namespace(): Optional<String> = Optional.ofNullable(namespace)

    /**
     * Aggregations to compute over all documents in the namespace that match the filters.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun aggregateBy(): Optional<MutableMap<String, TopLevelAggregateBy>> = body.aggregateBy()

    /**
     * Computes additional values on documents returned by a query. Each key is the name of the
     * computed attribute; each value is an expression describing how to compute it.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun computeAttributes(): Optional<MutableMap<String, Expr>> = body.computeAttributes()

    /**
     * The consistency level for a query.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun consistency(): Optional<Consistency> = body.consistency()

    /**
     * A function used to calculate vector similarity.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun distanceMetric(): Optional<DistanceMetric> = body.distanceMetric()

    /**
     * List of attribute names to exclude from the response. All other attributes will be included
     * in the response.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun excludeAttributes(): Optional<List<String>> = body.excludeAttributes()

    /**
     * Exact filters for attributes to refine search results for. Think of it as a SQL WHERE clause.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun filters(): Optional<Filter> = body.filters()

    /**
     * Exact filters for attributes to refine search results for. Think of it as a SQL WHERE clause.
     *
     * Unlike [filters], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _filters(): JsonField<Filter> = body._filters()

    /**
     * Groups documents by the specified attributes (the "group key") before computing aggregates.
     * Aggregates are computed separately for each group.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun groupBy(): Optional<List<GroupBy>> = body.groupBy()

    /**
     * Whether to include attributes in the response.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun includeAttributes(): Optional<IncludeAttributes> = body.includeAttributes()

    /**
     * Limits the documents returned. Either a total, or an object that can also limit how many
     * documents share the same attribute values. With a model `rerank_by`, sets how many candidates
     * to retrieve before reranking.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun limit(): Optional<TopLevelLimit> = body.limit()

    /**
     * Number of documents to skip before returning results. Supported only in v2 queries with an
     * explicit `rank_by` and `top_k` or `limit`.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun offset(): Optional<Long> = body.offset()

    /**
     * Alias of `rank_by`. Only one of the two can be set.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun orderBy(): Optional<RankBy> = body.orderBy()

    /**
     * Alias of `rank_by`. Only one of the two can be set.
     *
     * Unlike [orderBy], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _orderBy(): JsonField<RankBy> = body._orderBy()

    /**
     * How to rank the documents in the namespace.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun rankBy(): Optional<RankBy> = body.rankBy()

    /**
     * How to rank the documents in the namespace.
     *
     * Unlike [rankBy], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _rankBy(): JsonField<RankBy> = body._rankBy()

    /**
     * Rerank retrieved candidates with a model.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun rerankBy(): Optional<RerankModelParams> = body.rerankBy()

    /**
     * Alias for `limit.total`. The number of results to return.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun topK(): Optional<Long> = body.topK()

    /**
     * The encoding to use for vectors in the response. Defaults to `float`.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun vectorEncoding(): Optional<VectorEncoding> = body.vectorEncoding()

    /**
     * Returns the raw JSON value of [aggregateBy].
     *
     * Unlike [aggregateBy], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _aggregateBy(): JsonField<MutableMap<String, TopLevelAggregateBy>> = body._aggregateBy()

    /**
     * Returns the raw JSON value of [computeAttributes].
     *
     * Unlike [computeAttributes], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _computeAttributes(): JsonField<MutableMap<String, Expr>> = body._computeAttributes()

    /**
     * Returns the raw JSON value of [consistency].
     *
     * Unlike [consistency], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _consistency(): JsonField<Consistency> = body._consistency()

    /**
     * Returns the raw JSON value of [distanceMetric].
     *
     * Unlike [distanceMetric], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _distanceMetric(): JsonField<DistanceMetric> = body._distanceMetric()

    /**
     * Returns the raw JSON value of [excludeAttributes].
     *
     * Unlike [excludeAttributes], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _excludeAttributes(): JsonField<List<String>> = body._excludeAttributes()

    /**
     * Returns the raw JSON value of [groupBy].
     *
     * Unlike [groupBy], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _groupBy(): JsonField<List<GroupBy>> = body._groupBy()

    /**
     * Returns the raw JSON value of [includeAttributes].
     *
     * Unlike [includeAttributes], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _includeAttributes(): JsonField<IncludeAttributes> = body._includeAttributes()

    /**
     * Returns the raw JSON value of [limit].
     *
     * Unlike [limit], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _limit(): JsonField<TopLevelLimit> = body._limit()

    /**
     * Returns the raw JSON value of [offset].
     *
     * Unlike [offset], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _offset(): JsonField<Long> = body._offset()

    /**
     * Returns the raw JSON value of [rerankBy].
     *
     * Unlike [rerankBy], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _rerankBy(): JsonField<RerankModelParams> = body._rerankBy()

    /**
     * Returns the raw JSON value of [topK].
     *
     * Unlike [topK], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _topK(): JsonField<Long> = body._topK()

    /**
     * Returns the raw JSON value of [vectorEncoding].
     *
     * Unlike [vectorEncoding], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _vectorEncoding(): JsonField<VectorEncoding> = body._vectorEncoding()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): NamespaceQueryParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [NamespaceQueryParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [NamespaceQueryParams]. */
    class Builder internal constructor() {

        private var namespace: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(namespaceQueryParams: NamespaceQueryParams) = apply {
            namespace = namespaceQueryParams.namespace
            body = namespaceQueryParams.body.toBuilder()
            additionalHeaders = namespaceQueryParams.additionalHeaders.toBuilder()
            additionalQueryParams = namespaceQueryParams.additionalQueryParams.toBuilder()
        }

        fun namespace(namespace: String?) = apply { this.namespace = namespace }

        /** Alias for calling [Builder.namespace] with `namespace.orElse(null)`. */
        fun namespace(namespace: Optional<String>) = namespace(namespace.getOrNull())

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [aggregateBy]
         * - [computeAttributes]
         * - [consistency]
         * - [distanceMetric]
         * - [excludeAttributes]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /** Aggregations to compute over all documents in the namespace that match the filters. */
        fun aggregateBy(aggregateBy: MutableMap<String, TopLevelAggregateBy>) = apply {
            body.aggregateBy(aggregateBy)
        }

        /**
         * Sets [Builder.aggregateBy] to an arbitrary JSON value.
         *
         * You should usually call [Builder.aggregateBy] with a well-typed [AggregateBy] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun aggregateBy(aggregateBy: JsonField<MutableMap<String, TopLevelAggregateBy>>) = apply {
            body.aggregateBy(aggregateBy)
        }

        /**
         * Computes additional values on documents returned by a query. Each key is the name of the
         * computed attribute; each value is an expression describing how to compute it.
         */
        fun computeAttributes(computeAttributes: MutableMap<String, Expr>) = apply {
            body.computeAttributes(computeAttributes)
        }

        /**
         * Sets [Builder.computeAttributes] to an arbitrary JSON value.
         *
         * You should usually call [Builder.computeAttributes] with a well-typed [Expr] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun computeAttributes(computeAttributes: JsonField<MutableMap<String, Expr>>) = apply {
            body.computeAttributes(computeAttributes)
        }

        /** The consistency level for a query. */
        fun consistency(consistency: Consistency) = apply { body.consistency(consistency) }

        /**
         * Sets [Builder.consistency] to an arbitrary JSON value.
         *
         * You should usually call [Builder.consistency] with a well-typed [Consistency] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun consistency(consistency: JsonField<Consistency>) = apply {
            body.consistency(consistency)
        }

        /** Alias for calling [consistency] with `Consistency.ofStrong()`. */
        fun consistencyStrong() = apply { body.consistencyStrong() }

        /** Alias for calling [consistency] with `Consistency.ofEventual(eventual)`. */
        fun consistency(eventual: Consistency.Eventual) = apply { body.consistency(eventual) }

        /** A function used to calculate vector similarity. */
        fun distanceMetric(distanceMetric: DistanceMetric) = apply {
            body.distanceMetric(distanceMetric)
        }

        /**
         * Sets [Builder.distanceMetric] to an arbitrary JSON value.
         *
         * You should usually call [Builder.distanceMetric] with a well-typed [DistanceMetric] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun distanceMetric(distanceMetric: JsonField<DistanceMetric>) = apply {
            body.distanceMetric(distanceMetric)
        }

        /**
         * List of attribute names to exclude from the response. All other attributes will be
         * included in the response.
         */
        fun excludeAttributes(excludeAttributes: List<String>) = apply {
            body.excludeAttributes(excludeAttributes)
        }

        /**
         * Sets [Builder.excludeAttributes] to an arbitrary JSON value.
         *
         * You should usually call [Builder.excludeAttributes] with a well-typed `List<String>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun excludeAttributes(excludeAttributes: JsonField<List<String>>) = apply {
            body.excludeAttributes(excludeAttributes)
        }

        /**
         * Adds a single [String] to [excludeAttributes].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addExcludeAttribute(excludeAttribute: String) = apply {
            body.addExcludeAttribute(excludeAttribute)
        }

        /**
         * Exact filters for attributes to refine search results for. Think of it as a SQL WHERE
         * clause.
         */
        fun filters(filters: Filter) = apply { body.filters(filters) }

        /**
         * Groups documents by the specified attributes (the "group key") before computing
         * aggregates. Aggregates are computed separately for each group.
         */
        fun groupBy(groupBy: List<GroupBy>) = apply { body.groupBy(groupBy) }

        /**
         * Sets [Builder.groupBy] to an arbitrary JSON value.
         *
         * You should usually call [Builder.groupBy] with a well-typed `List<GroupBy>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun groupBy(groupBy: JsonField<List<GroupBy>>) = apply { body.groupBy(groupBy) }

        /**
         * Adds a single [GroupBy] to [Builder.groupBy].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addGroupBy(groupBy: GroupBy) = apply { body.addGroupBy(groupBy) }

        /** Whether to include attributes in the response. */
        fun includeAttributes(includeAttributes: IncludeAttributes) = apply {
            body.includeAttributes(includeAttributes)
        }

        /**
         * Sets [Builder.includeAttributes] to an arbitrary JSON value.
         *
         * You should usually call [Builder.includeAttributes] with a well-typed [IncludeAttributes]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun includeAttributes(includeAttributes: JsonField<IncludeAttributes>) = apply {
            body.includeAttributes(includeAttributes)
        }

        /** Alias for calling [includeAttributes] with `IncludeAttributes.ofBool(bool)`. */
        fun includeAttributes(bool: Boolean) = apply { body.includeAttributes(bool) }

        /** Alias for calling [includeAttributes] with `IncludeAttributes.ofStrings(strings)`. */
        fun includeAttributes(strings: List<String>) = apply { body.includeAttributes(strings) }

        /** Alias for calling [includeAttributes] with `IncludeAttributes.ofStrings(strings)`. */
        fun includeAttributes(vararg strings: String) = apply {
            body.includeAttributes(strings.toList())
        }

        /**
         * Limits the documents returned. Either a total, or an object that can also limit how many
         * documents share the same attribute values. With a model `rerank_by`, sets how many
         * candidates to retrieve before reranking.
         */
        fun limit(limit: TopLevelLimit) = apply { body.limit(limit) }

        /**
         * Sets [Builder.limit] to an arbitrary JSON value.
         *
         * You should usually call [Builder.limit] with a well-typed [Limit] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun limit(limit: JsonField<TopLevelLimit>) = apply { body.limit(limit) }

        /** Alias for calling [limit] with the given total limit. */
        fun limit(integer: Long) = apply { body.limit(integer) }

        /**
         * Number of documents to skip before returning results. Supported only in v2 queries with
         * an explicit `rank_by` and `top_k` or `limit`.
         */
        fun offset(offset: Long) = apply { body.offset(offset) }

        /**
         * Sets [Builder.offset] to an arbitrary JSON value.
         *
         * You should usually call [Builder.offset] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun offset(offset: JsonField<Long>) = apply { body.offset(offset) }

        /** Alias of `rank_by`. Only one of the two can be set. */
        fun orderBy(orderBy: RankBy) = apply { body.orderBy(orderBy) }

        /** How to rank the documents in the namespace. */
        fun rankBy(rankBy: RankBy) = apply { body.rankBy(rankBy) }

        /** Rerank retrieved candidates with a model. */
        fun rerankBy(rerankBy: RerankModelParams) = apply { body.rerankBy(rerankBy) }

        /**
         * Sets [Builder.rerankBy] to an arbitrary JSON value.
         *
         * You should usually call [Builder.rerankBy] with a well-typed [RerankModelParams] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun rerankBy(rerankBy: JsonField<RerankModelParams>) = apply { body.rerankBy(rerankBy) }

        /** Alias for `limit.total`. The number of results to return. */
        fun topK(topK: Long) = apply { body.topK(topK) }

        /**
         * Sets [Builder.topK] to an arbitrary JSON value.
         *
         * You should usually call [Builder.topK] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun topK(topK: JsonField<Long>) = apply { body.topK(topK) }

        /** The encoding to use for vectors in the response. Defaults to `float`. */
        fun vectorEncoding(vectorEncoding: VectorEncoding) = apply {
            body.vectorEncoding(vectorEncoding)
        }

        /**
         * Sets [Builder.vectorEncoding] to an arbitrary JSON value.
         *
         * You should usually call [Builder.vectorEncoding] with a well-typed [VectorEncoding] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun vectorEncoding(vectorEncoding: JsonField<VectorEncoding>) = apply {
            body.vectorEncoding(vectorEncoding)
        }

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            body.additionalProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            body.putAdditionalProperty(key, value)
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.putAllAdditionalProperties(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply { body.removeAdditionalProperty(key) }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            body.removeAllAdditionalProperties(keys)
        }

        fun additionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            additionalHeaders.put(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.put(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            additionalHeaders.replace(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.replace(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply { additionalHeaders.remove(name) }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            additionalHeaders.removeAll(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            additionalQueryParams.put(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.put(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.putAll(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            additionalQueryParams.replace(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.replace(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.replaceAll(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply { additionalQueryParams.remove(key) }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            additionalQueryParams.removeAll(keys)
        }

        /**
         * Returns an immutable instance of [NamespaceQueryParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): NamespaceQueryParams =
            NamespaceQueryParams(
                namespace,
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> namespace ?: ""
            else -> ""
        }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    /** Query, filter, full-text search and vector search documents. */
    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val aggregateBy: JsonField<MutableMap<String, TopLevelAggregateBy>>,
        private val computeAttributes: JsonField<MutableMap<String, Expr>>,
        private val consistency: JsonField<Consistency>,
        private val distanceMetric: JsonField<DistanceMetric>,
        private val excludeAttributes: JsonField<List<String>>,
        private val filters: JsonField<Filter>,
        private val groupBy: JsonField<List<GroupBy>>,
        private val includeAttributes: JsonField<IncludeAttributes>,
        private val limit: JsonField<TopLevelLimit>,
        private val offset: JsonField<Long>,
        private val orderBy: JsonField<RankBy>,
        private val rankBy: JsonField<RankBy>,
        private val rerankBy: JsonField<RerankModelParams>,
        private val topK: JsonField<Long>,
        private val vectorEncoding: JsonField<VectorEncoding>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("aggregate_by")
            @ExcludeMissing
            aggregateBy: JsonField<MutableMap<String, TopLevelAggregateBy>> = JsonMissing.of(),
            @JsonProperty("compute_attributes")
            @ExcludeMissing
            computeAttributes: JsonField<MutableMap<String, Expr>> = JsonMissing.of(),
            @JsonProperty("consistency")
            @ExcludeMissing
            consistency: JsonField<Consistency> = JsonMissing.of(),
            @JsonProperty("distance_metric")
            @ExcludeMissing
            distanceMetric: JsonField<DistanceMetric> = JsonMissing.of(),
            @JsonProperty("exclude_attributes")
            @ExcludeMissing
            excludeAttributes: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("filters") @ExcludeMissing filters: JsonField<Filter> = JsonMissing.of(),
            @JsonProperty("group_by")
            @ExcludeMissing
            groupBy: JsonField<List<GroupBy>> = JsonMissing.of(),
            @JsonProperty("include_attributes")
            @ExcludeMissing
            includeAttributes: JsonField<IncludeAttributes> = JsonMissing.of(),
            @JsonProperty("limit")
            @ExcludeMissing
            limit: JsonField<TopLevelLimit> = JsonMissing.of(),
            @JsonProperty("offset") @ExcludeMissing offset: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("order_by") @ExcludeMissing orderBy: JsonField<RankBy> = JsonMissing.of(),
            @JsonProperty("rank_by") @ExcludeMissing rankBy: JsonField<RankBy> = JsonMissing.of(),
            @JsonProperty("rerank_by")
            @ExcludeMissing
            rerankBy: JsonField<RerankModelParams> = JsonMissing.of(),
            @JsonProperty("top_k") @ExcludeMissing topK: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("vector_encoding")
            @ExcludeMissing
            vectorEncoding: JsonField<VectorEncoding> = JsonMissing.of(),
        ) : this(
            aggregateBy,
            computeAttributes,
            consistency,
            distanceMetric,
            excludeAttributes,
            filters,
            groupBy,
            includeAttributes,
            limit,
            offset,
            orderBy,
            rankBy,
            rerankBy,
            topK,
            vectorEncoding,
            mutableMapOf(),
        )

        /**
         * Aggregations to compute over all documents in the namespace that match the filters.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun aggregateBy(): Optional<MutableMap<String, TopLevelAggregateBy>> =
            aggregateBy.getOptional("aggregate_by")

        /**
         * Computes additional values on documents returned by a query. Each key is the name of the
         * computed attribute; each value is an expression describing how to compute it.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun computeAttributes(): Optional<MutableMap<String, Expr>> =
            computeAttributes.getOptional("compute_attributes")

        /**
         * The consistency level for a query.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun consistency(): Optional<Consistency> = consistency.getOptional("consistency")

        /**
         * A function used to calculate vector similarity.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun distanceMetric(): Optional<DistanceMetric> =
            distanceMetric.getOptional("distance_metric")

        /**
         * List of attribute names to exclude from the response. All other attributes will be
         * included in the response.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun excludeAttributes(): Optional<List<String>> =
            excludeAttributes.getOptional("exclude_attributes")

        /**
         * Exact filters for attributes to refine search results for. Think of it as a SQL WHERE
         * clause.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun filters(): Optional<Filter> = filters.getOptional("filters")

        /**
         * Exact filters for attributes to refine search results for. Think of it as a SQL WHERE
         * clause.
         *
         * Unlike [filters], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("filters") @ExcludeMissing fun _filters(): JsonField<Filter> = filters

        /**
         * Groups documents by the specified attributes (the "group key") before computing
         * aggregates. Aggregates are computed separately for each group.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun groupBy(): Optional<List<GroupBy>> = groupBy.getOptional("group_by")

        /**
         * Whether to include attributes in the response.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun includeAttributes(): Optional<IncludeAttributes> =
            includeAttributes.getOptional("include_attributes")

        /**
         * Limits the documents returned. Either a total, or an object that can also limit how many
         * documents share the same attribute values. With a model `rerank_by`, sets how many
         * candidates to retrieve before reranking.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun limit(): Optional<TopLevelLimit> = limit.getOptional("limit")

        /**
         * Number of documents to skip before returning results. Supported only in v2 queries with
         * an explicit `rank_by` and `top_k` or `limit`.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun offset(): Optional<Long> = offset.getOptional("offset")

        /**
         * Alias of `rank_by`. Only one of the two can be set.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun orderBy(): Optional<RankBy> = orderBy.getOptional("order_by")

        /**
         * Alias of `rank_by`. Only one of the two can be set.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        @JsonProperty("order_by") @ExcludeMissing fun _orderBy(): JsonField<RankBy> = orderBy

        /**
         * How to rank the documents in the namespace.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun rankBy(): Optional<RankBy> = rankBy.getOptional("rank_by")

        /**
         * How to rank the documents in the namespace.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        @JsonProperty("rank_by") @ExcludeMissing fun _rankBy(): JsonField<RankBy> = rankBy

        /**
         * Rerank retrieved candidates with a model.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun rerankBy(): Optional<RerankModelParams> = rerankBy.getOptional("rerank_by")

        /**
         * Alias for `limit.total`. The number of results to return.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun topK(): Optional<Long> = topK.getOptional("top_k")

        /**
         * The encoding to use for vectors in the response. Defaults to `float`.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun vectorEncoding(): Optional<VectorEncoding> =
            vectorEncoding.getOptional("vector_encoding")

        /**
         * Returns the raw JSON value of [aggregateBy].
         *
         * Unlike [aggregateBy], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("aggregate_by")
        @ExcludeMissing
        fun _aggregateBy(): JsonField<MutableMap<String, TopLevelAggregateBy>> = aggregateBy

        /**
         * Returns the raw JSON value of [computeAttributes].
         *
         * Unlike [computeAttributes], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("compute_attributes")
        @ExcludeMissing
        fun _computeAttributes(): JsonField<MutableMap<String, Expr>> = computeAttributes

        /**
         * Returns the raw JSON value of [consistency].
         *
         * Unlike [consistency], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("consistency")
        @ExcludeMissing
        fun _consistency(): JsonField<Consistency> = consistency

        /**
         * Returns the raw JSON value of [distanceMetric].
         *
         * Unlike [distanceMetric], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("distance_metric")
        @ExcludeMissing
        fun _distanceMetric(): JsonField<DistanceMetric> = distanceMetric

        /**
         * Returns the raw JSON value of [excludeAttributes].
         *
         * Unlike [excludeAttributes], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("exclude_attributes")
        @ExcludeMissing
        fun _excludeAttributes(): JsonField<List<String>> = excludeAttributes

        /**
         * Returns the raw JSON value of [groupBy].
         *
         * Unlike [groupBy], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("group_by") @ExcludeMissing fun _groupBy(): JsonField<List<GroupBy>> = groupBy

        /**
         * Returns the raw JSON value of [includeAttributes].
         *
         * Unlike [includeAttributes], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("include_attributes")
        @ExcludeMissing
        fun _includeAttributes(): JsonField<IncludeAttributes> = includeAttributes

        /**
         * Returns the raw JSON value of [limit].
         *
         * Unlike [limit], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("limit") @ExcludeMissing fun _limit(): JsonField<TopLevelLimit> = limit

        /**
         * Returns the raw JSON value of [offset].
         *
         * Unlike [offset], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("offset") @ExcludeMissing fun _offset(): JsonField<Long> = offset

        /**
         * Returns the raw JSON value of [rerankBy].
         *
         * Unlike [rerankBy], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("rerank_by")
        @ExcludeMissing
        fun _rerankBy(): JsonField<RerankModelParams> = rerankBy

        /**
         * Returns the raw JSON value of [topK].
         *
         * Unlike [topK], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("top_k") @ExcludeMissing fun _topK(): JsonField<Long> = topK

        /**
         * Returns the raw JSON value of [vectorEncoding].
         *
         * Unlike [vectorEncoding], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("vector_encoding")
        @ExcludeMissing
        fun _vectorEncoding(): JsonField<VectorEncoding> = vectorEncoding

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [Body]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var aggregateBy: JsonField<MutableMap<String, TopLevelAggregateBy>> =
                JsonMissing.of()
            private var computeAttributes: JsonField<MutableMap<String, Expr>> = JsonMissing.of()
            private var consistency: JsonField<Consistency> = JsonMissing.of()
            private var distanceMetric: JsonField<DistanceMetric> = JsonMissing.of()
            private var excludeAttributes: JsonField<MutableList<String>>? = null
            private var filters: JsonField<Filter> = JsonMissing.of()
            private var groupBy: JsonField<MutableList<GroupBy>>? = null
            private var includeAttributes: JsonField<IncludeAttributes> = JsonMissing.of()
            private var limit: JsonField<TopLevelLimit> = JsonMissing.of()
            private var offset: JsonField<Long> = JsonMissing.of()
            private var orderBy: JsonField<RankBy> = JsonMissing.of()
            private var rankBy: JsonField<RankBy> = JsonMissing.of()
            private var rerankBy: JsonField<RerankModelParams> = JsonMissing.of()
            private var topK: JsonField<Long> = JsonMissing.of()
            private var vectorEncoding: JsonField<VectorEncoding> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                aggregateBy = body.aggregateBy
                computeAttributes = body.computeAttributes
                consistency = body.consistency
                distanceMetric = body.distanceMetric
                excludeAttributes = body.excludeAttributes.map { it.toMutableList() }
                filters = body.filters
                groupBy = body.groupBy.map { it.toMutableList() }
                includeAttributes = body.includeAttributes
                limit = body.limit
                offset = body.offset
                orderBy = body.orderBy
                rankBy = body.rankBy
                rerankBy = body.rerankBy
                topK = body.topK
                vectorEncoding = body.vectorEncoding
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /**
             * Aggregations to compute over all documents in the namespace that match the filters.
             */
            fun aggregateBy(aggregateBy: MutableMap<String, TopLevelAggregateBy>) =
                aggregateBy(JsonField.of(aggregateBy))

            /**
             * Sets [Builder.aggregateBy] to an arbitrary JSON value.
             *
             * You should usually call [Builder.aggregateBy] with a well-typed `MutableMap<String,
             * AggregateBy>` value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun aggregateBy(aggregateBy: JsonField<MutableMap<String, TopLevelAggregateBy>>) =
                apply {
                    this.aggregateBy = aggregateBy
                }

            /**
             * Computes additional values on documents returned by a query. Each key is the name of
             * the computed attribute; each value is an expression describing how to compute it.
             */
            fun computeAttributes(computeAttributes: MutableMap<String, Expr>) =
                computeAttributes(JsonField.of(computeAttributes))

            /**
             * Sets [Builder.computeAttributes] to an arbitrary JSON value.
             *
             * You should usually call [Builder.computeAttributes] with a well-typed
             * `MutableMap<String, Expr>` value instead. This method is primarily for setting the
             * field to an undocumented or not yet supported value.
             */
            fun computeAttributes(computeAttributes: JsonField<MutableMap<String, Expr>>) = apply {
                this.computeAttributes = computeAttributes
            }

            /** The consistency level for a query. */
            fun consistency(consistency: Consistency) = consistency(JsonField.of(consistency))

            /**
             * Sets [Builder.consistency] to an arbitrary JSON value.
             *
             * You should usually call [Builder.consistency] with a well-typed [Consistency] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun consistency(consistency: JsonField<Consistency>) = apply {
                this.consistency = consistency
            }

            /** Alias for calling [consistency] with `Consistency.ofStrong()`. */
            fun consistencyStrong() = consistency(Consistency.ofStrong())

            /** Alias for calling [consistency] with `Consistency.ofEventual(eventual)`. */
            fun consistency(eventual: Consistency.Eventual) =
                consistency(Consistency.ofEventual(eventual))

            /** A function used to calculate vector similarity. */
            fun distanceMetric(distanceMetric: DistanceMetric) =
                distanceMetric(JsonField.of(distanceMetric))

            /**
             * Sets [Builder.distanceMetric] to an arbitrary JSON value.
             *
             * You should usually call [Builder.distanceMetric] with a well-typed [DistanceMetric]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun distanceMetric(distanceMetric: JsonField<DistanceMetric>) = apply {
                this.distanceMetric = distanceMetric
            }

            /**
             * List of attribute names to exclude from the response. All other attributes will be
             * included in the response.
             */
            fun excludeAttributes(excludeAttributes: List<String>) =
                excludeAttributes(JsonField.of(excludeAttributes))

            /**
             * Sets [Builder.excludeAttributes] to an arbitrary JSON value.
             *
             * You should usually call [Builder.excludeAttributes] with a well-typed `List<String>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun excludeAttributes(excludeAttributes: JsonField<List<String>>) = apply {
                this.excludeAttributes = excludeAttributes.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [excludeAttributes].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addExcludeAttribute(excludeAttribute: String) = apply {
                excludeAttributes =
                    (excludeAttributes ?: JsonField.of(mutableListOf())).also {
                        checkKnown("excludeAttributes", it).add(excludeAttribute)
                    }
            }

            /**
             * Exact filters for attributes to refine search results for. Think of it as a SQL WHERE
             * clause.
             */
            fun filters(filters: Filter) = filters(JsonField.of(filters))

            /**
             * Sets [Builder.filters] to an arbitrary JSON value.
             *
             * You should usually call [Builder.filters] with a well-typed [Filter] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun filters(filters: JsonField<Filter>) = apply { this.filters = filters }

            /**
             * Groups documents by the specified attributes (the "group key") before computing
             * aggregates. Aggregates are computed separately for each group.
             */
            fun groupBy(groupBy: List<GroupBy>) = groupBy(JsonField.of(groupBy))

            /**
             * Sets [Builder.groupBy] to an arbitrary JSON value.
             *
             * You should usually call [Builder.groupBy] with a well-typed `List<GroupBy>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun groupBy(groupBy: JsonField<List<GroupBy>>) = apply {
                this.groupBy = groupBy.map { it.toMutableList() }
            }

            /**
             * Adds a single [GroupBy] to [Builder.groupBy].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addGroupBy(groupBy: GroupBy) = apply {
                this.groupBy =
                    (this.groupBy ?: JsonField.of(mutableListOf())).also {
                        checkKnown("groupBy", it).add(groupBy)
                    }
            }

            /** Whether to include attributes in the response. */
            fun includeAttributes(includeAttributes: IncludeAttributes) =
                includeAttributes(JsonField.of(includeAttributes))

            /**
             * Sets [Builder.includeAttributes] to an arbitrary JSON value.
             *
             * You should usually call [Builder.includeAttributes] with a well-typed
             * [IncludeAttributes] value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun includeAttributes(includeAttributes: JsonField<IncludeAttributes>) = apply {
                this.includeAttributes = includeAttributes
            }

            /** Alias for calling [includeAttributes] with `IncludeAttributes.ofBool(bool)`. */
            fun includeAttributes(bool: Boolean) = includeAttributes(IncludeAttributes.ofBool(bool))

            /**
             * Alias for calling [includeAttributes] with `IncludeAttributes.ofStrings(strings)`.
             */
            fun includeAttributes(strings: List<String>) =
                includeAttributes(IncludeAttributes.ofStrings(strings))

            /**
             * Limits the documents returned. Either a total, or an object that can also limit how
             * many documents share the same attribute values. With a model `rerank_by`, sets how
             * many candidates to retrieve before reranking.
             */
            fun limit(limit: TopLevelLimit) = limit(JsonField.of(limit))

            /**
             * Sets [Builder.limit] to an arbitrary JSON value.
             *
             * You should usually call [Builder.limit] with a well-typed [Limit] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun limit(limit: JsonField<TopLevelLimit>) = apply { this.limit = limit }

            /** Alias for calling [limit] with `Limit.builder().total(total).build()`. */
            fun limit(total: Long) = limit(TopLevelLimit.builder().total(total).build())

            /**
             * Number of documents to skip before returning results. Supported only in v2 queries
             * with an explicit `rank_by` and `top_k` or `limit`.
             */
            fun offset(offset: Long) = offset(JsonField.of(offset))

            /**
             * Sets [Builder.offset] to an arbitrary JSON value.
             *
             * You should usually call [Builder.offset] with a well-typed [Long] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun offset(offset: JsonField<Long>) = apply { this.offset = offset }

            /** Alias of `rank_by`. Only one of the two can be set. */
            fun orderBy(orderBy: RankBy) = orderBy(JsonField.of(orderBy))

            /**
             * Sets [Builder.orderBy] to an arbitrary JSON value.
             *
             * You should usually call [Builder.orderBy] with a well-typed [RankBy] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun orderBy(orderBy: JsonField<RankBy>) = apply { this.orderBy = orderBy }

            /** How to rank the documents in the namespace. */
            fun rankBy(rankBy: RankBy) = rankBy(JsonField.of(rankBy))

            /**
             * Sets [Builder.rankBy] to an arbitrary JSON value.
             *
             * You should usually call [Builder.rankBy] with a well-typed [RankBy] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun rankBy(rankBy: JsonField<RankBy>) = apply { this.rankBy = rankBy }

            /** Rerank retrieved candidates with a model. */
            fun rerankBy(rerankBy: RerankModelParams) = rerankBy(JsonField.of(rerankBy))

            /**
             * Sets [Builder.rerankBy] to an arbitrary JSON value.
             *
             * You should usually call [Builder.rerankBy] with a well-typed [RerankModelParams]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun rerankBy(rerankBy: JsonField<RerankModelParams>) = apply {
                this.rerankBy = rerankBy
            }

            /** Alias for `limit.total`. The number of results to return. */
            fun topK(topK: Long) = topK(JsonField.of(topK))

            /**
             * Sets [Builder.topK] to an arbitrary JSON value.
             *
             * You should usually call [Builder.topK] with a well-typed [Long] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun topK(topK: JsonField<Long>) = apply { this.topK = topK }

            /** The encoding to use for vectors in the response. Defaults to `float`. */
            fun vectorEncoding(vectorEncoding: VectorEncoding) =
                vectorEncoding(JsonField.of(vectorEncoding))

            /**
             * Sets [Builder.vectorEncoding] to an arbitrary JSON value.
             *
             * You should usually call [Builder.vectorEncoding] with a well-typed [VectorEncoding]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun vectorEncoding(vectorEncoding: JsonField<VectorEncoding>) = apply {
                this.vectorEncoding = vectorEncoding
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Body =
                Body(
                    aggregateBy,
                    computeAttributes,
                    consistency,
                    distanceMetric,
                    (excludeAttributes ?: JsonMissing.of()).map { it.toImmutable() },
                    filters,
                    (groupBy ?: JsonMissing.of()).map { it.toImmutable() },
                    includeAttributes,
                    limit,
                    offset,
                    orderBy,
                    rankBy,
                    rerankBy,
                    topK,
                    vectorEncoding,
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws TurbopufferInvalidDataException if any value type in this object doesn't match
         *   its expected type.
         */
        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            aggregateBy()
            computeAttributes()
            consistency().ifPresent { it.validate() }
            distanceMetric().ifPresent { it.validate() }
            excludeAttributes()

            includeAttributes().ifPresent { it.validate() }
            limit().ifPresent { it.validate() }
            offset()
            rerankBy().ifPresent { it.validate() }
            topK()
            vectorEncoding().ifPresent { it.validate() }
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: TurbopufferInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (if (aggregateBy.asKnown().isPresent()) 1 else 0) +
                (if (computeAttributes.asKnown().isPresent()) 1 else 0) +
                (consistency.asKnown().getOrNull()?.validity() ?: 0) +
                (distanceMetric.asKnown().getOrNull()?.validity() ?: 0) +
                (excludeAttributes.asKnown().getOrNull()?.size ?: 0) +
                (includeAttributes.asKnown().getOrNull()?.validity() ?: 0) +
                (limit.asKnown().getOrNull()?.validity() ?: 0) +
                (if (offset.asKnown().isPresent) 1 else 0) +
                (rerankBy.asKnown().getOrNull()?.validity() ?: 0) +
                (if (topK.asKnown().isPresent) 1 else 0) +
                (vectorEncoding.asKnown().getOrNull()?.validity() ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                aggregateBy == other.aggregateBy &&
                computeAttributes == other.computeAttributes &&
                consistency == other.consistency &&
                distanceMetric == other.distanceMetric &&
                excludeAttributes == other.excludeAttributes &&
                filters == other.filters &&
                groupBy == other.groupBy &&
                includeAttributes == other.includeAttributes &&
                limit == other.limit &&
                offset == other.offset &&
                orderBy == other.orderBy &&
                rankBy == other.rankBy &&
                rerankBy == other.rerankBy &&
                topK == other.topK &&
                vectorEncoding == other.vectorEncoding &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                aggregateBy,
                computeAttributes,
                consistency,
                distanceMetric,
                excludeAttributes,
                filters,
                groupBy,
                includeAttributes,
                limit,
                offset,
                orderBy,
                rankBy,
                rerankBy,
                topK,
                vectorEncoding,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{aggregateBy=$aggregateBy, computeAttributes=$computeAttributes, consistency=$consistency, distanceMetric=$distanceMetric, excludeAttributes=$excludeAttributes, filters=$filters, groupBy=$groupBy, includeAttributes=$includeAttributes, limit=$limit, offset=$offset, orderBy=$orderBy, rankBy=$rankBy, rerankBy=$rerankBy, topK=$topK, vectorEncoding=$vectorEncoding, additionalProperties=$additionalProperties}"
    }

    /** Aggregations to compute over all documents in the namespace that match the filters. */
    class AggregateBy
    @JsonCreator
    private constructor(
        @com.fasterxml.jackson.annotation.JsonValue
        private val additionalProperties: Map<String, JsonValue>
    ) {

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [AggregateBy]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [AggregateBy]. */
        class Builder internal constructor() {

            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(aggregateBy: AggregateBy) = apply {
                additionalProperties = aggregateBy.additionalProperties.toMutableMap()
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [AggregateBy].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): AggregateBy = AggregateBy(additionalProperties.toImmutable())
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws TurbopufferInvalidDataException if any value type in this object doesn't match
         *   its expected type.
         */
        fun validate(): AggregateBy = apply {
            if (validated) {
                return@apply
            }

            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: TurbopufferInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            additionalProperties.count { (_, value) -> !value.isNull() && !value.isMissing() }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is AggregateBy && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "AggregateBy{additionalProperties=$additionalProperties}"
    }

    /**
     * Computes additional values on documents returned by a query. Each key is the name of the
     * computed attribute; each value is an expression describing how to compute it.
     */
    class ComputeAttributes
    @JsonCreator
    private constructor(
        @com.fasterxml.jackson.annotation.JsonValue
        private val additionalProperties: Map<String, JsonValue>
    ) {

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [ComputeAttributes]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [ComputeAttributes]. */
        class Builder internal constructor() {

            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(computeAttributes: ComputeAttributes) = apply {
                additionalProperties = computeAttributes.additionalProperties.toMutableMap()
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [ComputeAttributes].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): ComputeAttributes = ComputeAttributes(additionalProperties.toImmutable())
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws TurbopufferInvalidDataException if any value type in this object doesn't match
         *   its expected type.
         */
        fun validate(): ComputeAttributes = apply {
            if (validated) {
                return@apply
            }

            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: TurbopufferInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            additionalProperties.count { (_, value) -> !value.isNull() && !value.isMissing() }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is ComputeAttributes && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "ComputeAttributes{additionalProperties=$additionalProperties}"
    }

    /** The consistency level for a query. */
    @JsonDeserialize(using = Consistency.Deserializer::class)
    @JsonSerialize(using = Consistency.Serializer::class)
    class Consistency
    private constructor(
        private val strong: JsonValue? = null,
        private val eventual: Eventual? = null,
        private val _json: JsonValue? = null,
    ) {

        /**
         * Strong consistency. Requires a round-trip to object storage to fetch the latest writes.
         */
        fun strong(): Optional<JsonValue> = Optional.ofNullable(strong)

        /**
         * Eventual consistency. Does not require a round-trip to object storage, but may not see
         * the latest writes.
         */
        fun eventual(): Optional<Eventual> = Optional.ofNullable(eventual)

        fun isStrong(): Boolean = strong != null

        fun isEventual(): Boolean = eventual != null

        /**
         * Strong consistency. Requires a round-trip to object storage to fetch the latest writes.
         */
        fun asStrong(): JsonValue = strong.getOrThrow("strong")

        /**
         * Eventual consistency. Does not require a round-trip to object storage, but may not see
         * the latest writes.
         */
        fun asEventual(): Eventual = eventual.getOrThrow("eventual")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of
         * the SDK gracefully, consider overriding [Visitor.unknown]:
         * ```java
         * import com.turbopuffer.core.JsonValue;
         * import java.util.Optional;
         *
         * Optional<String> result = consistency.accept(new Consistency.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitStrong(JsonValue strong) {
         *         return Optional.of(strong.toString());
         *     }
         *
         *     // ...
         *
         *     @Override
         *     public Optional<String> unknown(JsonValue json) {
         *         // Or inspect the `json`.
         *         return Optional.empty();
         *     }
         * });
         * ```
         *
         * @throws TurbopufferInvalidDataException if [Visitor.unknown] is not overridden in
         *   [visitor] and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                strong != null -> visitor.visitStrong(strong)
                eventual != null -> visitor.visitEventual(eventual)
                else -> visitor.unknown(_json)
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws TurbopufferInvalidDataException if any value type in this object doesn't match
         *   its expected type.
         */
        fun validate(): Consistency = apply {
            if (validated) {
                return@apply
            }

            accept(
                object : Visitor<Unit> {
                    override fun visitStrong(strong: JsonValue) {
                        strong.let {
                            if (it != JsonValue.from(mapOf("level" to "strong"))) {
                                throw TurbopufferInvalidDataException(
                                    "'strong' is invalid, received $it"
                                )
                            }
                        }
                    }

                    override fun visitEventual(eventual: Eventual) {
                        eventual.validate()
                    }
                }
            )
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: TurbopufferInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            accept(
                object : Visitor<Int> {
                    override fun visitStrong(strong: JsonValue) =
                        strong.let {
                            if (it == JsonValue.from(mapOf("level" to "strong"))) 1 else 0
                        }

                    override fun visitEventual(eventual: Eventual) = eventual.validity()

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Consistency && strong == other.strong && eventual == other.eventual
        }

        override fun hashCode(): Int = Objects.hash(strong, eventual)

        override fun toString(): String =
            when {
                strong != null -> "Consistency{strong=$strong}"
                eventual != null -> "Consistency{eventual=$eventual}"
                _json != null -> "Consistency{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Consistency")
            }

        companion object {

            /**
             * Strong consistency. Requires a round-trip to object storage to fetch the latest
             * writes.
             */
            @JvmStatic
            fun ofStrong() = Consistency(strong = JsonValue.from(mapOf("level" to "strong")))

            /**
             * Eventual consistency. Does not require a round-trip to object storage, but may not
             * see the latest writes.
             */
            @JvmStatic fun ofEventual(eventual: Eventual) = Consistency(eventual = eventual)
        }

        /**
         * An interface that defines how to map each variant of [Consistency] to a value of type
         * [T].
         */
        interface Visitor<out T> {

            /**
             * Strong consistency. Requires a round-trip to object storage to fetch the latest
             * writes.
             */
            fun visitStrong(strong: JsonValue): T

            /**
             * Eventual consistency. Does not require a round-trip to object storage, but may not
             * see the latest writes.
             */
            fun visitEventual(eventual: Eventual): T

            /**
             * Maps an unknown variant of [Consistency] to a value of type [T].
             *
             * An instance of [Consistency] can contain an unknown variant if it was deserialized
             * from data that doesn't match any known variant. For example, if the SDK is on an
             * older version than the API, then the API may respond with new variants that the SDK
             * is unaware of.
             *
             * @throws TurbopufferInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw TurbopufferInvalidDataException("Unknown Consistency: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Consistency>(Consistency::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Consistency {
                val json = JsonValue.fromJsonNode(node)
                val level = json.asObject().getOrNull()?.get("level")?.asString()?.getOrNull()

                when (level) {
                    "strong" -> {
                        return tryDeserialize(node, jacksonTypeRef<JsonValue>())
                            ?.let { Consistency(strong = it, _json = json) }
                            ?.takeIf { it.isValid() } ?: Consistency(_json = json)
                    }
                    "eventual" -> {
                        return tryDeserialize(node, jacksonTypeRef<Eventual>())?.let {
                            Consistency(eventual = it, _json = json)
                        } ?: Consistency(_json = json)
                    }
                }

                return Consistency(_json = json)
            }
        }

        internal class Serializer : BaseSerializer<Consistency>(Consistency::class) {

            override fun serialize(
                value: Consistency,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.strong != null -> generator.writeObject(value.strong)
                    value.eventual != null -> generator.writeObject(value.eventual)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Consistency")
                }
            }
        }

        /**
         * Eventual consistency. Does not require a round-trip to object storage, but may not see
         * the latest writes.
         */
        class Eventual
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val level: JsonValue,
            private val maxStalenessSeconds: JsonField<Long>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("level") @ExcludeMissing level: JsonValue = JsonMissing.of(),
                @JsonProperty("max_staleness_seconds")
                @ExcludeMissing
                maxStalenessSeconds: JsonField<Long> = JsonMissing.of(),
            ) : this(level, maxStalenessSeconds, mutableMapOf())

            /**
             * Expected to always return the following:
             * ```java
             * JsonValue.from("eventual")
             * ```
             *
             * However, this method can be useful for debugging and logging (e.g. if the server
             * responded with an unexpected value).
             */
            @JsonProperty("level") @ExcludeMissing fun _level(): JsonValue = level

            /**
             * How long the query may reuse the node's cached view of the namespace before
             * refreshing it from object storage. Defaults to 60.
             *
             * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun maxStalenessSeconds(): Optional<Long> =
                maxStalenessSeconds.getOptional("max_staleness_seconds")

            /**
             * Returns the raw JSON value of [maxStalenessSeconds].
             *
             * Unlike [maxStalenessSeconds], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("max_staleness_seconds")
            @ExcludeMissing
            fun _maxStalenessSeconds(): JsonField<Long> = maxStalenessSeconds

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            @JsonAnyGetter
            @ExcludeMissing
            fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            fun toBuilder() = Builder().from(this)

            companion object {

                /** Returns a mutable builder for constructing an instance of [Eventual]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Eventual]. */
            class Builder internal constructor() {

                private var level: JsonValue = JsonValue.from("eventual")
                private var maxStalenessSeconds: JsonField<Long> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(eventual: Eventual) = apply {
                    level = eventual.level
                    maxStalenessSeconds = eventual.maxStalenessSeconds
                    additionalProperties = eventual.additionalProperties.toMutableMap()
                }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```java
                 * JsonValue.from("eventual")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun level(level: JsonValue) = apply { this.level = level }

                /**
                 * How long the query may reuse the node's cached view of the namespace before
                 * refreshing it from object storage. Defaults to 60.
                 */
                fun maxStalenessSeconds(maxStalenessSeconds: Long) =
                    maxStalenessSeconds(JsonField.of(maxStalenessSeconds))

                /**
                 * Sets [Builder.maxStalenessSeconds] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.maxStalenessSeconds] with a well-typed [Long]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun maxStalenessSeconds(maxStalenessSeconds: JsonField<Long>) = apply {
                    this.maxStalenessSeconds = maxStalenessSeconds
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Eventual].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Eventual =
                    Eventual(level, maxStalenessSeconds, additionalProperties.toMutableMap())
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws TurbopufferInvalidDataException if any value type in this object doesn't
             *   match its expected type.
             */
            fun validate(): Eventual = apply {
                if (validated) {
                    return@apply
                }

                _level().let {
                    if (it != JsonValue.from("eventual")) {
                        throw TurbopufferInvalidDataException("'level' is invalid, received $it")
                    }
                }
                maxStalenessSeconds()
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: TurbopufferInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic
            internal fun validity(): Int =
                level.let { if (it == JsonValue.from("eventual")) 1 else 0 } +
                    (if (maxStalenessSeconds.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Eventual &&
                    level == other.level &&
                    maxStalenessSeconds == other.maxStalenessSeconds &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(level, maxStalenessSeconds, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Eventual{level=$level, maxStalenessSeconds=$maxStalenessSeconds, additionalProperties=$additionalProperties}"
        }
    }

    /**
     * Limits the documents returned. Either a total, or an object that can also limit how many
     * documents share the same attribute values. With a model `rerank_by`, sets how many candidates
     * to retrieve before reranking.
     */
    @JsonDeserialize(using = Limit.Deserializer::class)
    @JsonSerialize(using = Limit.Serializer::class)
    class Limit
    private constructor(
        private val integer: Long? = null,
        private val limit: Limit? = null,
        private val _json: JsonValue? = null,
    ) {

        /** Limits the total number of documents returned. */
        fun integer(): Optional<Long> = Optional.ofNullable(integer)

        /** Limits the documents returned by a query. */
        fun limit(): Optional<Limit> = Optional.ofNullable(limit)

        fun isInteger(): Boolean = integer != null

        fun isLimit(): Boolean = limit != null

        /** Limits the total number of documents returned. */
        fun asInteger(): Long = integer.getOrThrow("integer")

        /** Limits the documents returned by a query. */
        fun asLimit(): Limit = limit.getOrThrow("limit")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of
         * the SDK gracefully, consider overriding [Visitor.unknown]:
         * ```java
         * import com.turbopuffer.core.JsonValue;
         * import java.util.Optional;
         *
         * Optional<String> result = limit.accept(new Limit.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitInteger(Long integer) {
         *         return Optional.of(integer.toString());
         *     }
         *
         *     // ...
         *
         *     @Override
         *     public Optional<String> unknown(JsonValue json) {
         *         // Or inspect the `json`.
         *         return Optional.empty();
         *     }
         * });
         * ```
         *
         * @throws TurbopufferInvalidDataException if [Visitor.unknown] is not overridden in
         *   [visitor] and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                integer != null -> visitor.visitInteger(integer)
                limit != null -> visitor.visitLimit(limit)
                else -> visitor.unknown(_json)
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws TurbopufferInvalidDataException if any value type in this object doesn't match
         *   its expected type.
         */
        fun validate(): Limit = apply {
            if (validated) {
                return@apply
            }

            accept(
                object : Visitor<Unit> {
                    override fun visitInteger(integer: Long) {}

                    override fun visitLimit(limit: Limit) {
                        limit.validate()
                    }
                }
            )
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: TurbopufferInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            accept(
                object : Visitor<Int> {
                    override fun visitInteger(integer: Long) = 1

                    override fun visitLimit(limit: Limit) = limit.validity()

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Limit && integer == other.integer && limit == other.limit
        }

        override fun hashCode(): Int = Objects.hash(integer, limit)

        override fun toString(): String =
            when {
                integer != null -> "Limit{integer=$integer}"
                limit != null -> "Limit{limit=$limit}"
                _json != null -> "Limit{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Limit")
            }

        companion object {

            /** Limits the total number of documents returned. */
            @JvmStatic fun ofInteger(integer: Long) = Limit(integer = integer)

            /** Limits the documents returned by a query. */
            @JvmStatic fun ofLimit(limit: Limit) = Limit(limit = limit)
        }

        /** An interface that defines how to map each variant of [Limit] to a value of type [T]. */
        interface Visitor<out T> {

            /** Limits the total number of documents returned. */
            fun visitInteger(integer: Long): T

            /** Limits the documents returned by a query. */
            fun visitLimit(limit: Limit): T

            /**
             * Maps an unknown variant of [Limit] to a value of type [T].
             *
             * An instance of [Limit] can contain an unknown variant if it was deserialized from
             * data that doesn't match any known variant. For example, if the SDK is on an older
             * version than the API, then the API may respond with new variants that the SDK is
             * unaware of.
             *
             * @throws TurbopufferInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw TurbopufferInvalidDataException("Unknown Limit: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Limit>(Limit::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Limit {
                val json = JsonValue.fromJsonNode(node)

                val bestMatches =
                    sequenceOf(
                            tryDeserialize(node, jacksonTypeRef<Limit>())?.let {
                                Limit(limit = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<Long>())?.let {
                                Limit(integer = it, _json = json)
                            },
                        )
                        .filterNotNull()
                        .allMaxBy { it.validity() }
                        .toList()
                return when (bestMatches.size) {
                    // This can happen if what we're deserializing is completely incompatible with
                    // all the possible variants (e.g. deserializing from boolean).
                    0 -> Limit(_json = json)
                    1 -> bestMatches.single()
                    // If there's more than one match with the highest validity, then use the first
                    // completely valid match, or simply the first match if none are completely
                    // valid.
                    else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                }
            }
        }

        internal class Serializer : BaseSerializer<Limit>(Limit::class) {

            override fun serialize(
                value: Limit,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.integer != null -> generator.writeObject(value.integer)
                    value.limit != null -> generator.writeObject(value.limit)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Limit")
                }
            }
        }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is NamespaceQueryParams &&
            namespace == other.namespace &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(namespace, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "NamespaceQueryParams{namespace=$namespace, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
