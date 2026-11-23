// File generated from our OpenAPI spec by Stainless.

package com.moderntreasury.api.services.blocking

import com.moderntreasury.api.TestServerExtension
import com.moderntreasury.api.client.okhttp.ModernTreasuryOkHttpClient
import com.moderntreasury.api.models.PaymentRequestCancelSimulationParams
import com.moderntreasury.api.models.PaymentRequestSimulateParams
import com.moderntreasury.api.models.PaymentRequestUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class PaymentRequestServiceTest {

    @Test
    fun retrieve() {
        val client =
            ModernTreasuryOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .organizationId("my-organization-ID")
                .build()
        val paymentRequestService = client.paymentRequests()

        val paymentRequest = paymentRequestService.retrieve("id")

        paymentRequest.validate()
    }

    @Test
    fun update() {
        val client =
            ModernTreasuryOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .organizationId("my-organization-ID")
                .build()
        val paymentRequestService = client.paymentRequests()

        val paymentRequest =
            paymentRequestService.update(
                PaymentRequestUpdateParams.builder()
                    .id("id")
                    .status(PaymentRequestUpdateParams.Status.APPROVED)
                    .build()
            )

        paymentRequest.validate()
    }

    @Test
    fun list() {
        val client =
            ModernTreasuryOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .organizationId("my-organization-ID")
                .build()
        val paymentRequestService = client.paymentRequests()

        val page = paymentRequestService.list()

        page.items().forEach { it.validate() }
    }

    @Test
    fun cancelSimulation() {
        val client =
            ModernTreasuryOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .organizationId("my-organization-ID")
                .build()
        val paymentRequestService = client.paymentRequests()

        val paymentRequest =
            paymentRequestService.cancelSimulation(
                PaymentRequestCancelSimulationParams.builder()
                    .id("id")
                    .status(PaymentRequestCancelSimulationParams.Status.CANCELLED)
                    .build()
            )

        paymentRequest.validate()
    }

    @Test
    fun simulate() {
        val client =
            ModernTreasuryOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .organizationId("my-organization-ID")
                .build()
        val paymentRequestService = client.paymentRequests()

        val paymentRequest =
            paymentRequestService.simulate(
                PaymentRequestSimulateParams.builder()
                    .amount(0L)
                    .internalAccountId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .requestingAccountNumber("requesting_account_number")
                    .requestingPartyName("requesting_party_name")
                    .requestingRoutingNumber("requesting_routing_number")
                    .description("description")
                    .build()
            )

        paymentRequest.validate()
    }
}
