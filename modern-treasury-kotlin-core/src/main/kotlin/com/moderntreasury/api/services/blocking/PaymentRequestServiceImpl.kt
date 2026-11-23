// File generated from our OpenAPI spec by Stainless.

package com.moderntreasury.api.services.blocking

import com.moderntreasury.api.core.ClientOptions
import com.moderntreasury.api.core.RequestOptions
import com.moderntreasury.api.core.checkRequired
import com.moderntreasury.api.core.handlers.errorBodyHandler
import com.moderntreasury.api.core.handlers.errorHandler
import com.moderntreasury.api.core.handlers.jsonHandler
import com.moderntreasury.api.core.http.HttpMethod
import com.moderntreasury.api.core.http.HttpRequest
import com.moderntreasury.api.core.http.HttpResponse
import com.moderntreasury.api.core.http.HttpResponse.Handler
import com.moderntreasury.api.core.http.HttpResponseFor
import com.moderntreasury.api.core.http.json
import com.moderntreasury.api.core.http.parseable
import com.moderntreasury.api.core.prepare
import com.moderntreasury.api.models.PaymentRequest
import com.moderntreasury.api.models.PaymentRequestCancelSimulationParams
import com.moderntreasury.api.models.PaymentRequestListPage
import com.moderntreasury.api.models.PaymentRequestListParams
import com.moderntreasury.api.models.PaymentRequestRetrieveParams
import com.moderntreasury.api.models.PaymentRequestSimulateParams
import com.moderntreasury.api.models.PaymentRequestUpdateParams

class PaymentRequestServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    PaymentRequestService {

    private val withRawResponse: PaymentRequestService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): PaymentRequestService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: (ClientOptions.Builder) -> Unit): PaymentRequestService =
        PaymentRequestServiceImpl(clientOptions.toBuilder().apply(modifier).build())

    override fun retrieve(
        params: PaymentRequestRetrieveParams,
        requestOptions: RequestOptions,
    ): PaymentRequest =
        // get /api/payment_requests/{id}
        withRawResponse().retrieve(params, requestOptions).parse()

    override fun update(
        params: PaymentRequestUpdateParams,
        requestOptions: RequestOptions,
    ): PaymentRequest =
        // patch /api/payment_requests/{id}
        withRawResponse().update(params, requestOptions).parse()

    override fun list(
        params: PaymentRequestListParams,
        requestOptions: RequestOptions,
    ): PaymentRequestListPage =
        // get /api/payment_requests
        withRawResponse().list(params, requestOptions).parse()

    override fun cancelSimulation(
        params: PaymentRequestCancelSimulationParams,
        requestOptions: RequestOptions,
    ): PaymentRequest =
        // patch /api/simulations/payment_requests/{id}
        withRawResponse().cancelSimulation(params, requestOptions).parse()

    override fun simulate(
        params: PaymentRequestSimulateParams,
        requestOptions: RequestOptions,
    ): PaymentRequest =
        // post /api/simulations/payment_requests
        withRawResponse().simulate(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        PaymentRequestService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): PaymentRequestService.WithRawResponse =
            PaymentRequestServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier).build()
            )

        private val retrieveHandler: Handler<PaymentRequest> =
            jsonHandler<PaymentRequest>(clientOptions.jsonMapper)

        override fun retrieve(
            params: PaymentRequestRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<PaymentRequest> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "payment_requests", params._pathParam(0))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { retrieveHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val updateHandler: Handler<PaymentRequest> =
            jsonHandler<PaymentRequest>(clientOptions.jsonMapper)

        override fun update(
            params: PaymentRequestUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<PaymentRequest> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.PATCH)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "payment_requests", params._pathParam(0))
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { updateHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val listHandler: Handler<List<PaymentRequest>> =
            jsonHandler<List<PaymentRequest>>(clientOptions.jsonMapper)

        override fun list(
            params: PaymentRequestListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<PaymentRequestListPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "payment_requests")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { listHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.forEach { it.validate() }
                        }
                    }
                    .let {
                        PaymentRequestListPage.builder()
                            .service(PaymentRequestServiceImpl(clientOptions))
                            .params(params)
                            .headers(response.headers())
                            .items(it)
                            .build()
                    }
            }
        }

        private val cancelSimulationHandler: Handler<PaymentRequest> =
            jsonHandler<PaymentRequest>(clientOptions.jsonMapper)

        override fun cancelSimulation(
            params: PaymentRequestCancelSimulationParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<PaymentRequest> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.PATCH)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "simulations", "payment_requests", params._pathParam(0))
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { cancelSimulationHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val simulateHandler: Handler<PaymentRequest> =
            jsonHandler<PaymentRequest>(clientOptions.jsonMapper)

        override fun simulate(
            params: PaymentRequestSimulateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<PaymentRequest> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "simulations", "payment_requests")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { simulateHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }
    }
}
