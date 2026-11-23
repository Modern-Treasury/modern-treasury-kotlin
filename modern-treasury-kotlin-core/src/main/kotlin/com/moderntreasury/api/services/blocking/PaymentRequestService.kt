// File generated from our OpenAPI spec by Stainless.

package com.moderntreasury.api.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.moderntreasury.api.core.ClientOptions
import com.moderntreasury.api.core.RequestOptions
import com.moderntreasury.api.core.http.HttpResponseFor
import com.moderntreasury.api.models.PaymentRequest
import com.moderntreasury.api.models.PaymentRequestCancelSimulationParams
import com.moderntreasury.api.models.PaymentRequestListPage
import com.moderntreasury.api.models.PaymentRequestListParams
import com.moderntreasury.api.models.PaymentRequestRetrieveParams
import com.moderntreasury.api.models.PaymentRequestSimulateParams
import com.moderntreasury.api.models.PaymentRequestUpdateParams

interface PaymentRequestService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: (ClientOptions.Builder) -> Unit): PaymentRequestService

    /** Gets an incoming wire drawdown request. */
    fun retrieve(
        id: String,
        params: PaymentRequestRetrieveParams = PaymentRequestRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): PaymentRequest = retrieve(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        params: PaymentRequestRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): PaymentRequest

    /** @see retrieve */
    fun retrieve(id: String, requestOptions: RequestOptions): PaymentRequest =
        retrieve(id, PaymentRequestRetrieveParams.none(), requestOptions)

    /** Approves or declines a pending wire drawdown request. */
    fun update(
        id: String,
        params: PaymentRequestUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): PaymentRequest = update(params.toBuilder().id(id).build(), requestOptions)

    /** @see update */
    fun update(
        params: PaymentRequestUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): PaymentRequest

    /** Lists incoming wire drawdown requests. */
    fun list(
        params: PaymentRequestListParams = PaymentRequestListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): PaymentRequestListPage

    /** @see list */
    fun list(requestOptions: RequestOptions): PaymentRequestListPage =
        list(PaymentRequestListParams.none(), requestOptions)

    /** Simulates cancellation of a pending wire drawdown request in sandbox. */
    fun cancelSimulation(
        id: String,
        params: PaymentRequestCancelSimulationParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): PaymentRequest = cancelSimulation(params.toBuilder().id(id).build(), requestOptions)

    /** @see cancelSimulation */
    fun cancelSimulation(
        params: PaymentRequestCancelSimulationParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): PaymentRequest

    /** Simulates receiving a wire drawdown request in sandbox. */
    fun simulate(
        params: PaymentRequestSimulateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): PaymentRequest

    /**
     * A view of [PaymentRequestService] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): PaymentRequestService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /api/payment_requests/{id}`, but is otherwise the
         * same as [PaymentRequestService.retrieve].
         */
        @MustBeClosed
        fun retrieve(
            id: String,
            params: PaymentRequestRetrieveParams = PaymentRequestRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<PaymentRequest> =
            retrieve(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: PaymentRequestRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<PaymentRequest>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(id: String, requestOptions: RequestOptions): HttpResponseFor<PaymentRequest> =
            retrieve(id, PaymentRequestRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /api/payment_requests/{id}`, but is otherwise the
         * same as [PaymentRequestService.update].
         */
        @MustBeClosed
        fun update(
            id: String,
            params: PaymentRequestUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<PaymentRequest> =
            update(params.toBuilder().id(id).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(
            params: PaymentRequestUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<PaymentRequest>

        /**
         * Returns a raw HTTP response for `get /api/payment_requests`, but is otherwise the same as
         * [PaymentRequestService.list].
         */
        @MustBeClosed
        fun list(
            params: PaymentRequestListParams = PaymentRequestListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<PaymentRequestListPage>

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<PaymentRequestListPage> =
            list(PaymentRequestListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /api/simulations/payment_requests/{id}`, but is
         * otherwise the same as [PaymentRequestService.cancelSimulation].
         */
        @MustBeClosed
        fun cancelSimulation(
            id: String,
            params: PaymentRequestCancelSimulationParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<PaymentRequest> =
            cancelSimulation(params.toBuilder().id(id).build(), requestOptions)

        /** @see cancelSimulation */
        @MustBeClosed
        fun cancelSimulation(
            params: PaymentRequestCancelSimulationParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<PaymentRequest>

        /**
         * Returns a raw HTTP response for `post /api/simulations/payment_requests`, but is
         * otherwise the same as [PaymentRequestService.simulate].
         */
        @MustBeClosed
        fun simulate(
            params: PaymentRequestSimulateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<PaymentRequest>
    }
}
