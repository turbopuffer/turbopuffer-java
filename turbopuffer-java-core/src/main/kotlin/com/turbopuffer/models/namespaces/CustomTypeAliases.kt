package com.turbopuffer.models.namespaces

import com.fasterxml.jackson.annotation.JsonCreator
import com.turbopuffer.core.JsonString
import com.turbopuffer.core.JsonValue

typealias NamespaceSchemaResponse = Schema

typealias NamespaceUpdateSchemaResponse = Schema

typealias Id = JsonValue

// Generated params classes nest their own AggregateBy, Limit and Schema, which shadow these inside
// them.
internal typealias TopLevelAggregateBy = AggregateBy

internal typealias TopLevelLimit = Limit

internal typealias TopLevelSchema = Schema

// Schema, Row, and Columns are morally type aliases for Map<String,
// AttributeSchemaConfig>, Map<String, JsonValue>, and Map<String,
// List<JsonValue>>, respectively, but we implement them as subclasses in order
// to provide a builder API for convenient construction.

/** A schema for a namespace. */
class Schema : LinkedHashMap<String, AttributeSchemaConfig> {
    constructor(initialCapacity: Int) : super(initialCapacity)

    @JsonCreator constructor(original: Map<out String, AttributeSchemaConfig>) : super(original)

    /** Turns this [Schema] into a [Builder]. */
    fun toBuilder() = Builder().from(this)

    companion object {
        /**
         * Returns a mutable builder for constructing a new [Schema], initialized with the same
         * attributes as this [Schema].
         */
        @JvmStatic fun builder() = Builder()
    }

    class Builder {
        private var attributes = LinkedHashMap<String, AttributeSchemaConfig>()

        @JvmSynthetic
        internal fun from(schema: Schema) = apply { attributes = LinkedHashMap(schema) }

        /** Adds an attribute to the schema. */
        fun put(key: String, value: AttributeSchemaConfig) = apply { attributes.put(key, value) }

        /** Adds all attributes from the map to the schema. */
        fun putAll(attributes: Map<String, AttributeSchemaConfig>) = apply {
            attributes.forEach { put(it.key, it.value) }
        }

        /** Removes the given attribute from the schema. */
        fun remove(key: String) = apply { attributes.remove(key) }

        /** Removes the specified attributes from the schema. */
        fun removeAll(keys: Set<String>) = apply { keys.forEach(::remove) }

        /** Returns an instance of [Schema]. */
        fun build() = Schema(attributes)
    }
}

/** A single document, in a row-based format. */
class Row : LinkedHashMap<String, JsonValue> {
    constructor(initialCapacity: Int) : super(initialCapacity)

    @JsonCreator constructor(original: Map<out String, JsonValue>) : super(original)

    /** Turns this [Row] into a [Builder]. */
    fun toBuilder() = Builder().from(this)

    companion object {
        /**
         * Returns a mutable builder for constructing a new [Row], initialized with the same
         * attributes as this [Row].
         */
        @JvmStatic fun builder() = Builder()
    }

    class Builder {
        private var attributes = LinkedHashMap<String, JsonValue>()

        @JvmSynthetic internal fun from(row: Row) = apply { attributes = LinkedHashMap(row) }

        /**
         * Adds a key-value pair to the row.
         *
         * A [FloatArray] for the `vector` key is sent as a base64 string of its little-endian f32
         * bytes (see [Vectors.encode]), which is much smaller and faster to serialize than a list
         * of numbers. A [FloatArray] for any other key is sent as an array of numbers, as `[]float`
         * attributes require. Use [putVector] for other vector attributes.
         */
        fun put(key: String, value: Any?) = apply {
            attributes.put(key, toJsonValue(value, base64 = key == VECTOR_KEY))
        }

        /**
         * Sets the vector attribute [key] to [vector], sent as a base64 string of its little-endian
         * f32 bytes (see [Vectors.encode]). Use this for vector attributes other than `vector`,
         * which [put] encodes automatically. Don't use it for `[]float` attributes, which must be
         * sent as arrays of numbers.
         */
        fun putVector(key: String, vector: FloatArray) = apply {
            attributes.put(key, toJsonValue(vector, base64 = true))
        }

        /**
         * Sets the row's `vector` attribute, sent as a base64 string of its little-endian f32 bytes
         * (see [Vectors.encode]).
         */
        fun vector(vector: FloatArray) = putVector(VECTOR_KEY, vector)

        /** Adds all key-value pairs from the map to the row. */
        fun putAll(attributes: Map<String, Any?>) = apply {
            attributes.forEach { put(it.key, it.value) }
        }

        /** Removes the entry for the given key from the row. */
        fun remove(key: String) = apply { attributes.remove(key) }

        /** Removes all entries for the given keys from the row. */
        fun removeAll(keys: Set<String>) = apply { keys.forEach(::remove) }

        /** Returns an instance of [Row]. */
        fun build() = Row(attributes)
    }
}

/**
 * An aggregation group is just a Row without an ID field.
 *
 * In other languages we need a separate type for that, but in Java, we don't enforce that Rows have
 * an ID field, so we can just reuse the Row type directly for simplicity.
 */
typealias AggregationGroup = Row

/**
 * A list of documents in columnar format. Each key is a column name, mapped to an array of values
 * for that column.
 */
class Columns : HashMap<String, List<JsonValue>> {
    constructor(initialCapacity: Int) : super(initialCapacity)

    @JsonCreator constructor(original: Map<out String, List<JsonValue>>) : super(original)

    /** Turns this [Columns] into a [Builder]. */
    fun toBuilder() = Builder().from(this)

    companion object {
        /**
         * Returns a mutable builder for constructing a new [Columns], initialized with the same
         * attributes as this [Columns].
         */
        @JvmStatic fun builder() = Builder()
    }

    class Builder {
        private var attributes = LinkedHashMap<String, List<JsonValue>>()

        @JvmSynthetic
        internal fun from(columns: Columns) = apply { attributes = LinkedHashMap(columns) }

        /**
         * Adds an entry for the given column to the [Columns].
         *
         * In the `vector` column, each [FloatArray] element is sent as a base64 string of its
         * little-endian f32 bytes (see [Vectors.encode]), which is much smaller and faster to
         * serialize than a list of numbers. In any other column, a [FloatArray] is sent as an array
         * of numbers, as `[]float` attributes require. Use [putVectors] for other vector columns.
         */
        fun put(key: String, value: List<Any?>) = apply {
            attributes.put(key, value.map { toJsonValue(it, base64 = key == VECTOR_KEY) })
        }

        /**
         * Adds a column with one [FloatArray] per row. See [put] for how they're sent: as base64
         * for the `vector` column, as arrays of numbers otherwise.
         */
        fun put(key: String, value: Array<FloatArray>) = put(key, value.asList())

        /**
         * Sets the vector column [key], one vector per row, each sent as a base64 string of its
         * little-endian f32 bytes (see [Vectors.encode]). Use this for vector columns other than
         * `vector`, which [put] encodes automatically. Don't use it for `[]float` attributes, which
         * must be sent as arrays of numbers.
         */
        fun putVectors(key: String, vectors: List<FloatArray>) = apply {
            attributes.put(key, vectors.map { toJsonValue(it, base64 = true) })
        }

        /** Like [putVectors], for an array of vectors. */
        fun putVectors(key: String, vectors: Array<FloatArray>) = putVectors(key, vectors.asList())

        /**
         * Sets the `vector` column, one dense vector per row, each sent as a base64 string of its
         * little-endian f32 bytes (see [Vectors.encode]).
         */
        fun vector(vectors: List<FloatArray>) = putVectors(VECTOR_KEY, vectors)

        /**
         * Sets the `vector` column, one dense vector per row, each sent as a base64 string of its
         * little-endian f32 bytes (see [Vectors.encode]).
         */
        fun vector(vectors: Array<FloatArray>) = putVectors(VECTOR_KEY, vectors)

        /** Adds all the specified columns to the [Columns]. */
        fun putAll(attributes: Map<String, List<Any?>>) = apply {
            attributes.forEach { put(it.key, it.value) }
        }

        /** Removes the given column. */
        fun remove(key: String) = apply { attributes.remove(key) }

        /** Removes all of the specified columns. */
        fun removeAll(keys: Set<String>) = apply { keys.forEach(::remove) }

        /** Returns an instance of [Columns]. */
        fun build() = Columns(attributes)
    }
}

private const val VECTOR_KEY = "vector"

/**
 * Like [JsonValue.from], but sends a [FloatArray] as a base64 vector (see [Vectors.encode]) if
 * [base64] is set.
 */
private fun toJsonValue(value: Any?, base64: Boolean): JsonValue =
    if (base64 && value is FloatArray) JsonString.of(Vectors.encode(value))
    else JsonValue.from(value)
