// File generated from our OpenAPI spec by Stainless.

package com.moderntreasury.api.models

import com.moderntreasury.api.core.http.QueryParams
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PaymentRequestListParamsTest {

    @Test
    fun create() {
        PaymentRequestListParams.builder()
            .id("id")
            .afterCursor("after_cursor")
            .createdAtEnd(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .createdAtStart(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .internalAccountId("internal_account_id")
            .paymentType(PaymentRequestListParams.PaymentType.WIRE)
            .perPage(0L)
            .status(PaymentRequestListParams.Status.APPROVED)
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            PaymentRequestListParams.builder()
                .id("id")
                .afterCursor("after_cursor")
                .createdAtEnd(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .createdAtStart(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .internalAccountId("internal_account_id")
                .paymentType(PaymentRequestListParams.PaymentType.WIRE)
                .perPage(0L)
                .status(PaymentRequestListParams.Status.APPROVED)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("id", "id")
                    .put("after_cursor", "after_cursor")
                    .put("created_at_end", "2019-12-27T18:11:19.117Z")
                    .put("created_at_start", "2019-12-27T18:11:19.117Z")
                    .put("internal_account_id", "internal_account_id")
                    .put("payment_type", "wire")
                    .put("per_page", "0")
                    .put("status", "approved")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = PaymentRequestListParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
