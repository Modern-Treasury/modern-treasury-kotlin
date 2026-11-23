// File generated from our OpenAPI spec by Stainless.

package com.moderntreasury.api.models

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PaymentRequestUpdateParamsTest {

    @Test
    fun create() {
        PaymentRequestUpdateParams.builder()
            .id("id")
            .status(PaymentRequestUpdateParams.Status.APPROVED)
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            PaymentRequestUpdateParams.builder()
                .id("id")
                .status(PaymentRequestUpdateParams.Status.APPROVED)
                .build()

        assertThat(params._pathParam(0)).isEqualTo("id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            PaymentRequestUpdateParams.builder()
                .id("id")
                .status(PaymentRequestUpdateParams.Status.APPROVED)
                .build()

        val body = params._body()

        assertThat(body.status()).isEqualTo(PaymentRequestUpdateParams.Status.APPROVED)
    }
}
