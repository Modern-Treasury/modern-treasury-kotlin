// File generated from our OpenAPI spec by Stainless.

package com.moderntreasury.api.models

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.moderntreasury.api.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PaymentRequestTest {

    @Test
    fun create() {
        val paymentRequest =
            PaymentRequest.builder()
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .amount(0L)
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .currency(Currency.AED)
                .description("description")
                .internalAccountId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .liveMode(true)
                .object_("object")
                .paymentType(PaymentRequest.PaymentType.WIRE)
                .requestingPartyName("requesting_party_name")
                .requestingRoutingNumber("requesting_routing_number")
                .status(PaymentRequest.Status.APPROVED)
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        assertThat(paymentRequest.id()).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(paymentRequest.amount()).isEqualTo(0L)
        assertThat(paymentRequest.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(paymentRequest.currency()).isEqualTo(Currency.AED)
        assertThat(paymentRequest.description()).isEqualTo("description")
        assertThat(paymentRequest.internalAccountId())
            .isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(paymentRequest.liveMode()).isEqualTo(true)
        assertThat(paymentRequest.object_()).isEqualTo("object")
        assertThat(paymentRequest.paymentType()).isEqualTo(PaymentRequest.PaymentType.WIRE)
        assertThat(paymentRequest.requestingPartyName()).isEqualTo("requesting_party_name")
        assertThat(paymentRequest.requestingRoutingNumber()).isEqualTo("requesting_routing_number")
        assertThat(paymentRequest.status()).isEqualTo(PaymentRequest.Status.APPROVED)
        assertThat(paymentRequest.updatedAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val paymentRequest =
            PaymentRequest.builder()
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .amount(0L)
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .currency(Currency.AED)
                .description("description")
                .internalAccountId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .liveMode(true)
                .object_("object")
                .paymentType(PaymentRequest.PaymentType.WIRE)
                .requestingPartyName("requesting_party_name")
                .requestingRoutingNumber("requesting_routing_number")
                .status(PaymentRequest.Status.APPROVED)
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val roundtrippedPaymentRequest =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(paymentRequest),
                jacksonTypeRef<PaymentRequest>(),
            )

        assertThat(roundtrippedPaymentRequest).isEqualTo(paymentRequest)
    }
}
