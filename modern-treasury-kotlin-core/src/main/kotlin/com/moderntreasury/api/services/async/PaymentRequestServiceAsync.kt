// File generated from our OpenAPI spec by Stainless.

package com.moderntreasury.api.services.async

import com.google.errorprone.annotations.MustBeClosed
import com.moderntreasury.api.core.ClientOptions
import com.moderntreasury.api.core.RequestOptions
import com.moderntreasury.api.core.http.HttpResponseFor
import com.moderntreasury.api.models.PaymentRequest
import com.moderntreasury.api.models.PaymentRequestCancelSimulationParams
import com.moderntreasury.api.models.PaymentRequestListPageAsync
import com.moderntreasury.api.models.PaymentRequestListParams
import com.moderntreasury.api.models.PaymentRequestRetrieveParams
import com.moderntreasury.api.models.PaymentRequestSimulateParams
import com.moderntreasury.api.models.PaymentRequestUpdateParams

interface PaymentRequestServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: (ClientOptions.Builder) -> Unit): PaymentRequestServiceAsync

    /** Gets an incoming wire drawdown request. */
    suspend fun retrieve(
        id: String,
        params: PaymentRequestRetrieveParams = PaymentRequestRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): PaymentRequest = retrieve(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieve */
    suspend fun retrieve(
        params: PaymentRequestRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): PaymentRequest

    /** @see retrieve */
    suspend fun retrieve(id: String, requestOptions: RequestOptions): PaymentRequest =
        retrieve(id, PaymentRequestRetrieveParams.none(), requestOptions)

    /** Approves or declines a pending wire drawdown request. */
    suspend fun update(
        id: String,
        params: PaymentRequestUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): PaymentRequest = update(params.toBuilder().id(id).build(), requestOptions)

    /** @see update */
    suspend fun update(
        params: PaymentRequestUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): PaymentRequest

    /** Lists incoming wire drawdown requests. */
    suspend fun list(
        params: PaymentRequestListParams = PaymentRequestListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): PaymentRequestListPageAsync

    /** @see list */
    suspend fun list(requestOptions: RequestOptions): PaymentRequestListPageAsync =
        list(PaymentRequestListParams.none(), requestOptions)

    /** Simulates cancellation of a pending wire drawdown request in sandbox. */
    suspend fun cancelSimulation(
        id: String,
        params: PaymentRequestCancelSimulationParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): PaymentRequest = cancelSimulation(params.toBuilder().id(id).build(), requestOptions)

    /** @see cancelSimulation */
    suspend fun cancelSimulation(
        params: PaymentRequestCancelSimulationParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): PaymentRequest

    /** Simulates receiving a wire drawdown request in sandbox. */
    suspend fun simulate(
        params: PaymentRequestSimulateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): PaymentRequest

    /**
     * A view of [PaymentRequestServiceAsync] that provides access to raw HTTP responses for each
     * method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): PaymentRequestServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /api/payment_requests/{id}`, but is otherwise the
         * same as [PaymentRequestServiceAsync.retrieve].
         */
        @MustBeClosed
        suspend fun retrieve(
            id: String,
            params: PaymentRequestRetrieveParams = PaymentRequestRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<PaymentRequest> =
            retrieve(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        suspend fun retrieve(
            params: PaymentRequestRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<PaymentRequest>

        /** @see retrieve */
        @MustBeClosed
        suspend fun retrieve(
            id: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<PaymentRequest> =
            retrieve(id, PaymentRequestRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /api/payment_requests/{id}`, but is otherwise the
         * same as [PaymentRequestServiceAsync.update].
         */
        @MustBeClosed
        suspend fun update(
            id: String,
            params: PaymentRequestUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<PaymentRequest> =
            update(params.toBuilder().id(id).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        suspend fun update(
            params: PaymentRequestUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<PaymentRequest>

        /**
         * Returns a raw HTTP response for `get /api/payment_requests`, but is otherwise the same as
         * [PaymentRequestServiceAsync.list].
         */
        @MustBeClosed
        suspend fun list(
            params: PaymentRequestListParams = PaymentRequestListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<PaymentRequestListPageAsync>

        /** @see list */
        @MustBeClosed
        suspend fun list(
            requestOptions: RequestOptions
        ): HttpResponseFor<PaymentRequestListPageAsync> =
            list(PaymentRequestListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /api/simulations/payment_requests/{id}`, but is
         * otherwise the same as [PaymentRequestServiceAsync.cancelSimulation].
         */
        @MustBeClosed
        suspend fun cancelSimulation(
            id: String,
            params: PaymentRequestCancelSimulationParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<PaymentRequest> =
            cancelSimulation(params.toBuilder().id(id).build(), requestOptions)

        /** @see cancelSimulation */
        @MustBeClosed
        suspend fun cancelSimulation(
            params: PaymentRequestCancelSimulationParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<PaymentRequest>

        /**
         * Returns a raw HTTP response for `post /api/simulations/payment_requests`, but is
         * otherwise the same as [PaymentRequestServiceAsync.simulate].
         */
        @MustBeClosed
        suspend fun simulate(
            params: PaymentRequestSimulateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<PaymentRequest>
    }
}
