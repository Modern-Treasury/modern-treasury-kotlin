// File generated from our OpenAPI spec by Stainless.

package com.moderntreasury.api.models

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PaymentRequestSimulateParamsTest {

    @Test
    fun create() {
        PaymentRequestSimulateParams.builder()
            .amount(0L)
            .internalAccountId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .requestingAccountNumber("requesting_account_number")
            .requestingPartyName("requesting_party_name")
            .requestingRoutingNumber("requesting_routing_number")
            .description("description")
            .build()
    }

    @Test
    fun body() {
        val params =
            PaymentRequestSimulateParams.builder()
                .amount(0L)
                .internalAccountId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .requestingAccountNumber("requesting_account_number")
                .requestingPartyName("requesting_party_name")
                .requestingRoutingNumber("requesting_routing_number")
                .description("description")
                .build()

        val body = params._body()

        assertThat(body.amount()).isEqualTo(0L)
        assertThat(body.internalAccountId()).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(body.requestingAccountNumber()).isEqualTo("requesting_account_number")
        assertThat(body.requestingPartyName()).isEqualTo("requesting_party_name")
        assertThat(body.requestingRoutingNumber()).isEqualTo("requesting_routing_number")
        assertThat(body.description()).isEqualTo("description")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            PaymentRequestSimulateParams.builder()
                .amount(0L)
                .internalAccountId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .requestingAccountNumber("requesting_account_number")
                .requestingPartyName("requesting_party_name")
                .requestingRoutingNumber("requesting_routing_number")
                .build()

        val body = params._body()

        assertThat(body.amount()).isEqualTo(0L)
        assertThat(body.internalAccountId()).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(body.requestingAccountNumber()).isEqualTo("requesting_account_number")
        assertThat(body.requestingPartyName()).isEqualTo("requesting_party_name")
        assertThat(body.requestingRoutingNumber()).isEqualTo("requesting_routing_number")
    }
}
