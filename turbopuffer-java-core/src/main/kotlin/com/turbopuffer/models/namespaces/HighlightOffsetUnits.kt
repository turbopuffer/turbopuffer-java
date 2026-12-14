// File generated from our OpenAPI spec by Stainless.

package com.turbopuffer.models.namespaces

import com.fasterxml.jackson.annotation.JsonCreator
import com.turbopuffer.core.Enum
import com.turbopuffer.core.JsonField
import com.turbopuffer.errors.TurbopufferInvalidDataException

/** The units to report highlighted fragment offsets in. */
class HighlightOffsetUnits @JsonCreator private constructor(private val value: JsonField<String>) :
    Enum {

    /**
     * Returns this class instance's raw value.
     *
     * This is usually only useful if this instance was deserialized from data that doesn't match
     * any known member, and you want to know that value. For example, if the SDK is on an older
     * version than the API, then the API may respond with new members that the SDK is unaware of.
     */
    @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

    companion object {

        /** Offsets in UTF-8 bytes. Matches strings in Rust and Go. */
        @JvmField val UTF_8 = of("utf-8")

        /** Offsets in UTF-16 code units. Matches strings in JavaScript and Java. */
        @JvmField val UTF_16 = of("utf-16")

        /** Offsets in Unicode code points. Matches strings in Python. */
        @JvmField val CODEPOINTS = of("codepoints")

        @JvmStatic fun of(value: String) = HighlightOffsetUnits(JsonField.of(value))
    }

    /** An enum containing [HighlightOffsetUnits]'s known values. */
    enum class Known {
        /** Offsets in UTF-8 bytes. Matches strings in Rust and Go. */
        UTF_8,
        /** Offsets in UTF-16 code units. Matches strings in JavaScript and Java. */
        UTF_16,
        /** Offsets in Unicode code points. Matches strings in Python. */
        CODEPOINTS,
    }

    /**
     * An enum containing [HighlightOffsetUnits]'s known values, as well as an [_UNKNOWN] member.
     *
     * An instance of [HighlightOffsetUnits] can contain an unknown value in a couple of cases:
     * - It was deserialized from data that doesn't match any known member. For example, if the SDK
     *   is on an older version than the API, then the API may respond with new members that the SDK
     *   is unaware of.
     * - It was constructed with an arbitrary value using the [of] method.
     */
    enum class Value {
        /** Offsets in UTF-8 bytes. Matches strings in Rust and Go. */
        UTF_8,
        /** Offsets in UTF-16 code units. Matches strings in JavaScript and Java. */
        UTF_16,
        /** Offsets in Unicode code points. Matches strings in Python. */
        CODEPOINTS,
        /**
         * An enum member indicating that [HighlightOffsetUnits] was instantiated with an unknown
         * value.
         */
        _UNKNOWN,
    }

    /**
     * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN] if
     * the class was instantiated with an unknown value.
     *
     * Use the [known] method instead if you're certain the value is always known or if you want to
     * throw for the unknown case.
     */
    fun value(): Value =
        when (this) {
            UTF_8 -> Value.UTF_8
            UTF_16 -> Value.UTF_16
            CODEPOINTS -> Value.CODEPOINTS
            else -> Value._UNKNOWN
        }

    /**
     * Returns an enum member corresponding to this class instance's value.
     *
     * Use the [value] method instead if you're uncertain the value is always known and don't want
     * to throw for the unknown case.
     *
     * @throws TurbopufferInvalidDataException if this class instance's value is a not a known
     *   member.
     */
    fun known(): Known =
        when (this) {
            UTF_8 -> Known.UTF_8
            UTF_16 -> Known.UTF_16
            CODEPOINTS -> Known.CODEPOINTS
            else -> throw TurbopufferInvalidDataException("Unknown HighlightOffsetUnits: $value")
        }

    /**
     * Returns this class instance's primitive wire representation.
     *
     * This differs from the [toString] method because that method is primarily for debugging and
     * generally doesn't throw.
     *
     * @throws TurbopufferInvalidDataException if this class instance's value does not have the
     *   expected primitive type.
     */
    fun asString(): String =
        _value().asString().orElseThrow { TurbopufferInvalidDataException("Value is not a String") }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws TurbopufferInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    fun validate(): HighlightOffsetUnits = apply {
        if (validated) {
            return@apply
        }

        known()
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
    @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is HighlightOffsetUnits && value == other.value
    }

    override fun hashCode() = value.hashCode()

    override fun toString() = value.toString()
}
