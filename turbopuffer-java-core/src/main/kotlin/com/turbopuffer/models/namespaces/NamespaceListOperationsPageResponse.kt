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
import com.turbopuffer.core.checkKnown
import com.turbopuffer.core.checkRequired
import com.turbopuffer.core.toImmutable
import com.turbopuffer.errors.TurbopufferInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class NamespaceListOperationsPageResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val nextCursor: JsonField<String>,
    private val operations: JsonField<List<OperationSummary>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("next_cursor")
        @ExcludeMissing
        nextCursor: JsonField<String> = JsonMissing.of(),
        @JsonProperty("operations")
        @ExcludeMissing
        operations: JsonField<List<OperationSummary>> = JsonMissing.of(),
    ) : this(nextCursor, operations, mutableMapOf())

    /**
     * The cursor for the next page, or null on the last page.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun nextCursor(): Optional<String> = nextCursor.getOptional("next_cursor")

    /**
     * The operations on this page, in ascending order of start time.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun operations(): List<OperationSummary> = operations.getRequired("operations")

    /**
     * Returns the raw JSON value of [nextCursor].
     *
     * Unlike [nextCursor], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("next_cursor") @ExcludeMissing fun _nextCursor(): JsonField<String> = nextCursor

    /**
     * Returns the raw JSON value of [operations].
     *
     * Unlike [operations], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("operations")
    @ExcludeMissing
    fun _operations(): JsonField<List<OperationSummary>> = operations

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
         * Returns a mutable builder for constructing an instance of
         * [NamespaceListOperationsPageResponse].
         *
         * The following fields are required:
         * ```java
         * .nextCursor()
         * .operations()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [NamespaceListOperationsPageResponse]. */
    class Builder internal constructor() {

        private var nextCursor: JsonField<String>? = null
        private var operations: JsonField<MutableList<OperationSummary>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            namespaceListOperationsPageResponse: NamespaceListOperationsPageResponse
        ) = apply {
            nextCursor = namespaceListOperationsPageResponse.nextCursor
            operations = namespaceListOperationsPageResponse.operations.map { it.toMutableList() }
            additionalProperties =
                namespaceListOperationsPageResponse.additionalProperties.toMutableMap()
        }

        /** The cursor for the next page, or null on the last page. */
        fun nextCursor(nextCursor: String?) = nextCursor(JsonField.ofNullable(nextCursor))

        /** Alias for calling [Builder.nextCursor] with `nextCursor.orElse(null)`. */
        fun nextCursor(nextCursor: Optional<String>) = nextCursor(nextCursor.getOrNull())

        /**
         * Sets [Builder.nextCursor] to an arbitrary JSON value.
         *
         * You should usually call [Builder.nextCursor] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun nextCursor(nextCursor: JsonField<String>) = apply { this.nextCursor = nextCursor }

        /** The operations on this page, in ascending order of start time. */
        fun operations(operations: List<OperationSummary>) = operations(JsonField.of(operations))

        /**
         * Sets [Builder.operations] to an arbitrary JSON value.
         *
         * You should usually call [Builder.operations] with a well-typed `List<OperationSummary>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun operations(operations: JsonField<List<OperationSummary>>) = apply {
            this.operations = operations.map { it.toMutableList() }
        }

        /**
         * Adds a single [OperationSummary] to [operations].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addOperation(operation: OperationSummary) = apply {
            operations =
                (operations ?: JsonField.of(mutableListOf())).also {
                    checkKnown("operations", it).add(operation)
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
         * Returns an immutable instance of [NamespaceListOperationsPageResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .nextCursor()
         * .operations()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): NamespaceListOperationsPageResponse =
            NamespaceListOperationsPageResponse(
                checkRequired("nextCursor", nextCursor),
                checkRequired("operations", operations).map { it.toImmutable() },
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws TurbopufferInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    fun validate(): NamespaceListOperationsPageResponse = apply {
        if (validated) {
            return@apply
        }

        nextCursor()
        operations().forEach { it.validate() }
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
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        (if (nextCursor.asKnown().isPresent) 1 else 0) +
            (operations.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is NamespaceListOperationsPageResponse &&
            nextCursor == other.nextCursor &&
            operations == other.operations &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(nextCursor, operations, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "NamespaceListOperationsPageResponse{nextCursor=$nextCursor, operations=$operations, additionalProperties=$additionalProperties}"
}
