// File generated from our OpenAPI spec by Stainless.

package com.turbopuffer.models.namespaces

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.turbopuffer.core.ExcludeMissing
import com.turbopuffer.core.JsonField
import com.turbopuffer.core.JsonMissing
import com.turbopuffer.core.JsonValue
import com.turbopuffer.core.Params
import com.turbopuffer.core.checkKnown
import com.turbopuffer.core.checkRequired
import com.turbopuffer.core.http.Headers
import com.turbopuffer.core.http.QueryParams
import com.turbopuffer.core.toImmutable
import com.turbopuffer.errors.TurbopufferInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Create, update, or delete documents. See https://turbopuffer.com/docs/write. */
class NamespaceWriteParams
private constructor(
    private val namespace: String?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun namespace(): Optional<String> = Optional.ofNullable(namespace)

    /**
     * Creates an instant, copy-on-write clone of another namespace. The destination namespace must
     * be empty. After branching, writes to either namespace don't affect the other.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun branchFromNamespace(): Optional<BranchFromNamespaceParams> = body.branchFromNamespace()

    /**
     * Copies all documents from another namespace into this one. The destination namespace must be
     * empty. Either the name of a namespace in the same organization and region, or a configuration
     * object to copy from another organization or region.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun copyFromNamespace(): Optional<CopyFromNamespaceParams> = body.copyFromNamespace()

    /**
     * If `true`, ensures the namespace is created, even if the request writes no documents.
     * Creating an empty namespace requires the `id` type to be declared in `schema`. If `false`, a
     * namespace is never created, and a 404 is returned if it does not exist. If omitted, a
     * namespace is created by the first request that writes documents.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun createNamespace(): Optional<Boolean> = body.createNamespace()

    /**
     * Deletes every document that matches this filter. Uses the same syntax as `filters` in a
     * query. Applied before any other write operations in the same request. `delete_condition`
     * doesn't apply to it.
     */
    fun deleteByFilter(): Optional<Filter> = body.deleteByFilter()

    /**
     * If `true`, a `delete_by_filter` that matches more than the maximum number of documents (see
     * https://turbopuffer.com/docs/limits) deletes up to that maximum, and sets `rows_remaining` in
     * the response if more documents may match. Repeat the request to delete the rest. If `false`,
     * such a request fails and deletes nothing.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun deleteByFilterAllowPartial(): Optional<Boolean> = body.deleteByFilterAllowPartial()

    /**
     * A condition evaluated against the current value of each document targeted by a delete write.
     * Only documents that pass the condition are deleted.
     *
     * This arbitrary value can be deserialized into a custom type using the `convert` method:
     * ```java
     * MyClass myObject = namespaceWriteParams.deleteCondition().convert(MyClass.class);
     * ```
     */
    fun deleteCondition(): Optional<Filter> = body.deleteCondition()

    /**
     * The IDs of documents to delete.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun deletes(): Optional<List<Id>> = body.deletes()

    /**
     * Disables write throttling (HTTP 429 responses) when a namespace's unindexed data exceeds its
     * limit, such as during initial data loading or bulk updates. While over the limit, strongly
     * consistent queries fail, so use eventual consistency instead, which searches only part of the
     * unindexed data.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun disableBackpressure(): Optional<Boolean> = body.disableBackpressure()

    /**
     * A function used to calculate vector similarity.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun distanceMetric(): Optional<DistanceMetric> = body.distanceMetric()

    /**
     * The encryption configuration for a namespace.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun encryption(): Optional<Encryption> = body.encryption()

    /**
     * Sets the attributes in `patch` on every document that matches `filters`. Applied after
     * `delete_by_filter` but before any other write operations in the same request.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun patchByFilter(): Optional<PatchByFilter> = body.patchByFilter()

    /**
     * If `true`, a `patch_by_filter` that matches more than the maximum number of documents (see
     * https://turbopuffer.com/docs/limits) patches up to that maximum, and sets `rows_remaining` in
     * the response if more documents may match. Repeat the request to patch the rest. If `false`,
     * such a request fails and patches nothing.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun patchByFilterAllowPartial(): Optional<Boolean> = body.patchByFilterAllowPartial()

    /**
     * Documents to patch, in a columnar format. Like `upsert_columns`, but only the specified
     * attributes are written. Patches to IDs that don't exist are ignored. Vector attributes and
     * embedding sources can't be patched.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun patchColumns(): Optional<Columns> = body.patchColumns()

    /**
     * A condition evaluated against the current value of each document targeted by a patch write.
     * Only documents that pass the condition are patched.
     *
     * This arbitrary value can be deserialized into a custom type using the `convert` method:
     * ```java
     * MyClass myObject = namespaceWriteParams.patchCondition().convert(MyClass.class);
     * ```
     */
    fun patchCondition(): Optional<Filter> = body.patchCondition()

    /**
     * Documents to patch, in a row-based format. Like `upsert_rows`, but only the specified
     * attributes are written. Patches to IDs that don't exist are ignored. Vector attributes and
     * embedding sources can't be patched.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun patchRows(): Optional<List<Row>> = body.patchRows()

    /**
     * If true, return the IDs of affected rows (deleted, patched, upserted) in the response. For
     * filtered and conditional writes, only IDs for writes that succeeded will be included.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun returnAffectedIds(): Optional<Boolean> = body.returnAffectedIds()

    /**
     * The schema of the attributes attached to the documents.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun schema(): Optional<TopLevelSchema> = body.schema()

    /**
     * Configuration for namespace sharding, which partitions a namespace's documents across
     * multiple internal shards to scale indexing and query throughput beyond a single machine.
     * Sharding can only be configured on a namespace's inaugural write, and cannot be added to or
     * changed on an existing namespace.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun sharding(): Optional<ShardingConfig> = body.sharding()

    /**
     * Documents to upsert, in a columnar format. Existing documents with matching IDs are
     * overwritten entirely. Use `patch_columns` to update only specific attributes.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun upsertColumns(): Optional<Columns> = body.upsertColumns()

    /**
     * A condition evaluated against the current value of each document targeted by an upsert write.
     * Only documents that pass the condition are upserted.
     *
     * This arbitrary value can be deserialized into a custom type using the `convert` method:
     * ```java
     * MyClass myObject = namespaceWriteParams.upsertCondition().convert(MyClass.class);
     * ```
     */
    fun upsertCondition(): Optional<Filter> = body.upsertCondition()

    /**
     * Documents to upsert, in a row-based format. Each row has an `id` and any number of other
     * attributes. Existing documents with matching IDs are overwritten entirely. Use `patch_rows`
     * to update only specific attributes. If the namespace has vector attributes, every document
     * must include all of them.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun upsertRows(): Optional<List<Row>> = body.upsertRows()

    /**
     * Returns the raw JSON value of [branchFromNamespace].
     *
     * Unlike [branchFromNamespace], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _branchFromNamespace(): JsonField<BranchFromNamespaceParams> = body._branchFromNamespace()

    /**
     * Returns the raw JSON value of [copyFromNamespace].
     *
     * Unlike [copyFromNamespace], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _copyFromNamespace(): JsonField<CopyFromNamespaceParams> = body._copyFromNamespace()

    /**
     * Returns the raw JSON value of [createNamespace].
     *
     * Unlike [createNamespace], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _createNamespace(): JsonField<Boolean> = body._createNamespace()

    /**
     * Returns the raw JSON value of [deleteByFilter].
     *
     * Unlike [deleteByFilter], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _deleteByFilter(): JsonField<Filter> = body._deleteByFilter()

    /**
     * Returns the raw JSON value of [deleteCondition].
     *
     * Unlike [deleteCondition], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _deleteCondition(): JsonField<Filter> = body._deleteCondition()

    /**
     * Returns the raw JSON value of [deletes].
     *
     * Unlike [deletes], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _deletes(): JsonField<List<Id>> = body._deletes()

    /**
     * Returns the raw JSON value of [disableBackpressure].
     *
     * Unlike [disableBackpressure], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _disableBackpressure(): JsonField<Boolean> = body._disableBackpressure()

    /**
     * Returns the raw JSON value of [distanceMetric].
     *
     * Unlike [distanceMetric], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _distanceMetric(): JsonField<DistanceMetric> = body._distanceMetric()

    /**
     * Returns the raw JSON value of [encryption].
     *
     * Unlike [encryption], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _encryption(): JsonField<Encryption> = body._encryption()

    /**
     * Returns the raw JSON value of [patchByFilter].
     *
     * Unlike [patchByFilter], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _patchByFilter(): JsonField<PatchByFilter> = body._patchByFilter()

    /**
     * Returns the raw JSON value of [patchByFilterAllowPartial].
     *
     * Unlike [patchByFilterAllowPartial], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    fun _patchByFilterAllowPartial(): JsonField<Boolean> = body._patchByFilterAllowPartial()

    /**
     * Returns the raw JSON value of [patchColumns].
     *
     * Unlike [patchColumns], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _patchColumns(): JsonField<Columns> = body._patchColumns()

    /**
     * Returns the raw JSON value of [patchCondition].
     *
     * Unlike [patchCondition], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _patchCondition(): JsonField<Filter> = body._patchCondition()

    /**
     * Returns the raw JSON value of [patchRows].
     *
     * Unlike [patchRows], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _patchRows(): JsonField<List<Row>> = body._patchRows()

    /**
     * Returns the raw JSON value of [returnAffectedIds].
     *
     * Unlike [returnAffectedIds], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _returnAffectedIds(): JsonField<Boolean> = body._returnAffectedIds()

    /**
     * Returns the raw JSON value of [schema].
     *
     * Unlike [schema], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _schema(): JsonField<TopLevelSchema> = body._schema()

    /**
     * Returns the raw JSON value of [sharding].
     *
     * Unlike [sharding], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _sharding(): JsonField<ShardingConfig> = body._sharding()

    /**
     * Returns the raw JSON value of [upsertColumns].
     *
     * Unlike [upsertColumns], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _upsertColumns(): JsonField<Columns> = body._upsertColumns()

    /**
     * Returns the raw JSON value of [upsertCondition].
     *
     * Unlike [upsertCondition], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _upsertCondition(): JsonField<Filter> = body._upsertCondition()

    /**
     * Returns the raw JSON value of [upsertRows].
     *
     * Unlike [upsertRows], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _upsertRows(): JsonField<List<Row>> = body._upsertRows()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): NamespaceWriteParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [NamespaceWriteParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [NamespaceWriteParams]. */
    class Builder internal constructor() {

        private var namespace: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(namespaceWriteParams: NamespaceWriteParams) = apply {
            namespace = namespaceWriteParams.namespace
            body = namespaceWriteParams.body.toBuilder()
            additionalHeaders = namespaceWriteParams.additionalHeaders.toBuilder()
            additionalQueryParams = namespaceWriteParams.additionalQueryParams.toBuilder()
        }

        fun namespace(namespace: String?) = apply { this.namespace = namespace }

        /** Alias for calling [Builder.namespace] with `namespace.orElse(null)`. */
        fun namespace(namespace: Optional<String>) = namespace(namespace.getOrNull())

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [branchFromNamespace]
         * - [copyFromNamespace]
         * - [createNamespace]
         * - [deleteByFilter]
         * - [deleteByFilterAllowPartial]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /**
         * Creates an instant, copy-on-write clone of another namespace. The destination namespace
         * must be empty. After branching, writes to either namespace don't affect the other.
         */
        fun branchFromNamespace(branchFromNamespace: BranchFromNamespaceParams) = apply {
            body.branchFromNamespace(branchFromNamespace)
        }

        /**
         * Sets [Builder.branchFromNamespace] to an arbitrary JSON value.
         *
         * You should usually call [Builder.branchFromNamespace] with a well-typed
         * [BranchFromNamespaceParams] value instead. This method is primarily for setting the field
         * to an undocumented or not yet supported value.
         */
        fun branchFromNamespace(branchFromNamespace: JsonField<BranchFromNamespaceParams>) = apply {
            body.branchFromNamespace(branchFromNamespace)
        }

        /**
         * Alias for calling [branchFromNamespace] with
         * `BranchFromNamespaceParams.ofString(string)`.
         */
        fun branchFromNamespace(string: String) = apply { body.branchFromNamespace(string) }

        /**
         * Alias for calling [branchFromNamespace] with
         * `BranchFromNamespaceParams.ofConfig(config)`.
         */
        fun branchFromNamespace(config: BranchFromNamespaceParams.BranchFromNamespaceConfig) =
            apply {
                body.branchFromNamespace(config)
            }

        /**
         * Copies all documents from another namespace into this one. The destination namespace must
         * be empty. Either the name of a namespace in the same organization and region, or a
         * configuration object to copy from another organization or region.
         */
        fun copyFromNamespace(copyFromNamespace: CopyFromNamespaceParams) = apply {
            body.copyFromNamespace(copyFromNamespace)
        }

        /**
         * Sets [Builder.copyFromNamespace] to an arbitrary JSON value.
         *
         * You should usually call [Builder.copyFromNamespace] with a well-typed
         * [CopyFromNamespaceParams] value instead. This method is primarily for setting the field
         * to an undocumented or not yet supported value.
         */
        fun copyFromNamespace(copyFromNamespace: JsonField<CopyFromNamespaceParams>) = apply {
            body.copyFromNamespace(copyFromNamespace)
        }

        /**
         * Alias for calling [copyFromNamespace] with `CopyFromNamespaceParams.ofString(string)`.
         */
        fun copyFromNamespace(string: String) = apply { body.copyFromNamespace(string) }

        /**
         * Alias for calling [copyFromNamespace] with `CopyFromNamespaceParams.ofConfig(config)`.
         */
        fun copyFromNamespace(config: CopyFromNamespaceParams.CopyFromNamespaceConfig) = apply {
            body.copyFromNamespace(config)
        }

        /**
         * If `true`, ensures the namespace is created, even if the request writes no documents.
         * Creating an empty namespace requires the `id` type to be declared in `schema`. If
         * `false`, a namespace is never created, and a 404 is returned if it does not exist. If
         * omitted, a namespace is created by the first request that writes documents.
         */
        fun createNamespace(createNamespace: Boolean) = apply {
            body.createNamespace(createNamespace)
        }

        /**
         * Sets [Builder.createNamespace] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createNamespace] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createNamespace(createNamespace: JsonField<Boolean>) = apply {
            body.createNamespace(createNamespace)
        }

        /**
         * Deletes every document that matches this filter. Uses the same syntax as `filters` in a
         * query. Applied before any other write operations in the same request. `delete_condition`
         * doesn't apply to it.
         */
        fun deleteByFilter(deleteByFilter: Filter) = apply { body.deleteByFilter(deleteByFilter) }

        /**
         * If `true`, a `delete_by_filter` that matches more than the maximum number of documents
         * (see https://turbopuffer.com/docs/limits) deletes up to that maximum, and sets
         * `rows_remaining` in the response if more documents may match. Repeat the request to
         * delete the rest. If `false`, such a request fails and deletes nothing.
         */
        fun deleteByFilterAllowPartial(deleteByFilterAllowPartial: Boolean) = apply {
            body.deleteByFilterAllowPartial(deleteByFilterAllowPartial)
        }

        /**
         * Sets [Builder.deleteByFilterAllowPartial] to an arbitrary JSON value.
         *
         * You should usually call [Builder.deleteByFilterAllowPartial] with a well-typed [Boolean]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun deleteByFilterAllowPartial(deleteByFilterAllowPartial: JsonField<Boolean>) = apply {
            body.deleteByFilterAllowPartial(deleteByFilterAllowPartial)
        }

        /**
         * A condition evaluated against the current value of each document targeted by a delete
         * write. Only documents that pass the condition are deleted.
         */
        fun deleteCondition(deleteCondition: Filter) = apply {
            body.deleteCondition(deleteCondition)
        }

        /**
         * Sets [Builder.deleteCondition] to an arbitrary JSON value.
         *
         * You should usually call [Builder.deleteCondition] with a well-typed [Filter] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun deleteCondition(deleteCondition: JsonField<Filter>) = apply {
            body.deleteCondition(deleteCondition)
        }

        /** The IDs of documents to delete. */
        fun deletes(deletes: List<Any>) = apply {
            deletes.forEach { body.addDelete(JsonValue.from(it)) }
        }

        /**
         * Sets [Builder.deletes] to an arbitrary JSON value.
         *
         * You should usually call [Builder.deletes] with a well-typed `List<Id>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun deletes(deletes: JsonField<List<Id>>) = apply { body.deletes(deletes) }

        /**
         * Adds a single [Id] to [deletes].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addDelete(delete: Id) = apply { body.addDelete(delete) }

        /** Alias for calling [addDelete] with `JsonValue.from(string)`. */
        fun addDelete(string: String) = apply { body.addDelete(string) }

        /** Alias for calling [addDelete] with `JsonValue.from(integer)`. */
        fun addDelete(integer: Long) = apply { body.addDelete(integer) }

        /**
         * Disables write throttling (HTTP 429 responses) when a namespace's unindexed data exceeds
         * its limit, such as during initial data loading or bulk updates. While over the limit,
         * strongly consistent queries fail, so use eventual consistency instead, which searches
         * only part of the unindexed data.
         */
        fun disableBackpressure(disableBackpressure: Boolean) = apply {
            body.disableBackpressure(disableBackpressure)
        }

        /**
         * Sets [Builder.disableBackpressure] to an arbitrary JSON value.
         *
         * You should usually call [Builder.disableBackpressure] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun disableBackpressure(disableBackpressure: JsonField<Boolean>) = apply {
            body.disableBackpressure(disableBackpressure)
        }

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

        /** The encryption configuration for a namespace. */
        fun encryption(encryption: Encryption) = apply { body.encryption(encryption) }

        /**
         * Sets [Builder.encryption] to an arbitrary JSON value.
         *
         * You should usually call [Builder.encryption] with a well-typed [Encryption] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun encryption(encryption: JsonField<Encryption>) = apply { body.encryption(encryption) }

        /** Alias for calling [encryption] with `Encryption.ofCustomerManaged(customerManaged)`. */
        fun encryption(customerManaged: Encryption.CustomerManaged) = apply {
            body.encryption(customerManaged)
        }

        /** Alias for calling [encryption] with `Encryption.ofDefault()`. */
        fun encryptionDefault() = apply { body.encryptionDefault() }

        /**
         * Sets the attributes in `patch` on every document that matches `filters`. Applied after
         * `delete_by_filter` but before any other write operations in the same request.
         */
        fun patchByFilter(patchByFilter: PatchByFilter) = apply {
            body.patchByFilter(patchByFilter)
        }

        /**
         * Sets [Builder.patchByFilter] to an arbitrary JSON value.
         *
         * You should usually call [Builder.patchByFilter] with a well-typed [PatchByFilter] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun patchByFilter(patchByFilter: JsonField<PatchByFilter>) = apply {
            body.patchByFilter(patchByFilter)
        }

        /**
         * If `true`, a `patch_by_filter` that matches more than the maximum number of documents
         * (see https://turbopuffer.com/docs/limits) patches up to that maximum, and sets
         * `rows_remaining` in the response if more documents may match. Repeat the request to patch
         * the rest. If `false`, such a request fails and patches nothing.
         */
        fun patchByFilterAllowPartial(patchByFilterAllowPartial: Boolean) = apply {
            body.patchByFilterAllowPartial(patchByFilterAllowPartial)
        }

        /**
         * Sets [Builder.patchByFilterAllowPartial] to an arbitrary JSON value.
         *
         * You should usually call [Builder.patchByFilterAllowPartial] with a well-typed [Boolean]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun patchByFilterAllowPartial(patchByFilterAllowPartial: JsonField<Boolean>) = apply {
            body.patchByFilterAllowPartial(patchByFilterAllowPartial)
        }

        /**
         * Documents to patch, in a columnar format. Like `upsert_columns`, but only the specified
         * attributes are written. Patches to IDs that don't exist are ignored. Vector attributes
         * and embedding sources can't be patched.
         */
        fun patchColumns(patchColumns: Columns) = apply { body.patchColumns(patchColumns) }

        /**
         * Sets [Builder.patchColumns] to an arbitrary JSON value.
         *
         * You should usually call [Builder.patchColumns] with a well-typed [Columns] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun patchColumns(patchColumns: JsonField<Columns>) = apply {
            body.patchColumns(patchColumns)
        }

        /**
         * A condition evaluated against the current value of each document targeted by a patch
         * write. Only documents that pass the condition are patched.
         */
        fun patchCondition(patchCondition: Filter) = apply { body.patchCondition(patchCondition) }

        /**
         * Sets [Builder.patchCondition] to an arbitrary JSON value.
         *
         * You should usually call [Builder.patchCondition] with a well-typed [Filter] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun patchCondition(patchCondition: JsonField<Filter>) = apply {
            body.patchCondition(patchCondition)
        }

        /**
         * Documents to patch, in a row-based format. Like `upsert_rows`, but only the specified
         * attributes are written. Patches to IDs that don't exist are ignored. Vector attributes
         * and embedding sources can't be patched.
         */
        fun patchRows(patchRows: List<Row>) = apply { body.patchRows(patchRows) }

        /**
         * Sets [Builder.patchRows] to an arbitrary JSON value.
         *
         * You should usually call [Builder.patchRows] with a well-typed `List<Row>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun patchRows(patchRows: JsonField<List<Row>>) = apply { body.patchRows(patchRows) }

        /**
         * Adds a single [Row] to [patchRows].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addPatchRow(patchRow: Row) = apply { body.addPatchRow(patchRow) }

        /**
         * If true, return the IDs of affected rows (deleted, patched, upserted) in the response.
         * For filtered and conditional writes, only IDs for writes that succeeded will be included.
         */
        fun returnAffectedIds(returnAffectedIds: Boolean) = apply {
            body.returnAffectedIds(returnAffectedIds)
        }

        /**
         * Sets [Builder.returnAffectedIds] to an arbitrary JSON value.
         *
         * You should usually call [Builder.returnAffectedIds] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun returnAffectedIds(returnAffectedIds: JsonField<Boolean>) = apply {
            body.returnAffectedIds(returnAffectedIds)
        }

        /** The schema of the attributes attached to the documents. */
        fun schema(schema: TopLevelSchema) = apply { body.schema(schema) }

        /**
         * Sets [Builder.schema] to an arbitrary JSON value.
         *
         * You should usually call [Builder.schema] with a well-typed [Schema] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun schema(schema: JsonField<TopLevelSchema>) = apply { body.schema(schema) }

        /**
         * Configuration for namespace sharding, which partitions a namespace's documents across
         * multiple internal shards to scale indexing and query throughput beyond a single machine.
         * Sharding can only be configured on a namespace's inaugural write, and cannot be added to
         * or changed on an existing namespace.
         */
        fun sharding(sharding: ShardingConfig) = apply { body.sharding(sharding) }

        /**
         * Sets [Builder.sharding] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sharding] with a well-typed [ShardingConfig] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun sharding(sharding: JsonField<ShardingConfig>) = apply { body.sharding(sharding) }

        /**
         * Documents to upsert, in a columnar format. Existing documents with matching IDs are
         * overwritten entirely. Use `patch_columns` to update only specific attributes.
         */
        fun upsertColumns(upsertColumns: Columns) = apply { body.upsertColumns(upsertColumns) }

        /**
         * Sets [Builder.upsertColumns] to an arbitrary JSON value.
         *
         * You should usually call [Builder.upsertColumns] with a well-typed [Columns] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun upsertColumns(upsertColumns: JsonField<Columns>) = apply {
            body.upsertColumns(upsertColumns)
        }

        /**
         * A condition evaluated against the current value of each document targeted by an upsert
         * write. Only documents that pass the condition are upserted.
         */
        fun upsertCondition(upsertCondition: Filter) = apply {
            body.upsertCondition(upsertCondition)
        }

        /**
         * Sets [Builder.upsertCondition] to an arbitrary JSON value.
         *
         * You should usually call [Builder.upsertCondition] with a well-typed [Filter] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun upsertCondition(upsertCondition: JsonField<Filter>) = apply {
            body.upsertCondition(upsertCondition)
        }

        /**
         * Documents to upsert, in a row-based format. Each row has an `id` and any number of other
         * attributes. Existing documents with matching IDs are overwritten entirely. Use
         * `patch_rows` to update only specific attributes. If the namespace has vector attributes,
         * every document must include all of them.
         */
        fun upsertRows(upsertRows: List<Row>) = apply { body.upsertRows(upsertRows) }

        /**
         * Sets [Builder.upsertRows] to an arbitrary JSON value.
         *
         * You should usually call [Builder.upsertRows] with a well-typed `List<Row>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun upsertRows(upsertRows: JsonField<List<Row>>) = apply { body.upsertRows(upsertRows) }

        /**
         * Adds a single [Row] to [upsertRows].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addUpsertRow(upsertRow: Row) = apply { body.addUpsertRow(upsertRow) }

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
         * Returns an immutable instance of [NamespaceWriteParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): NamespaceWriteParams =
            NamespaceWriteParams(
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

    /** Create, update, or delete documents. */
    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val branchFromNamespace: JsonField<BranchFromNamespaceParams>,
        private val copyFromNamespace: JsonField<CopyFromNamespaceParams>,
        private val createNamespace: JsonField<Boolean>,
        private val deleteByFilter: JsonField<Filter>,
        private val deleteByFilterAllowPartial: JsonField<Boolean>,
        private val deleteCondition: JsonField<Filter>,
        private val deletes: JsonField<List<Id>>,
        private val disableBackpressure: JsonField<Boolean>,
        private val distanceMetric: JsonField<DistanceMetric>,
        private val encryption: JsonField<Encryption>,
        private val patchByFilter: JsonField<PatchByFilter>,
        private val patchByFilterAllowPartial: JsonField<Boolean>,
        private val patchColumns: JsonField<Columns>,
        private val patchCondition: JsonField<Filter>,
        private val patchRows: JsonField<List<Row>>,
        private val returnAffectedIds: JsonField<Boolean>,
        private val schema: JsonField<TopLevelSchema>,
        private val sharding: JsonField<ShardingConfig>,
        private val upsertColumns: JsonField<Columns>,
        private val upsertCondition: JsonField<Filter>,
        private val upsertRows: JsonField<List<Row>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("branch_from_namespace")
            @ExcludeMissing
            branchFromNamespace: JsonField<BranchFromNamespaceParams> = JsonMissing.of(),
            @JsonProperty("copy_from_namespace")
            @ExcludeMissing
            copyFromNamespace: JsonField<CopyFromNamespaceParams> = JsonMissing.of(),
            @JsonProperty("create_namespace")
            @ExcludeMissing
            createNamespace: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("delete_by_filter")
            @ExcludeMissing
            deleteByFilter: JsonField<Filter> = JsonMissing.of(),
            @JsonProperty("delete_by_filter_allow_partial")
            @ExcludeMissing
            deleteByFilterAllowPartial: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("delete_condition")
            @ExcludeMissing
            deleteCondition: JsonField<Filter> = JsonMissing.of(),
            @JsonProperty("deletes")
            @ExcludeMissing
            deletes: JsonField<List<Id>> = JsonMissing.of(),
            @JsonProperty("disable_backpressure")
            @ExcludeMissing
            disableBackpressure: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("distance_metric")
            @ExcludeMissing
            distanceMetric: JsonField<DistanceMetric> = JsonMissing.of(),
            @JsonProperty("encryption")
            @ExcludeMissing
            encryption: JsonField<Encryption> = JsonMissing.of(),
            @JsonProperty("patch_by_filter")
            @ExcludeMissing
            patchByFilter: JsonField<PatchByFilter> = JsonMissing.of(),
            @JsonProperty("patch_by_filter_allow_partial")
            @ExcludeMissing
            patchByFilterAllowPartial: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("patch_columns")
            @ExcludeMissing
            patchColumns: JsonField<Columns> = JsonMissing.of(),
            @JsonProperty("patch_condition")
            @ExcludeMissing
            patchCondition: JsonField<Filter> = JsonMissing.of(),
            @JsonProperty("patch_rows")
            @ExcludeMissing
            patchRows: JsonField<List<Row>> = JsonMissing.of(),
            @JsonProperty("return_affected_ids")
            @ExcludeMissing
            returnAffectedIds: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("schema")
            @ExcludeMissing
            schema: JsonField<TopLevelSchema> = JsonMissing.of(),
            @JsonProperty("sharding")
            @ExcludeMissing
            sharding: JsonField<ShardingConfig> = JsonMissing.of(),
            @JsonProperty("upsert_columns")
            @ExcludeMissing
            upsertColumns: JsonField<Columns> = JsonMissing.of(),
            @JsonProperty("upsert_condition")
            @ExcludeMissing
            upsertCondition: JsonField<Filter> = JsonMissing.of(),
            @JsonProperty("upsert_rows")
            @ExcludeMissing
            upsertRows: JsonField<List<Row>> = JsonMissing.of(),
        ) : this(
            branchFromNamespace,
            copyFromNamespace,
            createNamespace,
            deleteByFilter,
            deleteByFilterAllowPartial,
            deleteCondition,
            deletes,
            disableBackpressure,
            distanceMetric,
            encryption,
            patchByFilter,
            patchByFilterAllowPartial,
            patchColumns,
            patchCondition,
            patchRows,
            returnAffectedIds,
            schema,
            sharding,
            upsertColumns,
            upsertCondition,
            upsertRows,
            mutableMapOf(),
        )

        /**
         * Creates an instant, copy-on-write clone of another namespace. The destination namespace
         * must be empty. After branching, writes to either namespace don't affect the other.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun branchFromNamespace(): Optional<BranchFromNamespaceParams> =
            branchFromNamespace.getOptional("branch_from_namespace")

        /**
         * Copies all documents from another namespace into this one. The destination namespace must
         * be empty. Either the name of a namespace in the same organization and region, or a
         * configuration object to copy from another organization or region.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun copyFromNamespace(): Optional<CopyFromNamespaceParams> =
            copyFromNamespace.getOptional("copy_from_namespace")

        /**
         * If `true`, ensures the namespace is created, even if the request writes no documents.
         * Creating an empty namespace requires the `id` type to be declared in `schema`. If
         * `false`, a namespace is never created, and a 404 is returned if it does not exist. If
         * omitted, a namespace is created by the first request that writes documents.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun createNamespace(): Optional<Boolean> = createNamespace.getOptional("create_namespace")

        /**
         * Deletes every document that matches this filter. Uses the same syntax as `filters` in a
         * query. Applied before any other write operations in the same request. `delete_condition`
         * doesn't apply to it.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun deleteByFilter(): Optional<Filter> = deleteByFilter.getOptional("delete_by_filter")

        /**
         * If `true`, a `delete_by_filter` that matches more than the maximum number of documents
         * (see https://turbopuffer.com/docs/limits) deletes up to that maximum, and sets
         * `rows_remaining` in the response if more documents may match. Repeat the request to
         * delete the rest. If `false`, such a request fails and deletes nothing.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun deleteByFilterAllowPartial(): Optional<Boolean> =
            deleteByFilterAllowPartial.getOptional("delete_by_filter_allow_partial")

        /**
         * A condition evaluated against the current value of each document targeted by a delete
         * write. Only documents that pass the condition are deleted.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun deleteCondition(): Optional<Filter> = deleteCondition.getOptional("delete_condition")

        /**
         * The IDs of documents to delete.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun deletes(): Optional<List<Id>> = deletes.getOptional("deletes")

        /**
         * Disables write throttling (HTTP 429 responses) when a namespace's unindexed data exceeds
         * its limit, such as during initial data loading or bulk updates. While over the limit,
         * strongly consistent queries fail, so use eventual consistency instead, which searches
         * only part of the unindexed data.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun disableBackpressure(): Optional<Boolean> =
            disableBackpressure.getOptional("disable_backpressure")

        /**
         * A function used to calculate vector similarity.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun distanceMetric(): Optional<DistanceMetric> =
            distanceMetric.getOptional("distance_metric")

        /**
         * The encryption configuration for a namespace.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun encryption(): Optional<Encryption> = encryption.getOptional("encryption")

        /**
         * Sets the attributes in `patch` on every document that matches `filters`. Applied after
         * `delete_by_filter` but before any other write operations in the same request.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun patchByFilter(): Optional<PatchByFilter> = patchByFilter.getOptional("patch_by_filter")

        /**
         * If `true`, a `patch_by_filter` that matches more than the maximum number of documents
         * (see https://turbopuffer.com/docs/limits) patches up to that maximum, and sets
         * `rows_remaining` in the response if more documents may match. Repeat the request to patch
         * the rest. If `false`, such a request fails and patches nothing.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun patchByFilterAllowPartial(): Optional<Boolean> =
            patchByFilterAllowPartial.getOptional("patch_by_filter_allow_partial")

        /**
         * Documents to patch, in a columnar format. Like `upsert_columns`, but only the specified
         * attributes are written. Patches to IDs that don't exist are ignored. Vector attributes
         * and embedding sources can't be patched.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun patchColumns(): Optional<Columns> = patchColumns.getOptional("patch_columns")

        /**
         * A condition evaluated against the current value of each document targeted by a patch
         * write. Only documents that pass the condition are patched.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun patchCondition(): Optional<Filter> = patchCondition.getOptional("patch_condition")

        /**
         * Documents to patch, in a row-based format. Like `upsert_rows`, but only the specified
         * attributes are written. Patches to IDs that don't exist are ignored. Vector attributes
         * and embedding sources can't be patched.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun patchRows(): Optional<List<Row>> = patchRows.getOptional("patch_rows")

        /**
         * If true, return the IDs of affected rows (deleted, patched, upserted) in the response.
         * For filtered and conditional writes, only IDs for writes that succeeded will be included.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun returnAffectedIds(): Optional<Boolean> =
            returnAffectedIds.getOptional("return_affected_ids")

        /**
         * The schema of the attributes attached to the documents.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun schema(): Optional<TopLevelSchema> = schema.getOptional("schema")

        /**
         * Configuration for namespace sharding, which partitions a namespace's documents across
         * multiple internal shards to scale indexing and query throughput beyond a single machine.
         * Sharding can only be configured on a namespace's inaugural write, and cannot be added to
         * or changed on an existing namespace.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun sharding(): Optional<ShardingConfig> = sharding.getOptional("sharding")

        /**
         * Documents to upsert, in a columnar format. Existing documents with matching IDs are
         * overwritten entirely. Use `patch_columns` to update only specific attributes.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun upsertColumns(): Optional<Columns> = upsertColumns.getOptional("upsert_columns")

        /**
         * A condition evaluated against the current value of each document targeted by an upsert
         * write. Only documents that pass the condition are upserted.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun upsertCondition(): Optional<Filter> = upsertCondition.getOptional("upsert_condition")

        /**
         * Documents to upsert, in a row-based format. Each row has an `id` and any number of other
         * attributes. Existing documents with matching IDs are overwritten entirely. Use
         * `patch_rows` to update only specific attributes. If the namespace has vector attributes,
         * every document must include all of them.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun upsertRows(): Optional<List<Row>> = upsertRows.getOptional("upsert_rows")

        /**
         * Returns the raw JSON value of [branchFromNamespace].
         *
         * Unlike [branchFromNamespace], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("branch_from_namespace")
        @ExcludeMissing
        fun _branchFromNamespace(): JsonField<BranchFromNamespaceParams> = branchFromNamespace

        /**
         * Returns the raw JSON value of [copyFromNamespace].
         *
         * Unlike [copyFromNamespace], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("copy_from_namespace")
        @ExcludeMissing
        fun _copyFromNamespace(): JsonField<CopyFromNamespaceParams> = copyFromNamespace

        /**
         * Returns the raw JSON value of [createNamespace].
         *
         * Unlike [createNamespace], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("create_namespace")
        @ExcludeMissing
        fun _createNamespace(): JsonField<Boolean> = createNamespace

        /**
         * Returns the raw JSON value of [deleteByFilterAllowPartial].
         *
         * Unlike [deleteByFilterAllowPartial], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("delete_by_filter_allow_partial")
        @ExcludeMissing
        fun _deleteByFilterAllowPartial(): JsonField<Boolean> = deleteByFilterAllowPartial

        /**
         * Returns the raw JSON value of [deletes].
         *
         * Unlike [deletes], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("deletes") @ExcludeMissing fun _deletes(): JsonField<List<Id>> = deletes

        /**
         * Returns the raw JSON value of [deleteByFilter].
         *
         * Unlike [deleteByFilter], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("delete_by_filter")
        @ExcludeMissing
        fun _deleteByFilter(): JsonField<Filter> = deleteByFilter

        @JsonProperty("delete_condition")
        @ExcludeMissing
        fun _deleteCondition(): JsonField<Filter> = deleteCondition

        /**
         * Returns the raw JSON value of [disableBackpressure].
         *
         * Unlike [disableBackpressure], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("disable_backpressure")
        @ExcludeMissing
        fun _disableBackpressure(): JsonField<Boolean> = disableBackpressure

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
         * Returns the raw JSON value of [encryption].
         *
         * Unlike [encryption], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("encryption")
        @ExcludeMissing
        fun _encryption(): JsonField<Encryption> = encryption

        /**
         * Returns the raw JSON value of [patchByFilter].
         *
         * Unlike [patchByFilter], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("patch_by_filter")
        @ExcludeMissing
        fun _patchByFilter(): JsonField<PatchByFilter> = patchByFilter

        /**
         * Returns the raw JSON value of [patchByFilterAllowPartial].
         *
         * Unlike [patchByFilterAllowPartial], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("patch_by_filter_allow_partial")
        @ExcludeMissing
        fun _patchByFilterAllowPartial(): JsonField<Boolean> = patchByFilterAllowPartial

        /**
         * Returns the raw JSON value of [patchColumns].
         *
         * Unlike [patchColumns], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("patch_columns")
        @ExcludeMissing
        fun _patchColumns(): JsonField<Columns> = patchColumns

        /**
         * Returns the raw JSON value of [patchCondition].
         *
         * Unlike [patchCondition], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("patch_condition")
        @ExcludeMissing
        fun _patchCondition(): JsonField<Filter> = patchCondition

        /**
         * Returns the raw JSON value of [patchRows].
         *
         * Unlike [patchRows], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("patch_rows")
        @ExcludeMissing
        fun _patchRows(): JsonField<List<Row>> = patchRows

        /**
         * Returns the raw JSON value of [returnAffectedIds].
         *
         * Unlike [returnAffectedIds], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("return_affected_ids")
        @ExcludeMissing
        fun _returnAffectedIds(): JsonField<Boolean> = returnAffectedIds

        /**
         * Returns the raw JSON value of [schema].
         *
         * Unlike [schema], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("schema") @ExcludeMissing fun _schema(): JsonField<TopLevelSchema> = schema

        /**
         * Returns the raw JSON value of [sharding].
         *
         * Unlike [sharding], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("sharding")
        @ExcludeMissing
        fun _sharding(): JsonField<ShardingConfig> = sharding

        /**
         * Returns the raw JSON value of [upsertColumns].
         *
         * Unlike [upsertColumns], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("upsert_columns")
        @ExcludeMissing
        fun _upsertColumns(): JsonField<Columns> = upsertColumns

        /**
         * Returns the raw JSON value of [upsertCondition].
         *
         * Unlike [upsertCondition], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("upsert_condition")
        @ExcludeMissing
        fun _upsertCondition(): JsonField<Filter> = upsertCondition

        /**
         * Returns the raw JSON value of [upsertRows].
         *
         * Unlike [upsertRows], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("upsert_rows")
        @ExcludeMissing
        fun _upsertRows(): JsonField<List<Row>> = upsertRows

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

            private var branchFromNamespace: JsonField<BranchFromNamespaceParams> = JsonMissing.of()
            private var copyFromNamespace: JsonField<CopyFromNamespaceParams> = JsonMissing.of()
            private var createNamespace: JsonField<Boolean> = JsonMissing.of()
            private var deleteByFilter: JsonField<Filter> = JsonMissing.of()
            private var deleteByFilterAllowPartial: JsonField<Boolean> = JsonMissing.of()
            private var deleteCondition: JsonField<Filter> = JsonMissing.of()
            private var deletes: JsonField<MutableList<Id>>? = null
            private var disableBackpressure: JsonField<Boolean> = JsonMissing.of()
            private var distanceMetric: JsonField<DistanceMetric> = JsonMissing.of()
            private var encryption: JsonField<Encryption> = JsonMissing.of()
            private var patchByFilter: JsonField<PatchByFilter> = JsonMissing.of()
            private var patchByFilterAllowPartial: JsonField<Boolean> = JsonMissing.of()
            private var patchColumns: JsonField<Columns> = JsonMissing.of()
            private var patchCondition: JsonField<Filter> = JsonMissing.of()
            private var patchRows: JsonField<MutableList<Row>>? = null
            private var returnAffectedIds: JsonField<Boolean> = JsonMissing.of()
            private var schema: JsonField<TopLevelSchema> = JsonMissing.of()
            private var sharding: JsonField<ShardingConfig> = JsonMissing.of()
            private var upsertColumns: JsonField<Columns> = JsonMissing.of()
            private var upsertCondition: JsonField<Filter> = JsonMissing.of()
            private var upsertRows: JsonField<MutableList<Row>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                branchFromNamespace = body.branchFromNamespace
                copyFromNamespace = body.copyFromNamespace
                createNamespace = body.createNamespace
                deleteByFilter = body.deleteByFilter
                deleteByFilterAllowPartial = body.deleteByFilterAllowPartial
                deleteCondition = body.deleteCondition
                deletes = body.deletes.map { it.toMutableList() }
                disableBackpressure = body.disableBackpressure
                distanceMetric = body.distanceMetric
                encryption = body.encryption
                patchByFilter = body.patchByFilter
                patchByFilterAllowPartial = body.patchByFilterAllowPartial
                patchColumns = body.patchColumns
                patchCondition = body.patchCondition
                patchRows = body.patchRows.map { it.toMutableList() }
                returnAffectedIds = body.returnAffectedIds
                schema = body.schema
                sharding = body.sharding
                upsertColumns = body.upsertColumns
                upsertCondition = body.upsertCondition
                upsertRows = body.upsertRows.map { it.toMutableList() }
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /**
             * Creates an instant, copy-on-write clone of another namespace. The destination
             * namespace must be empty. After branching, writes to either namespace don't affect the
             * other.
             */
            fun branchFromNamespace(branchFromNamespace: BranchFromNamespaceParams) =
                branchFromNamespace(JsonField.of(branchFromNamespace))

            /**
             * Sets [Builder.branchFromNamespace] to an arbitrary JSON value.
             *
             * You should usually call [Builder.branchFromNamespace] with a well-typed
             * [BranchFromNamespaceParams] value instead. This method is primarily for setting the
             * field to an undocumented or not yet supported value.
             */
            fun branchFromNamespace(branchFromNamespace: JsonField<BranchFromNamespaceParams>) =
                apply {
                    this.branchFromNamespace = branchFromNamespace
                }

            /**
             * Alias for calling [branchFromNamespace] with
             * `BranchFromNamespaceParams.ofString(string)`.
             */
            fun branchFromNamespace(string: String) =
                branchFromNamespace(BranchFromNamespaceParams.ofString(string))

            /**
             * Alias for calling [branchFromNamespace] with
             * `BranchFromNamespaceParams.ofConfig(config)`.
             */
            fun branchFromNamespace(config: BranchFromNamespaceParams.BranchFromNamespaceConfig) =
                branchFromNamespace(BranchFromNamespaceParams.ofConfig(config))

            /**
             * Copies all documents from another namespace into this one. The destination namespace
             * must be empty. Either the name of a namespace in the same organization and region, or
             * a configuration object to copy from another organization or region.
             */
            fun copyFromNamespace(copyFromNamespace: CopyFromNamespaceParams) =
                copyFromNamespace(JsonField.of(copyFromNamespace))

            /**
             * Sets [Builder.copyFromNamespace] to an arbitrary JSON value.
             *
             * You should usually call [Builder.copyFromNamespace] with a well-typed
             * [CopyFromNamespaceParams] value instead. This method is primarily for setting the
             * field to an undocumented or not yet supported value.
             */
            fun copyFromNamespace(copyFromNamespace: JsonField<CopyFromNamespaceParams>) = apply {
                this.copyFromNamespace = copyFromNamespace
            }

            /**
             * Alias for calling [copyFromNamespace] with
             * `CopyFromNamespaceParams.ofString(string)`.
             */
            fun copyFromNamespace(string: String) =
                copyFromNamespace(CopyFromNamespaceParams.ofString(string))

            /**
             * Alias for calling [copyFromNamespace] with
             * `CopyFromNamespaceParams.ofConfig(config)`.
             */
            fun copyFromNamespace(config: CopyFromNamespaceParams.CopyFromNamespaceConfig) =
                copyFromNamespace(CopyFromNamespaceParams.ofConfig(config))

            /**
             * If `true`, ensures the namespace is created, even if the request writes no documents.
             * Creating an empty namespace requires the `id` type to be declared in `schema`. If
             * `false`, a namespace is never created, and a 404 is returned if it does not exist. If
             * omitted, a namespace is created by the first request that writes documents.
             */
            fun createNamespace(createNamespace: Boolean) =
                createNamespace(JsonField.of(createNamespace))

            /**
             * Sets [Builder.createNamespace] to an arbitrary JSON value.
             *
             * You should usually call [Builder.createNamespace] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun createNamespace(createNamespace: JsonField<Boolean>) = apply {
                this.createNamespace = createNamespace
            }

            /**
             * Deletes every document that matches this filter. Uses the same syntax as `filters` in
             * a query. Applied before any other write operations in the same request.
             * `delete_condition` doesn't apply to it.
             */
            fun deleteByFilter(deleteByFilter: Filter) = apply {
                deleteByFilter(JsonField.of(deleteByFilter))
            }

            /**
             * Sets [Builder.deleteByFilter] to an arbitrary JSON value.
             *
             * You should usually call [Builder.deleteByFilter] with a well-typed [Filter] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun deleteByFilter(deleteByFilter: JsonField<Filter>) = apply {
                this.deleteByFilter = deleteByFilter
            }

            /**
             * If `true`, a `delete_by_filter` that matches more than the maximum number of
             * documents (see https://turbopuffer.com/docs/limits) deletes up to that maximum, and
             * sets `rows_remaining` in the response if more documents may match. Repeat the request
             * to delete the rest. If `false`, such a request fails and deletes nothing.
             */
            fun deleteByFilterAllowPartial(deleteByFilterAllowPartial: Boolean) =
                deleteByFilterAllowPartial(JsonField.of(deleteByFilterAllowPartial))

            /**
             * Sets [Builder.deleteByFilterAllowPartial] to an arbitrary JSON value.
             *
             * You should usually call [Builder.deleteByFilterAllowPartial] with a well-typed
             * [Boolean] value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun deleteByFilterAllowPartial(deleteByFilterAllowPartial: JsonField<Boolean>) = apply {
                this.deleteByFilterAllowPartial = deleteByFilterAllowPartial
            }

            /**
             * A condition evaluated against the current value of each document targeted by a delete
             * write. Only documents that pass the condition are deleted.
             */
            fun deleteCondition(deleteCondition: Filter) =
                deleteCondition(JsonField.of(deleteCondition))

            /**
             * Sets [Builder.deleteCondition] to an arbitrary JSON value.
             *
             * You should usually call [Builder.deleteCondition] with a well-typed [Filter] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun deleteCondition(deleteCondition: JsonField<Filter>) = apply {
                this.deleteCondition = deleteCondition
            }

            /** The IDs of documents to delete. */
            fun deletes(deletes: List<Id>) = deletes(JsonField.of(deletes))

            /**
             * Sets [Builder.deletes] to an arbitrary JSON value.
             *
             * You should usually call [Builder.deletes] with a well-typed `List<Id>` value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun deletes(deletes: JsonField<List<Id>>) = apply {
                this.deletes = deletes.map { it.toMutableList() }
            }

            /**
             * Adds a single [Id] to [deletes].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addDelete(delete: Id) = apply {
                deletes =
                    (deletes ?: JsonField.of(mutableListOf())).also {
                        checkKnown("deletes", it).add(delete)
                    }
            }

            /** Alias for calling [addDelete] with `JsonValue.from(string)`. */
            fun addDelete(string: String) = addDelete(JsonValue.from(string))

            /** Alias for calling [addDelete] with `JsonValue.from(integer)`. */
            fun addDelete(integer: Long) = addDelete(JsonValue.from(integer))

            /**
             * Disables write throttling (HTTP 429 responses) when a namespace's unindexed data
             * exceeds its limit, such as during initial data loading or bulk updates. While over
             * the limit, strongly consistent queries fail, so use eventual consistency instead,
             * which searches only part of the unindexed data.
             */
            fun disableBackpressure(disableBackpressure: Boolean) =
                disableBackpressure(JsonField.of(disableBackpressure))

            /**
             * Sets [Builder.disableBackpressure] to an arbitrary JSON value.
             *
             * You should usually call [Builder.disableBackpressure] with a well-typed [Boolean]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun disableBackpressure(disableBackpressure: JsonField<Boolean>) = apply {
                this.disableBackpressure = disableBackpressure
            }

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

            /** The encryption configuration for a namespace. */
            fun encryption(encryption: Encryption) = encryption(JsonField.of(encryption))

            /**
             * Sets [Builder.encryption] to an arbitrary JSON value.
             *
             * You should usually call [Builder.encryption] with a well-typed [Encryption] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun encryption(encryption: JsonField<Encryption>) = apply {
                this.encryption = encryption
            }

            /**
             * Alias for calling [encryption] with `Encryption.ofCustomerManaged(customerManaged)`.
             */
            fun encryption(customerManaged: Encryption.CustomerManaged) =
                encryption(Encryption.ofCustomerManaged(customerManaged))

            /** Alias for calling [encryption] with `Encryption.ofDefault()`. */
            fun encryptionDefault() = encryption(Encryption.ofDefault())

            /**
             * Sets the attributes in `patch` on every document that matches `filters`. Applied
             * after `delete_by_filter` but before any other write operations in the same request.
             */
            fun patchByFilter(patchByFilter: PatchByFilter) =
                patchByFilter(JsonField.of(patchByFilter))

            /**
             * Sets [Builder.patchByFilter] to an arbitrary JSON value.
             *
             * You should usually call [Builder.patchByFilter] with a well-typed [PatchByFilter]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun patchByFilter(patchByFilter: JsonField<PatchByFilter>) = apply {
                this.patchByFilter = patchByFilter
            }

            /**
             * If `true`, a `patch_by_filter` that matches more than the maximum number of documents
             * (see https://turbopuffer.com/docs/limits) patches up to that maximum, and sets
             * `rows_remaining` in the response if more documents may match. Repeat the request to
             * patch the rest. If `false`, such a request fails and patches nothing.
             */
            fun patchByFilterAllowPartial(patchByFilterAllowPartial: Boolean) =
                patchByFilterAllowPartial(JsonField.of(patchByFilterAllowPartial))

            /**
             * Sets [Builder.patchByFilterAllowPartial] to an arbitrary JSON value.
             *
             * You should usually call [Builder.patchByFilterAllowPartial] with a well-typed
             * [Boolean] value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun patchByFilterAllowPartial(patchByFilterAllowPartial: JsonField<Boolean>) = apply {
                this.patchByFilterAllowPartial = patchByFilterAllowPartial
            }

            /**
             * Documents to patch, in a columnar format. Like `upsert_columns`, but only the
             * specified attributes are written. Patches to IDs that don't exist are ignored. Vector
             * attributes and embedding sources can't be patched.
             */
            fun patchColumns(patchColumns: Columns) = patchColumns(JsonField.of(patchColumns))

            /**
             * Sets [Builder.patchColumns] to an arbitrary JSON value.
             *
             * You should usually call [Builder.patchColumns] with a well-typed [Columns] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun patchColumns(patchColumns: JsonField<Columns>) = apply {
                this.patchColumns = patchColumns
            }

            /**
             * A condition evaluated against the current value of each document targeted by a patch
             * write. Only documents that pass the condition are patched.
             */
            fun patchCondition(patchCondition: Filter) =
                patchCondition(JsonField.of(patchCondition))

            /**
             * Sets [Builder.patchCondition] to an arbitrary JSON value.
             *
             * You should usually call [Builder.patchCondition] with a well-typed [Filter] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun patchCondition(patchCondition: JsonField<Filter>) = apply {
                this.patchCondition = patchCondition
            }

            /**
             * Documents to patch, in a row-based format. Like `upsert_rows`, but only the specified
             * attributes are written. Patches to IDs that don't exist are ignored. Vector
             * attributes and embedding sources can't be patched.
             */
            fun patchRows(patchRows: List<Row>) = patchRows(JsonField.of(patchRows))

            /**
             * Sets [Builder.patchRows] to an arbitrary JSON value.
             *
             * You should usually call [Builder.patchRows] with a well-typed `List<Row>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun patchRows(patchRows: JsonField<List<Row>>) = apply {
                this.patchRows = patchRows.map { it.toMutableList() }
            }

            /**
             * Adds a single [Row] to [patchRows].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addPatchRow(patchRow: Row) = apply {
                patchRows =
                    (patchRows ?: JsonField.of(mutableListOf())).also {
                        checkKnown("patchRows", it).add(patchRow)
                    }
            }

            /**
             * If true, return the IDs of affected rows (deleted, patched, upserted) in the
             * response. For filtered and conditional writes, only IDs for writes that succeeded
             * will be included.
             */
            fun returnAffectedIds(returnAffectedIds: Boolean) =
                returnAffectedIds(JsonField.of(returnAffectedIds))

            /**
             * Sets [Builder.returnAffectedIds] to an arbitrary JSON value.
             *
             * You should usually call [Builder.returnAffectedIds] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun returnAffectedIds(returnAffectedIds: JsonField<Boolean>) = apply {
                this.returnAffectedIds = returnAffectedIds
            }

            /** The schema of the attributes attached to the documents. */
            fun schema(schema: TopLevelSchema) = schema(JsonField.of(schema))

            /**
             * Sets [Builder.schema] to an arbitrary JSON value.
             *
             * You should usually call [Builder.schema] with a well-typed [Schema] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun schema(schema: JsonField<TopLevelSchema>) = apply { this.schema = schema }

            /**
             * Configuration for namespace sharding, which partitions a namespace's documents across
             * multiple internal shards to scale indexing and query throughput beyond a single
             * machine. Sharding can only be configured on a namespace's inaugural write, and cannot
             * be added to or changed on an existing namespace.
             */
            fun sharding(sharding: ShardingConfig) = sharding(JsonField.of(sharding))

            /**
             * Sets [Builder.sharding] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sharding] with a well-typed [ShardingConfig] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sharding(sharding: JsonField<ShardingConfig>) = apply { this.sharding = sharding }

            /**
             * Documents to upsert, in a columnar format. Existing documents with matching IDs are
             * overwritten entirely. Use `patch_columns` to update only specific attributes.
             */
            fun upsertColumns(upsertColumns: Columns) = upsertColumns(JsonField.of(upsertColumns))

            /**
             * Sets [Builder.upsertColumns] to an arbitrary JSON value.
             *
             * You should usually call [Builder.upsertColumns] with a well-typed [Columns] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun upsertColumns(upsertColumns: JsonField<Columns>) = apply {
                this.upsertColumns = upsertColumns
            }

            /**
             * A condition evaluated against the current value of each document targeted by an
             * upsert write. Only documents that pass the condition are upserted.
             */
            fun upsertCondition(upsertCondition: Filter) =
                upsertCondition(JsonField.of(upsertCondition))

            /**
             * Sets [Builder.upsertCondition] to an arbitrary JSON value.
             *
             * You should usually call [Builder.upsertCondition] with a well-typed [Filter] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun upsertCondition(upsertCondition: JsonField<Filter>) = apply {
                this.upsertCondition = upsertCondition
            }

            /**
             * Documents to upsert, in a row-based format. Each row has an `id` and any number of
             * other attributes. Existing documents with matching IDs are overwritten entirely. Use
             * `patch_rows` to update only specific attributes. If the namespace has vector
             * attributes, every document must include all of them.
             */
            fun upsertRows(upsertRows: List<Row>) = upsertRows(JsonField.of(upsertRows))

            /**
             * Sets [Builder.upsertRows] to an arbitrary JSON value.
             *
             * You should usually call [Builder.upsertRows] with a well-typed `List<Row>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun upsertRows(upsertRows: JsonField<List<Row>>) = apply {
                this.upsertRows = upsertRows.map { it.toMutableList() }
            }

            /**
             * Adds a single [Row] to [upsertRows].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addUpsertRow(upsertRow: Row) = apply {
                upsertRows =
                    (upsertRows ?: JsonField.of(mutableListOf())).also {
                        checkKnown("upsertRows", it).add(upsertRow)
                    }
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
                    branchFromNamespace,
                    copyFromNamespace,
                    createNamespace,
                    deleteByFilter,
                    deleteByFilterAllowPartial,
                    deleteCondition,
                    (deletes ?: JsonMissing.of()).map { it.toImmutable() },
                    disableBackpressure,
                    distanceMetric,
                    encryption,
                    patchByFilter,
                    patchByFilterAllowPartial,
                    patchColumns,
                    patchCondition,
                    (patchRows ?: JsonMissing.of()).map { it.toImmutable() },
                    returnAffectedIds,
                    schema,
                    sharding,
                    upsertColumns,
                    upsertCondition,
                    (upsertRows ?: JsonMissing.of()).map { it.toImmutable() },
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

            branchFromNamespace().ifPresent { it.validate() }
            copyFromNamespace().ifPresent { it.validate() }
            createNamespace()
            deleteByFilterAllowPartial()
            deletes()
            disableBackpressure()
            distanceMetric().ifPresent { it.validate() }
            encryption().ifPresent { it.validate() }
            patchByFilter().ifPresent { it.validate() }
            patchByFilterAllowPartial()
            patchColumns()
            patchRows()
            returnAffectedIds()
            schema().ifPresent { it.values.forEach { it.validate() } }
            sharding().ifPresent { it.validate() }
            upsertColumns()
            upsertRows()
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
            (branchFromNamespace.asKnown().getOrNull()?.validity() ?: 0) +
                (copyFromNamespace.asKnown().getOrNull()?.validity() ?: 0) +
                (if (createNamespace.asKnown().isPresent) 1 else 0) +
                (if (deleteByFilterAllowPartial.asKnown().isPresent) 1 else 0) +
                (deletes.asKnown().getOrNull()?.size ?: 0) +
                (if (disableBackpressure.asKnown().isPresent) 1 else 0) +
                (distanceMetric.asKnown().getOrNull()?.validity() ?: 0) +
                (encryption.asKnown().getOrNull()?.validity() ?: 0) +
                (patchByFilter.asKnown().getOrNull()?.validity() ?: 0) +
                (if (patchByFilterAllowPartial.asKnown().isPresent) 1 else 0) +
                (patchColumns.asKnown().getOrNull()?.values?.sumOf { it.size } ?: 0) +
                (patchRows.asKnown().getOrNull()?.size ?: 0) +
                (if (returnAffectedIds.asKnown().isPresent) 1 else 0) +
                (schema.asKnown().getOrNull()?.values?.sumOf { it.validity() } ?: 0) +
                (sharding.asKnown().getOrNull()?.validity() ?: 0) +
                (upsertColumns.asKnown().getOrNull()?.values?.sumOf { it.size } ?: 0) +
                (upsertRows.asKnown().getOrNull()?.size ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                branchFromNamespace == other.branchFromNamespace &&
                copyFromNamespace == other.copyFromNamespace &&
                createNamespace == other.createNamespace &&
                deleteByFilter == other.deleteByFilter &&
                deleteByFilterAllowPartial == other.deleteByFilterAllowPartial &&
                deleteCondition == other.deleteCondition &&
                deletes == other.deletes &&
                disableBackpressure == other.disableBackpressure &&
                distanceMetric == other.distanceMetric &&
                encryption == other.encryption &&
                patchByFilter == other.patchByFilter &&
                patchByFilterAllowPartial == other.patchByFilterAllowPartial &&
                patchColumns == other.patchColumns &&
                patchCondition == other.patchCondition &&
                patchRows == other.patchRows &&
                returnAffectedIds == other.returnAffectedIds &&
                schema == other.schema &&
                sharding == other.sharding &&
                upsertColumns == other.upsertColumns &&
                upsertCondition == other.upsertCondition &&
                upsertRows == other.upsertRows &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                branchFromNamespace,
                copyFromNamespace,
                createNamespace,
                deleteByFilter,
                deleteByFilterAllowPartial,
                deleteCondition,
                deletes,
                disableBackpressure,
                distanceMetric,
                encryption,
                patchByFilter,
                patchByFilterAllowPartial,
                patchColumns,
                patchCondition,
                patchRows,
                returnAffectedIds,
                schema,
                sharding,
                upsertColumns,
                upsertCondition,
                upsertRows,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{branchFromNamespace=$branchFromNamespace, copyFromNamespace=$copyFromNamespace, createNamespace=$createNamespace, deleteByFilter=$deleteByFilter, deleteByFilterAllowPartial=$deleteByFilterAllowPartial, deleteCondition=$deleteCondition, deletes=$deletes, disableBackpressure=$disableBackpressure, distanceMetric=$distanceMetric, encryption=$encryption, patchByFilter=$patchByFilter, patchByFilterAllowPartial=$patchByFilterAllowPartial, patchColumns=$patchColumns, patchCondition=$patchCondition, patchRows=$patchRows, returnAffectedIds=$returnAffectedIds, schema=$schema, sharding=$sharding, upsertColumns=$upsertColumns, upsertCondition=$upsertCondition, upsertRows=$upsertRows, additionalProperties=$additionalProperties}"
    }

    /**
     * Sets the attributes in `patch` on every document that matches `filters`. Applied after
     * `delete_by_filter` but before any other write operations in the same request.
     */
    class PatchByFilter
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val filters: JsonField<Filter>,
        private val patch: JsonField<Patch>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("filters") @ExcludeMissing filters: JsonField<Filter> = JsonMissing.of(),
            @JsonProperty("patch") @ExcludeMissing patch: JsonField<Patch> = JsonMissing.of(),
        ) : this(filters, patch, mutableMapOf())

        /**
         * Filter by attributes. Same syntax as the query endpoint.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun filters(): Optional<Filter> = filters.getOptional("filters")

        /**
         * Returns the raw JSON value of [filters].
         *
         * Unlike [filters], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("filters") @ExcludeMissing fun _filters(): JsonField<Filter> = filters

        /**
         * The attributes to set on each matching document, mapped to their new values. Vector
         * attributes and embedding sources can't be patched.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun patch(): Patch = patch.getRequired("patch")

        /**
         * Returns the raw JSON value of [patch].
         *
         * Unlike [patch], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("patch") @ExcludeMissing fun _patch(): JsonField<Patch> = patch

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

            /**
             * Returns a mutable builder for constructing an instance of [PatchByFilter].
             *
             * The following fields are required:
             * ```java
             * .filters()
             * .patch()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [PatchByFilter]. */
        class Builder internal constructor() {

            private var filters: JsonField<Filter>? = null
            private var patch: JsonField<Patch>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(patchByFilter: PatchByFilter) = apply {
                filters = patchByFilter.filters
                patch = patchByFilter.patch
                additionalProperties = patchByFilter.additionalProperties.toMutableMap()
            }

            /** Filter by attributes. Same syntax as the query endpoint. */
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
             * The attributes to set on each matching document, mapped to their new values. Vector
             * attributes and embedding sources can't be patched.
             */
            fun patch(patch: Patch) = patch(JsonField.of(patch))

            /**
             * Sets [Builder.patch] to an arbitrary JSON value.
             *
             * You should usually call [Builder.patch] with a well-typed [Patch] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun patch(patch: JsonField<Patch>) = apply { this.patch = patch }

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
             * Returns an immutable instance of [PatchByFilter].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .filters()
             * .patch()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): PatchByFilter =
                PatchByFilter(
                    checkRequired("filters", filters),
                    checkRequired("patch", patch),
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
        fun validate(): PatchByFilter = apply {
            if (validated) {
                return@apply
            }

            filters()
            patch().validate()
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
            (if (filters.asKnown().isPresent) 1 else 0) +
                (patch.asKnown().getOrNull()?.validity() ?: 0)

        /**
         * The attributes to set on each matching document, mapped to their new values. Vector
         * attributes and embedding sources can't be patched.
         */
        class Patch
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

                /** Returns a mutable builder for constructing an instance of [Patch]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Patch]. */
            class Builder internal constructor() {

                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(patch: Patch) = apply {
                    additionalProperties = patch.additionalProperties.toMutableMap()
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
                 * Returns an immutable instance of [Patch].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Patch = Patch(additionalProperties.toImmutable())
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
            fun validate(): Patch = apply {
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

                return other is Patch && additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "Patch{additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is PatchByFilter &&
                filters == other.filters &&
                patch == other.patch &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(filters, patch, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "PatchByFilter{filters=$filters, patch=$patch, additionalProperties=$additionalProperties}"
    }

    /** The schema of the attributes attached to the documents. */
    class Schema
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

            /** Returns a mutable builder for constructing an instance of [Schema]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Schema]. */
        class Builder internal constructor() {

            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(schema: Schema) = apply {
                additionalProperties = schema.additionalProperties.toMutableMap()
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
             * Returns an immutable instance of [Schema].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Schema = Schema(additionalProperties.toImmutable())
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
        fun validate(): Schema = apply {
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

            return other is Schema && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Schema{additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is NamespaceWriteParams &&
            namespace == other.namespace &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(namespace, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "NamespaceWriteParams{namespace=$namespace, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
