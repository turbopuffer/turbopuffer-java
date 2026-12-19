// File generated from our OpenAPI spec by Stainless.

package com.turbopuffer.models.namespaces

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.turbopuffer.core.Enum
import com.turbopuffer.core.ExcludeMissing
import com.turbopuffer.core.JsonField
import com.turbopuffer.core.JsonMissing
import com.turbopuffer.core.JsonValue
import com.turbopuffer.core.checkRequired
import com.turbopuffer.errors.TurbopufferInvalidDataException
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** The current status of an asynchronous operation in a namespace. */
class Operation
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val token: JsonField<String>,
    private val status: JsonField<Status>,
    private val type: JsonField<String>,
    private val finishTime: JsonField<OffsetDateTime>,
    private val progress: JsonField<String>,
    private val progressPercent: JsonField<Double>,
    private val result: JsonField<OperationResult>,
    private val startTime: JsonField<OffsetDateTime>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("token") @ExcludeMissing token: JsonField<String> = JsonMissing.of(),
        @JsonProperty("status") @ExcludeMissing status: JsonField<Status> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonField<String> = JsonMissing.of(),
        @JsonProperty("finish_time")
        @ExcludeMissing
        finishTime: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("progress") @ExcludeMissing progress: JsonField<String> = JsonMissing.of(),
        @JsonProperty("progress_percent")
        @ExcludeMissing
        progressPercent: JsonField<Double> = JsonMissing.of(),
        @JsonProperty("result")
        @ExcludeMissing
        result: JsonField<OperationResult> = JsonMissing.of(),
        @JsonProperty("start_time")
        @ExcludeMissing
        startTime: JsonField<OffsetDateTime> = JsonMissing.of(),
    ) : this(
        token,
        status,
        type,
        finishTime,
        progress,
        progressPercent,
        result,
        startTime,
        mutableMapOf(),
    )

    /**
     * The token to use when polling the operation.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun token(): String = token.getRequired("token")

    /**
     * The last recorded status. Finished operations may have succeeded or failed.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun status(): Status = status.getRequired("status")

    /**
     * The kind of operation, such as copy_from_namespace or recall. New types may be added in the
     * future.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun type(): String = type.getRequired("type")

    /**
     * The time at which the operation finished. Only present for finished operations.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun finishTime(): Optional<OffsetDateTime> = finishTime.getOptional("finish_time")

    /**
     * A freeform description of the operation's progress. Only running operations may include this
     * field, and its format may change.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun progress(): Optional<String> = progress.getOptional("progress")

    /**
     * An estimate of the percentage of work completed, from 0 to 100. Only some running operations
     * report this field. Check `status` to determine whether the operation has finished.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun progressPercent(): Optional<Double> = progressPercent.getOptional("progress_percent")

    /**
     * The result of the operation. Only included when polling a finished operation by token.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun result(): Optional<OperationResult> = result.getOptional("result")

    /**
     * The time at which the operation started.
     *
     * @throws TurbopufferInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun startTime(): Optional<OffsetDateTime> = startTime.getOptional("start_time")

    /**
     * Returns the raw JSON value of [token].
     *
     * Unlike [token], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("token") @ExcludeMissing fun _token(): JsonField<String> = token

    /**
     * Returns the raw JSON value of [status].
     *
     * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<Status> = status

    /**
     * Returns the raw JSON value of [type].
     *
     * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<String> = type

    /**
     * Returns the raw JSON value of [finishTime].
     *
     * Unlike [finishTime], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("finish_time")
    @ExcludeMissing
    fun _finishTime(): JsonField<OffsetDateTime> = finishTime

    /**
     * Returns the raw JSON value of [progress].
     *
     * Unlike [progress], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("progress") @ExcludeMissing fun _progress(): JsonField<String> = progress

    /**
     * Returns the raw JSON value of [progressPercent].
     *
     * Unlike [progressPercent], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("progress_percent")
    @ExcludeMissing
    fun _progressPercent(): JsonField<Double> = progressPercent

    /**
     * Returns the raw JSON value of [result].
     *
     * Unlike [result], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("result") @ExcludeMissing fun _result(): JsonField<OperationResult> = result

    /**
     * Returns the raw JSON value of [startTime].
     *
     * Unlike [startTime], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("start_time")
    @ExcludeMissing
    fun _startTime(): JsonField<OffsetDateTime> = startTime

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
         * Returns a mutable builder for constructing an instance of [Operation].
         *
         * The following fields are required:
         * ```java
         * .token()
         * .status()
         * .type()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [Operation]. */
    class Builder internal constructor() {

        private var token: JsonField<String>? = null
        private var status: JsonField<Status>? = null
        private var type: JsonField<String>? = null
        private var finishTime: JsonField<OffsetDateTime> = JsonMissing.of()
        private var progress: JsonField<String> = JsonMissing.of()
        private var progressPercent: JsonField<Double> = JsonMissing.of()
        private var result: JsonField<OperationResult> = JsonMissing.of()
        private var startTime: JsonField<OffsetDateTime> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(operation: Operation) = apply {
            token = operation.token
            status = operation.status
            type = operation.type
            finishTime = operation.finishTime
            progress = operation.progress
            progressPercent = operation.progressPercent
            result = operation.result
            startTime = operation.startTime
            additionalProperties = operation.additionalProperties.toMutableMap()
        }

        /** The token to use when polling the operation. */
        fun token(token: String) = token(JsonField.of(token))

        /**
         * Sets [Builder.token] to an arbitrary JSON value.
         *
         * You should usually call [Builder.token] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun token(token: JsonField<String>) = apply { this.token = token }

        /** The last recorded status. Finished operations may have succeeded or failed. */
        fun status(status: Status) = status(JsonField.of(status))

        /**
         * Sets [Builder.status] to an arbitrary JSON value.
         *
         * You should usually call [Builder.status] with a well-typed [Status] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun status(status: JsonField<Status>) = apply { this.status = status }

        /**
         * The kind of operation, such as copy_from_namespace or recall. New types may be added in
         * the future.
         */
        fun type(type: String) = type(JsonField.of(type))

        /**
         * Sets [Builder.type] to an arbitrary JSON value.
         *
         * You should usually call [Builder.type] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun type(type: JsonField<String>) = apply { this.type = type }

        /** The time at which the operation finished. Only present for finished operations. */
        fun finishTime(finishTime: OffsetDateTime) = finishTime(JsonField.of(finishTime))

        /**
         * Sets [Builder.finishTime] to an arbitrary JSON value.
         *
         * You should usually call [Builder.finishTime] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun finishTime(finishTime: JsonField<OffsetDateTime>) = apply {
            this.finishTime = finishTime
        }

        /**
         * A freeform description of the operation's progress. Only running operations may include
         * this field, and its format may change.
         */
        fun progress(progress: String) = progress(JsonField.of(progress))

        /**
         * Sets [Builder.progress] to an arbitrary JSON value.
         *
         * You should usually call [Builder.progress] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun progress(progress: JsonField<String>) = apply { this.progress = progress }

        /**
         * An estimate of the percentage of work completed, from 0 to 100. Only some running
         * operations report this field. Check `status` to determine whether the operation has
         * finished.
         */
        fun progressPercent(progressPercent: Double) =
            progressPercent(JsonField.of(progressPercent))

        /**
         * Sets [Builder.progressPercent] to an arbitrary JSON value.
         *
         * You should usually call [Builder.progressPercent] with a well-typed [Double] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun progressPercent(progressPercent: JsonField<Double>) = apply {
            this.progressPercent = progressPercent
        }

        /**
         * The result of the operation. Only included when polling a finished operation by token.
         */
        fun result(result: OperationResult) = result(JsonField.of(result))

        /**
         * Sets [Builder.result] to an arbitrary JSON value.
         *
         * You should usually call [Builder.result] with a well-typed [OperationResult] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun result(result: JsonField<OperationResult>) = apply { this.result = result }

        /** Alias for calling [result] with `OperationResult.ofSuccess(success)`. */
        fun result(success: OperationResult.Success) = result(OperationResult.ofSuccess(success))

        /** Alias for calling [result] with `OperationResult.ofError(error)`. */
        fun result(error: OperationResult.Error) = result(OperationResult.ofError(error))

        /** The time at which the operation started. */
        fun startTime(startTime: OffsetDateTime) = startTime(JsonField.of(startTime))

        /**
         * Sets [Builder.startTime] to an arbitrary JSON value.
         *
         * You should usually call [Builder.startTime] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun startTime(startTime: JsonField<OffsetDateTime>) = apply { this.startTime = startTime }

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
         * Returns an immutable instance of [Operation].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .token()
         * .status()
         * .type()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): Operation =
            Operation(
                checkRequired("token", token),
                checkRequired("status", status),
                checkRequired("type", type),
                finishTime,
                progress,
                progressPercent,
                result,
                startTime,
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
    fun validate(): Operation = apply {
        if (validated) {
            return@apply
        }

        token()
        status().validate()
        type()
        finishTime()
        progress()
        progressPercent()
        result().ifPresent { it.validate() }
        startTime()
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
        (if (token.asKnown().isPresent) 1 else 0) +
            (status.asKnown().getOrNull()?.validity() ?: 0) +
            (if (type.asKnown().isPresent) 1 else 0) +
            (if (finishTime.asKnown().isPresent) 1 else 0) +
            (if (progress.asKnown().isPresent) 1 else 0) +
            (if (progressPercent.asKnown().isPresent) 1 else 0) +
            (result.asKnown().getOrNull()?.validity() ?: 0) +
            (if (startTime.asKnown().isPresent) 1 else 0)

    /** The last recorded status. Finished operations may have succeeded or failed. */
    class Status @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val RUNNING = of("running")

            @JvmField val FINISHED = of("finished")

            @JvmStatic fun of(value: String) = Status(JsonField.of(value))
        }

        /** An enum containing [Status]'s known values. */
        enum class Known {
            RUNNING,
            FINISHED,
        }

        /**
         * An enum containing [Status]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Status] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            RUNNING,
            FINISHED,
            /** An enum member indicating that [Status] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                RUNNING -> Value.RUNNING
                FINISHED -> Value.FINISHED
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws TurbopufferInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                RUNNING -> Known.RUNNING
                FINISHED -> Known.FINISHED
                else -> throw TurbopufferInvalidDataException("Unknown Status: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws TurbopufferInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow {
                TurbopufferInvalidDataException("Value is not a String")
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
        fun validate(): Status = apply {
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
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Status && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is Operation &&
            token == other.token &&
            status == other.status &&
            type == other.type &&
            finishTime == other.finishTime &&
            progress == other.progress &&
            progressPercent == other.progressPercent &&
            result == other.result &&
            startTime == other.startTime &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            token,
            status,
            type,
            finishTime,
            progress,
            progressPercent,
            result,
            startTime,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "Operation{token=$token, status=$status, type=$type, finishTime=$finishTime, progress=$progress, progressPercent=$progressPercent, result=$result, startTime=$startTime, additionalProperties=$additionalProperties}"
}
