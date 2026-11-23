// File generated from our OpenAPI spec by Stainless.

package com.moderntreasury.api.models

import com.moderntreasury.api.core.AutoPager
import com.moderntreasury.api.core.Page
import com.moderntreasury.api.core.checkRequired
import com.moderntreasury.api.core.http.Headers
import com.moderntreasury.api.services.blocking.PaymentRequestService
import java.util.Objects

/** @see PaymentRequestService.list */
class PaymentRequestListPage
private constructor(
    private val service: PaymentRequestService,
    private val params: PaymentRequestListParams,
    private val headers: Headers,
    private val items: List<PaymentRequest>,
) : Page<PaymentRequest> {

    fun perPage(): String? = headers.values("X-Per-Page").firstOrNull()

    fun afterCursor(): String? = headers.values("X-After-Cursor").firstOrNull()

    override fun hasNextPage(): Boolean = afterCursor() != null

    fun nextPageParams(): PaymentRequestListParams {
        val nextCursor =
            afterCursor() ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().afterCursor(nextCursor).build()
    }

    override fun nextPage(): PaymentRequestListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<PaymentRequest> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): PaymentRequestListParams = params

    /** The response that this page was parsed from. */
    override fun items(): List<PaymentRequest> = items

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [PaymentRequestListPage].
         *
         * The following fields are required:
         * ```kotlin
         * .service()
         * .params()
         * .headers()
         * .items()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [PaymentRequestListPage]. */
    class Builder internal constructor() {

        private var service: PaymentRequestService? = null
        private var params: PaymentRequestListParams? = null
        private var headers: Headers? = null
        private var items: List<PaymentRequest>? = null

        internal fun from(paymentRequestListPage: PaymentRequestListPage) = apply {
            service = paymentRequestListPage.service
            params = paymentRequestListPage.params
            headers = paymentRequestListPage.headers
            items = paymentRequestListPage.items
        }

        fun service(service: PaymentRequestService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: PaymentRequestListParams) = apply { this.params = params }

        fun headers(headers: Headers) = apply { this.headers = headers }

        /** The response that this page was parsed from. */
        fun items(items: List<PaymentRequest>) = apply { this.items = items }

        /**
         * Returns an immutable instance of [PaymentRequestListPage].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .service()
         * .params()
         * .headers()
         * .items()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): PaymentRequestListPage =
            PaymentRequestListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("headers", headers),
                checkRequired("items", items),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is PaymentRequestListPage &&
            service == other.service &&
            params == other.params &&
            headers == other.headers &&
            items == other.items
    }

    override fun hashCode(): Int = Objects.hash(service, params, headers, items)

    override fun toString() =
        "PaymentRequestListPage{service=$service, params=$params, headers=$headers, items=$items}"
}
