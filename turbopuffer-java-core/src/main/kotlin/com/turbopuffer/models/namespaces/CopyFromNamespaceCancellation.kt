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
import com.turbopuffer.core.allMaxBy
import com.turbopuffer.core.checkRequired
import com.turbopuffer.core.getOrThrow
import com.turbopuffer.errors.TurbopufferInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional

/** The response to a request to cancel a copy. */
@JsonDeserialize(using = CopyFromNamespaceCancellation.Deserializer::class)
@JsonSerialize(using = CopyFromNamespaceCancellation.Serializer::class)
class CopyFromNamespaceCancellation
private constructor(
    private val accepted: Accepted? = null,
    private val finished: JsonValue? = null,
    private val _json: JsonValue? = null,
) {

    /** The cancellation request was accepted (HTTP 202). */
    fun accepted(): Optional<Accepted> = Optional.ofNullable(accepted)

    /** The copy had already finished (HTTP 200). */
    fun finished(): Optional<JsonValue> = Optional.ofNullable(finished)

    fun isAccepted(): Boolean = accepted != null

    fun isFinished(): Boolean = finished != null

    /** The cancellation request was accepted (HTTP 202). */
    fun asAccepted(): Accepted = accepted.getOrThrow("accepted")

    /** The copy had already finished (HTTP 200). */
    fun asFinished(): JsonValue = finished.getOrThrow("finished")

    fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

    /**
     * Maps this instance's current variant to a value of type [T] using the given [visitor].
     *
     * Note that this method is _not_ forwards compatible with new variants from the API, unless
     * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of the
     * SDK gracefully, consider overriding [Visitor.unknown]:
     * ```java
     * import com.turbopuffer.core.JsonValue;
     * import java.util.Optional;
     *
     * Optional<String> result = copyFromNamespaceCancellation.accept(new CopyFromNamespaceCancellation.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitAccepted(Accepted accepted) {
     *         return Optional.of(accepted.toString());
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
     * @throws TurbopufferInvalidDataException if [Visitor.unknown] is not overridden in [visitor]
     *   and the current variant is unknown.
     */
    fun <T> accept(visitor: Visitor<T>): T =
        when {
            accepted != null -> visitor.visitAccepted(accepted)
            finished != null -> visitor.visitFinished(finished)
            else -> visitor.unknown(_json)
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
    fun validate(): CopyFromNamespaceCancellation = apply {
        if (validated) {
            return@apply
        }

        accept(
            object : Visitor<Unit> {
                override fun visitAccepted(accepted: Accepted) {
                    accepted.validate()
                }

                override fun visitFinished(finished: JsonValue) {
                    finished.let {
                        if (it != JsonValue.from(mapOf("status" to "OK"))) {
                            throw TurbopufferInvalidDataException(
                                "'finished' is invalid, received $it"
                            )
                        }
                    }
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
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        accept(
            object : Visitor<Int> {
                override fun visitAccepted(accepted: Accepted) = accepted.validity()

                override fun visitFinished(finished: JsonValue) =
                    finished.let { if (it == JsonValue.from(mapOf("status" to "OK"))) 1 else 0 }

                override fun unknown(json: JsonValue?) = 0
            }
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is CopyFromNamespaceCancellation &&
            accepted == other.accepted &&
            finished == other.finished
    }

    override fun hashCode(): Int = Objects.hash(accepted, finished)

    override fun toString(): String =
        when {
            accepted != null -> "CopyFromNamespaceCancellation{accepted=$accepted}"
            finished != null -> "CopyFromNamespaceCancellation{finished=$finished}"
            _json != null -> "CopyFromNamespaceCancellation{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid CopyFromNamespaceCancellation")
        }

    companion object {

        /** The cancellation request was accepted (HTTP 202). */
        @JvmStatic
        fun ofAccepted(accepted: Accepted) = CopyFromNamespaceCancellation(accepted = accepted)

        /** The copy had already finished (HTTP 200). */
        @JvmStatic
        fun ofFinished() =
            CopyFromNamespaceCancellation(finished = JsonValue.from(mapOf("status" to "OK")))
    }

    /**
     * An interface that defines how to map each variant of [CopyFromNamespaceCancellation] to a
     * value of type [T].
     */
    interface Visitor<out T> {

        /** The cancellation request was accepted (HTTP 202). */
        fun visitAccepted(accepted: Accepted): T

        /** The copy had already finished (HTTP 200). */
        fun visitFinished(finished: JsonValue): T

        /**
         * Maps an unknown variant of [CopyFromNamespaceCancellation] to a value of type [T].
         *
         * An instance of [CopyFromNamespaceCancellation] can contain an unknown variant if it was
         * deserialized from data that doesn't match any known variant. For example, if the SDK is
         * on an older version than the API, then the API may respond with new variants that the SDK
         * is unaware of.
         *
         * @throws TurbopufferInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw TurbopufferInvalidDataException("Unknown CopyFromNamespaceCancellation: $json")
        }
    }

    internal class Deserializer :
        BaseDeserializer<CopyFromNamespaceCancellation>(CopyFromNamespaceCancellation::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): CopyFromNamespaceCancellation {
            val json = JsonValue.fromJsonNode(node)

            val bestMatches =
                sequenceOf(
                        tryDeserialize(node, jacksonTypeRef<JsonValue>())
                            ?.let { CopyFromNamespaceCancellation(finished = it, _json = json) }
                            ?.takeIf { it.isValid() },
                        tryDeserialize(node, jacksonTypeRef<Accepted>())?.let {
                            CopyFromNamespaceCancellation(accepted = it, _json = json)
                        },
                    )
                    .filterNotNull()
                    .allMaxBy { it.validity() }
                    .toList()
            return when (bestMatches.size) {
                // This can happen if what we're deserializing is completely incompatible with all
                // the possible variants (e.g. deserializing from boolean).
                0 -> CopyFromNamespaceCancellation(_json = json)
                1 -> bestMatches.single()
                // If there's more than one match with the highest validity, then use the first
                // completely valid match, or simply the first match if none are completely valid.
                else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
            }
        }
    }

    internal class Serializer :
        BaseSerializer<CopyFromNamespaceCancellation>(CopyFromNamespaceCancellation::class) {

        override fun serialize(
            value: CopyFromNamespaceCancellation,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.accepted != null -> generator.writeObject(value.accepted)
                value.finished != null -> generator.writeObject(value.finished)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid CopyFromNamespaceCancellation")
            }
        }
    }

    /** The cancellation request was accepted (HTTP 202). */
    class Accepted
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val token: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("token") @ExcludeMissing token: JsonField<String> = JsonMissing.of()
        ) : this(token, mutableMapOf())

        /**
         * The original copy token. Use it to poll for the final result.
         *
         * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun token(): String = token.getRequired("token")

        /**
         * Returns the raw JSON value of [token].
         *
         * Unlike [token], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("token") @ExcludeMissing fun _token(): JsonField<String> = token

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
             * Returns a mutable builder for constructing an instance of [Accepted].
             *
             * The following fields are required:
             * ```java
             * .token()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Accepted]. */
        class Builder internal constructor() {

            private var token: JsonField<String>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(accepted: Accepted) = apply {
                token = accepted.token
                additionalProperties = accepted.additionalProperties.toMutableMap()
            }

            /** The original copy token. Use it to poll for the final result. */
            fun token(token: String) = token(JsonField.of(token))

            /**
             * Sets [Builder.token] to an arbitrary JSON value.
             *
             * You should usually call [Builder.token] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun token(token: JsonField<String>) = apply { this.token = token }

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
             * Returns an immutable instance of [Accepted].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .token()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Accepted =
                Accepted(checkRequired("token", token), additionalProperties.toMutableMap())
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
        fun validate(): Accepted = apply {
            if (validated) {
                return@apply
            }

            token()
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
        @JvmSynthetic internal fun validity(): Int = (if (token.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Accepted &&
                token == other.token &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(token, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Accepted{token=$token, additionalProperties=$additionalProperties}"
    }
}
