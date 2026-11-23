// File generated from our OpenAPI spec by Stainless.

package com.moderntreasury.api.models

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.moderntreasury.api.core.ExcludeMissing
import com.moderntreasury.api.core.JsonField
import com.moderntreasury.api.core.JsonMissing
import com.moderntreasury.api.core.JsonValue
import com.moderntreasury.api.core.Params
import com.moderntreasury.api.core.checkRequired
import com.moderntreasury.api.core.http.Headers
import com.moderntreasury.api.core.http.QueryParams
import com.moderntreasury.api.errors.ModernTreasuryInvalidDataException
import java.util.Collections
import java.util.Objects

/** Simulates receiving a wire drawdown request in sandbox. */
class PaymentRequestSimulateParams
private constructor(
    private val body: PaymentRequestSimulationCreateRequest,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /**
     * Value in specified currency's smallest unit. e.g. $10 would be represented as 1000.
     *
     * @throws ModernTreasuryInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun amount(): Long = body.amount()

    /**
     * @throws ModernTreasuryInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun internalAccountId(): String = body.internalAccountId()

    /**
     * @throws ModernTreasuryInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun requestingAccountNumber(): String = body.requestingAccountNumber()

    /**
     * @throws ModernTreasuryInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun requestingPartyName(): String = body.requestingPartyName()

    /**
     * @throws ModernTreasuryInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun requestingRoutingNumber(): String = body.requestingRoutingNumber()

    /**
     * An optional description for internal use.
     *
     * @throws ModernTreasuryInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun description(): String? = body.description()

    /**
     * Returns the raw JSON value of [amount].
     *
     * Unlike [amount], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _amount(): JsonField<Long> = body._amount()

    /**
     * Returns the raw JSON value of [internalAccountId].
     *
     * Unlike [internalAccountId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _internalAccountId(): JsonField<String> = body._internalAccountId()

    /**
     * Returns the raw JSON value of [requestingAccountNumber].
     *
     * Unlike [requestingAccountNumber], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    fun _requestingAccountNumber(): JsonField<String> = body._requestingAccountNumber()

    /**
     * Returns the raw JSON value of [requestingPartyName].
     *
     * Unlike [requestingPartyName], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _requestingPartyName(): JsonField<String> = body._requestingPartyName()

    /**
     * Returns the raw JSON value of [requestingRoutingNumber].
     *
     * Unlike [requestingRoutingNumber], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    fun _requestingRoutingNumber(): JsonField<String> = body._requestingRoutingNumber()

    /**
     * Returns the raw JSON value of [description].
     *
     * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _description(): JsonField<String> = body._description()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [PaymentRequestSimulateParams].
         *
         * The following fields are required:
         * ```kotlin
         * .amount()
         * .internalAccountId()
         * .requestingAccountNumber()
         * .requestingPartyName()
         * .requestingRoutingNumber()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [PaymentRequestSimulateParams]. */
    class Builder internal constructor() {

        private var body: PaymentRequestSimulationCreateRequest.Builder =
            PaymentRequestSimulationCreateRequest.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        internal fun from(paymentRequestSimulateParams: PaymentRequestSimulateParams) = apply {
            body = paymentRequestSimulateParams.body.toBuilder()
            additionalHeaders = paymentRequestSimulateParams.additionalHeaders.toBuilder()
            additionalQueryParams = paymentRequestSimulateParams.additionalQueryParams.toBuilder()
        }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [amount]
         * - [internalAccountId]
         * - [requestingAccountNumber]
         * - [requestingPartyName]
         * - [requestingRoutingNumber]
         * - etc.
         */
        fun body(body: PaymentRequestSimulationCreateRequest) = apply {
            this.body = body.toBuilder()
        }

        /** Value in specified currency's smallest unit. e.g. $10 would be represented as 1000. */
        fun amount(amount: Long) = apply { body.amount(amount) }

        /**
         * Sets [Builder.amount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.amount] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun amount(amount: JsonField<Long>) = apply { body.amount(amount) }

        fun internalAccountId(internalAccountId: String) = apply {
            body.internalAccountId(internalAccountId)
        }

        /**
         * Sets [Builder.internalAccountId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.internalAccountId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun internalAccountId(internalAccountId: JsonField<String>) = apply {
            body.internalAccountId(internalAccountId)
        }

        fun requestingAccountNumber(requestingAccountNumber: String) = apply {
            body.requestingAccountNumber(requestingAccountNumber)
        }

        /**
         * Sets [Builder.requestingAccountNumber] to an arbitrary JSON value.
         *
         * You should usually call [Builder.requestingAccountNumber] with a well-typed [String]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun requestingAccountNumber(requestingAccountNumber: JsonField<String>) = apply {
            body.requestingAccountNumber(requestingAccountNumber)
        }

        fun requestingPartyName(requestingPartyName: String) = apply {
            body.requestingPartyName(requestingPartyName)
        }

        /**
         * Sets [Builder.requestingPartyName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.requestingPartyName] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun requestingPartyName(requestingPartyName: JsonField<String>) = apply {
            body.requestingPartyName(requestingPartyName)
        }

        fun requestingRoutingNumber(requestingRoutingNumber: String) = apply {
            body.requestingRoutingNumber(requestingRoutingNumber)
        }

        /**
         * Sets [Builder.requestingRoutingNumber] to an arbitrary JSON value.
         *
         * You should usually call [Builder.requestingRoutingNumber] with a well-typed [String]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun requestingRoutingNumber(requestingRoutingNumber: JsonField<String>) = apply {
            body.requestingRoutingNumber(requestingRoutingNumber)
        }

        /** An optional description for internal use. */
        fun description(description: String?) = apply { body.description(description) }

        /**
         * Sets [Builder.description] to an arbitrary JSON value.
         *
         * You should usually call [Builder.description] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun description(description: JsonField<String>) = apply { body.description(description) }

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
         * Returns an immutable instance of [PaymentRequestSimulateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .amount()
         * .internalAccountId()
         * .requestingAccountNumber()
         * .requestingPartyName()
         * .requestingRoutingNumber()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): PaymentRequestSimulateParams =
            PaymentRequestSimulateParams(
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): PaymentRequestSimulationCreateRequest = body

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    class PaymentRequestSimulationCreateRequest
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val amount: JsonField<Long>,
        private val internalAccountId: JsonField<String>,
        private val requestingAccountNumber: JsonField<String>,
        private val requestingPartyName: JsonField<String>,
        private val requestingRoutingNumber: JsonField<String>,
        private val description: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("amount") @ExcludeMissing amount: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("internal_account_id")
            @ExcludeMissing
            internalAccountId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("requesting_account_number")
            @ExcludeMissing
            requestingAccountNumber: JsonField<String> = JsonMissing.of(),
            @JsonProperty("requesting_party_name")
            @ExcludeMissing
            requestingPartyName: JsonField<String> = JsonMissing.of(),
            @JsonProperty("requesting_routing_number")
            @ExcludeMissing
            requestingRoutingNumber: JsonField<String> = JsonMissing.of(),
            @JsonProperty("description")
            @ExcludeMissing
            description: JsonField<String> = JsonMissing.of(),
        ) : this(
            amount,
            internalAccountId,
            requestingAccountNumber,
            requestingPartyName,
            requestingRoutingNumber,
            description,
            mutableMapOf(),
        )

        /**
         * Value in specified currency's smallest unit. e.g. $10 would be represented as 1000.
         *
         * @throws ModernTreasuryInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun amount(): Long = amount.getRequired("amount")

        /**
         * @throws ModernTreasuryInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun internalAccountId(): String = internalAccountId.getRequired("internal_account_id")

        /**
         * @throws ModernTreasuryInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun requestingAccountNumber(): String =
            requestingAccountNumber.getRequired("requesting_account_number")

        /**
         * @throws ModernTreasuryInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun requestingPartyName(): String = requestingPartyName.getRequired("requesting_party_name")

        /**
         * @throws ModernTreasuryInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun requestingRoutingNumber(): String =
            requestingRoutingNumber.getRequired("requesting_routing_number")

        /**
         * An optional description for internal use.
         *
         * @throws ModernTreasuryInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun description(): String? = description.getNullable("description")

        /**
         * Returns the raw JSON value of [amount].
         *
         * Unlike [amount], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("amount") @ExcludeMissing fun _amount(): JsonField<Long> = amount

        /**
         * Returns the raw JSON value of [internalAccountId].
         *
         * Unlike [internalAccountId], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("internal_account_id")
        @ExcludeMissing
        fun _internalAccountId(): JsonField<String> = internalAccountId

        /**
         * Returns the raw JSON value of [requestingAccountNumber].
         *
         * Unlike [requestingAccountNumber], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("requesting_account_number")
        @ExcludeMissing
        fun _requestingAccountNumber(): JsonField<String> = requestingAccountNumber

        /**
         * Returns the raw JSON value of [requestingPartyName].
         *
         * Unlike [requestingPartyName], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("requesting_party_name")
        @ExcludeMissing
        fun _requestingPartyName(): JsonField<String> = requestingPartyName

        /**
         * Returns the raw JSON value of [requestingRoutingNumber].
         *
         * Unlike [requestingRoutingNumber], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("requesting_routing_number")
        @ExcludeMissing
        fun _requestingRoutingNumber(): JsonField<String> = requestingRoutingNumber

        /**
         * Returns the raw JSON value of [description].
         *
         * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("description")
        @ExcludeMissing
        fun _description(): JsonField<String> = description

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
             * [PaymentRequestSimulationCreateRequest].
             *
             * The following fields are required:
             * ```kotlin
             * .amount()
             * .internalAccountId()
             * .requestingAccountNumber()
             * .requestingPartyName()
             * .requestingRoutingNumber()
             * ```
             */
            fun builder() = Builder()
        }

        /** A builder for [PaymentRequestSimulationCreateRequest]. */
        class Builder internal constructor() {

            private var amount: JsonField<Long>? = null
            private var internalAccountId: JsonField<String>? = null
            private var requestingAccountNumber: JsonField<String>? = null
            private var requestingPartyName: JsonField<String>? = null
            private var requestingRoutingNumber: JsonField<String>? = null
            private var description: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            internal fun from(
                paymentRequestSimulationCreateRequest: PaymentRequestSimulationCreateRequest
            ) = apply {
                amount = paymentRequestSimulationCreateRequest.amount
                internalAccountId = paymentRequestSimulationCreateRequest.internalAccountId
                requestingAccountNumber =
                    paymentRequestSimulationCreateRequest.requestingAccountNumber
                requestingPartyName = paymentRequestSimulationCreateRequest.requestingPartyName
                requestingRoutingNumber =
                    paymentRequestSimulationCreateRequest.requestingRoutingNumber
                description = paymentRequestSimulationCreateRequest.description
                additionalProperties =
                    paymentRequestSimulationCreateRequest.additionalProperties.toMutableMap()
            }

            /**
             * Value in specified currency's smallest unit. e.g. $10 would be represented as 1000.
             */
            fun amount(amount: Long) = amount(JsonField.of(amount))

            /**
             * Sets [Builder.amount] to an arbitrary JSON value.
             *
             * You should usually call [Builder.amount] with a well-typed [Long] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun amount(amount: JsonField<Long>) = apply { this.amount = amount }

            fun internalAccountId(internalAccountId: String) =
                internalAccountId(JsonField.of(internalAccountId))

            /**
             * Sets [Builder.internalAccountId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.internalAccountId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun internalAccountId(internalAccountId: JsonField<String>) = apply {
                this.internalAccountId = internalAccountId
            }

            fun requestingAccountNumber(requestingAccountNumber: String) =
                requestingAccountNumber(JsonField.of(requestingAccountNumber))

            /**
             * Sets [Builder.requestingAccountNumber] to an arbitrary JSON value.
             *
             * You should usually call [Builder.requestingAccountNumber] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun requestingAccountNumber(requestingAccountNumber: JsonField<String>) = apply {
                this.requestingAccountNumber = requestingAccountNumber
            }

            fun requestingPartyName(requestingPartyName: String) =
                requestingPartyName(JsonField.of(requestingPartyName))

            /**
             * Sets [Builder.requestingPartyName] to an arbitrary JSON value.
             *
             * You should usually call [Builder.requestingPartyName] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun requestingPartyName(requestingPartyName: JsonField<String>) = apply {
                this.requestingPartyName = requestingPartyName
            }

            fun requestingRoutingNumber(requestingRoutingNumber: String) =
                requestingRoutingNumber(JsonField.of(requestingRoutingNumber))

            /**
             * Sets [Builder.requestingRoutingNumber] to an arbitrary JSON value.
             *
             * You should usually call [Builder.requestingRoutingNumber] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun requestingRoutingNumber(requestingRoutingNumber: JsonField<String>) = apply {
                this.requestingRoutingNumber = requestingRoutingNumber
            }

            /** An optional description for internal use. */
            fun description(description: String?) = description(JsonField.ofNullable(description))

            /**
             * Sets [Builder.description] to an arbitrary JSON value.
             *
             * You should usually call [Builder.description] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun description(description: JsonField<String>) = apply {
                this.description = description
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
             * Returns an immutable instance of [PaymentRequestSimulationCreateRequest].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```kotlin
             * .amount()
             * .internalAccountId()
             * .requestingAccountNumber()
             * .requestingPartyName()
             * .requestingRoutingNumber()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): PaymentRequestSimulationCreateRequest =
                PaymentRequestSimulationCreateRequest(
                    checkRequired("amount", amount),
                    checkRequired("internalAccountId", internalAccountId),
                    checkRequired("requestingAccountNumber", requestingAccountNumber),
                    checkRequired("requestingPartyName", requestingPartyName),
                    checkRequired("requestingRoutingNumber", requestingRoutingNumber),
                    description,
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
         * @throws ModernTreasuryInvalidDataException if any value type in this object doesn't match
         *   its expected type.
         */
        fun validate(): PaymentRequestSimulationCreateRequest = apply {
            if (validated) {
                return@apply
            }

            amount()
            internalAccountId()
            requestingAccountNumber()
            requestingPartyName()
            requestingRoutingNumber()
            description()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: ModernTreasuryInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        internal fun validity(): Int =
            (if (amount.asKnown() == null) 0 else 1) +
                (if (internalAccountId.asKnown() == null) 0 else 1) +
                (if (requestingAccountNumber.asKnown() == null) 0 else 1) +
                (if (requestingPartyName.asKnown() == null) 0 else 1) +
                (if (requestingRoutingNumber.asKnown() == null) 0 else 1) +
                (if (description.asKnown() == null) 0 else 1)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is PaymentRequestSimulationCreateRequest &&
                amount == other.amount &&
                internalAccountId == other.internalAccountId &&
                requestingAccountNumber == other.requestingAccountNumber &&
                requestingPartyName == other.requestingPartyName &&
                requestingRoutingNumber == other.requestingRoutingNumber &&
                description == other.description &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                amount,
                internalAccountId,
                requestingAccountNumber,
                requestingPartyName,
                requestingRoutingNumber,
                description,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "PaymentRequestSimulationCreateRequest{amount=$amount, internalAccountId=$internalAccountId, requestingAccountNumber=$requestingAccountNumber, requestingPartyName=$requestingPartyName, requestingRoutingNumber=$requestingRoutingNumber, description=$description, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is PaymentRequestSimulateParams &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "PaymentRequestSimulateParams{body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
