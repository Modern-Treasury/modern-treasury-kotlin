// File generated from our OpenAPI spec by Stainless.

package com.moderntreasury.api.client

import com.moderntreasury.api.core.ClientOptions
import com.moderntreasury.api.core.RequestOptions
import com.moderntreasury.api.core.getPackageVersion
import com.moderntreasury.api.core.handlers.errorBodyHandler
import com.moderntreasury.api.core.handlers.errorHandler
import com.moderntreasury.api.core.handlers.jsonHandler
import com.moderntreasury.api.core.http.HttpMethod
import com.moderntreasury.api.core.http.HttpRequest
import com.moderntreasury.api.core.http.HttpResponse
import com.moderntreasury.api.core.http.HttpResponse.Handler
import com.moderntreasury.api.core.http.HttpResponseFor
import com.moderntreasury.api.core.http.parseable
import com.moderntreasury.api.core.prepare
import com.moderntreasury.api.models.ClientPingParams
import com.moderntreasury.api.models.PingResponse
import com.moderntreasury.api.services.blocking.AccountCollectionFlowService
import com.moderntreasury.api.services.blocking.AccountCollectionFlowServiceImpl
import com.moderntreasury.api.services.blocking.AccountDetailService
import com.moderntreasury.api.services.blocking.AccountDetailServiceImpl
import com.moderntreasury.api.services.blocking.BulkRequestService
import com.moderntreasury.api.services.blocking.BulkRequestServiceImpl
import com.moderntreasury.api.services.blocking.BulkResultService
import com.moderntreasury.api.services.blocking.BulkResultServiceImpl
import com.moderntreasury.api.services.blocking.CaseService
import com.moderntreasury.api.services.blocking.CaseServiceImpl
import com.moderntreasury.api.services.blocking.ConnectionLegalEntityService
import com.moderntreasury.api.services.blocking.ConnectionLegalEntityServiceImpl
import com.moderntreasury.api.services.blocking.ConnectionService
import com.moderntreasury.api.services.blocking.ConnectionServiceImpl
import com.moderntreasury.api.services.blocking.CounterpartyService
import com.moderntreasury.api.services.blocking.CounterpartyServiceImpl
import com.moderntreasury.api.services.blocking.DocumentService
import com.moderntreasury.api.services.blocking.DocumentServiceImpl
import com.moderntreasury.api.services.blocking.EmbeddableFlowService
import com.moderntreasury.api.services.blocking.EmbeddableFlowServiceImpl
import com.moderntreasury.api.services.blocking.EventService
import com.moderntreasury.api.services.blocking.EventServiceImpl
import com.moderntreasury.api.services.blocking.ExpectedPaymentService
import com.moderntreasury.api.services.blocking.ExpectedPaymentServiceImpl
import com.moderntreasury.api.services.blocking.ExternalAccountService
import com.moderntreasury.api.services.blocking.ExternalAccountServiceImpl
import com.moderntreasury.api.services.blocking.ForeignExchangeQuoteService
import com.moderntreasury.api.services.blocking.ForeignExchangeQuoteServiceImpl
import com.moderntreasury.api.services.blocking.HoldService
import com.moderntreasury.api.services.blocking.HoldServiceImpl
import com.moderntreasury.api.services.blocking.IdentificationService
import com.moderntreasury.api.services.blocking.IdentificationServiceImpl
import com.moderntreasury.api.services.blocking.IncomingPaymentDetailService
import com.moderntreasury.api.services.blocking.IncomingPaymentDetailServiceImpl
import com.moderntreasury.api.services.blocking.InternalAccountService
import com.moderntreasury.api.services.blocking.InternalAccountServiceImpl
import com.moderntreasury.api.services.blocking.InvoiceService
import com.moderntreasury.api.services.blocking.InvoiceServiceImpl
import com.moderntreasury.api.services.blocking.JournalEntryService
import com.moderntreasury.api.services.blocking.JournalEntryServiceImpl
import com.moderntreasury.api.services.blocking.JournalReportService
import com.moderntreasury.api.services.blocking.JournalReportServiceImpl
import com.moderntreasury.api.services.blocking.JournalSourceService
import com.moderntreasury.api.services.blocking.JournalSourceServiceImpl
import com.moderntreasury.api.services.blocking.LedgerAccountBalanceMonitorService
import com.moderntreasury.api.services.blocking.LedgerAccountBalanceMonitorServiceImpl
import com.moderntreasury.api.services.blocking.LedgerAccountCategoryService
import com.moderntreasury.api.services.blocking.LedgerAccountCategoryServiceImpl
import com.moderntreasury.api.services.blocking.LedgerAccountService
import com.moderntreasury.api.services.blocking.LedgerAccountServiceImpl
import com.moderntreasury.api.services.blocking.LedgerAccountSettlementService
import com.moderntreasury.api.services.blocking.LedgerAccountSettlementServiceImpl
import com.moderntreasury.api.services.blocking.LedgerAccountStatementService
import com.moderntreasury.api.services.blocking.LedgerAccountStatementServiceImpl
import com.moderntreasury.api.services.blocking.LedgerEntryService
import com.moderntreasury.api.services.blocking.LedgerEntryServiceImpl
import com.moderntreasury.api.services.blocking.LedgerService
import com.moderntreasury.api.services.blocking.LedgerServiceImpl
import com.moderntreasury.api.services.blocking.LedgerTransactionService
import com.moderntreasury.api.services.blocking.LedgerTransactionServiceImpl
import com.moderntreasury.api.services.blocking.LegalEntityAssociationService
import com.moderntreasury.api.services.blocking.LegalEntityAssociationServiceImpl
import com.moderntreasury.api.services.blocking.LegalEntityService
import com.moderntreasury.api.services.blocking.LegalEntityServiceImpl
import com.moderntreasury.api.services.blocking.LineItemService
import com.moderntreasury.api.services.blocking.LineItemServiceImpl
import com.moderntreasury.api.services.blocking.PaymentActionService
import com.moderntreasury.api.services.blocking.PaymentActionServiceImpl
import com.moderntreasury.api.services.blocking.PaymentFlowService
import com.moderntreasury.api.services.blocking.PaymentFlowServiceImpl
import com.moderntreasury.api.services.blocking.PaymentOrderService
import com.moderntreasury.api.services.blocking.PaymentOrderServiceImpl
import com.moderntreasury.api.services.blocking.PaymentReferenceService
import com.moderntreasury.api.services.blocking.PaymentReferenceServiceImpl
import com.moderntreasury.api.services.blocking.PaymentRequestService
import com.moderntreasury.api.services.blocking.PaymentRequestServiceImpl
import com.moderntreasury.api.services.blocking.ReturnService
import com.moderntreasury.api.services.blocking.ReturnServiceImpl
import com.moderntreasury.api.services.blocking.RoutingDetailService
import com.moderntreasury.api.services.blocking.RoutingDetailServiceImpl
import com.moderntreasury.api.services.blocking.TransactionService
import com.moderntreasury.api.services.blocking.TransactionServiceImpl
import com.moderntreasury.api.services.blocking.ValidationService
import com.moderntreasury.api.services.blocking.ValidationServiceImpl
import com.moderntreasury.api.services.blocking.VirtualAccountService
import com.moderntreasury.api.services.blocking.VirtualAccountServiceImpl
import com.moderntreasury.api.services.blocking.VirtualAccountSettingService
import com.moderntreasury.api.services.blocking.VirtualAccountSettingServiceImpl
import com.moderntreasury.api.services.blocking.WebhookService
import com.moderntreasury.api.services.blocking.WebhookServiceImpl

class ModernTreasuryClientImpl(private val clientOptions: ClientOptions) : ModernTreasuryClient {

    private val clientOptionsWithUserAgent =
        if (clientOptions.headers.names().contains("User-Agent")) clientOptions
        else
            clientOptions
                .toBuilder()
                .putHeader("User-Agent", "${javaClass.simpleName}/Kotlin ${getPackageVersion()}")
                .build()

    // Pass the original clientOptions so that this client sets its own User-Agent.
    private val async: ModernTreasuryClientAsync by lazy {
        ModernTreasuryClientAsyncImpl(clientOptions)
    }

    private val withRawResponse: ModernTreasuryClient.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val connections: ConnectionService by lazy {
        ConnectionServiceImpl(clientOptionsWithUserAgent)
    }

    private val counterparties: CounterpartyService by lazy {
        CounterpartyServiceImpl(clientOptionsWithUserAgent)
    }

    private val events: EventService by lazy { EventServiceImpl(clientOptionsWithUserAgent) }

    private val expectedPayments: ExpectedPaymentService by lazy {
        ExpectedPaymentServiceImpl(clientOptionsWithUserAgent)
    }

    private val externalAccounts: ExternalAccountService by lazy {
        ExternalAccountServiceImpl(clientOptionsWithUserAgent)
    }

    private val incomingPaymentDetails: IncomingPaymentDetailService by lazy {
        IncomingPaymentDetailServiceImpl(clientOptionsWithUserAgent)
    }

    private val invoices: InvoiceService by lazy { InvoiceServiceImpl(clientOptionsWithUserAgent) }

    private val documents: DocumentService by lazy {
        DocumentServiceImpl(clientOptionsWithUserAgent)
    }

    private val accountCollectionFlows: AccountCollectionFlowService by lazy {
        AccountCollectionFlowServiceImpl(clientOptionsWithUserAgent)
    }

    private val accountDetails: AccountDetailService by lazy {
        AccountDetailServiceImpl(clientOptionsWithUserAgent)
    }

    private val routingDetails: RoutingDetailService by lazy {
        RoutingDetailServiceImpl(clientOptionsWithUserAgent)
    }

    private val internalAccounts: InternalAccountService by lazy {
        InternalAccountServiceImpl(clientOptionsWithUserAgent)
    }

    private val ledgers: LedgerService by lazy { LedgerServiceImpl(clientOptionsWithUserAgent) }

    private val ledgerAccountCategories: LedgerAccountCategoryService by lazy {
        LedgerAccountCategoryServiceImpl(clientOptionsWithUserAgent)
    }

    private val ledgerAccounts: LedgerAccountService by lazy {
        LedgerAccountServiceImpl(clientOptionsWithUserAgent)
    }

    private val ledgerAccountBalanceMonitors: LedgerAccountBalanceMonitorService by lazy {
        LedgerAccountBalanceMonitorServiceImpl(clientOptionsWithUserAgent)
    }

    private val ledgerAccountStatements: LedgerAccountStatementService by lazy {
        LedgerAccountStatementServiceImpl(clientOptionsWithUserAgent)
    }

    private val ledgerEntries: LedgerEntryService by lazy {
        LedgerEntryServiceImpl(clientOptionsWithUserAgent)
    }

    private val ledgerTransactions: LedgerTransactionService by lazy {
        LedgerTransactionServiceImpl(clientOptionsWithUserAgent)
    }

    private val lineItems: LineItemService by lazy {
        LineItemServiceImpl(clientOptionsWithUserAgent)
    }

    private val paymentFlows: PaymentFlowService by lazy {
        PaymentFlowServiceImpl(clientOptionsWithUserAgent)
    }

    private val paymentOrders: PaymentOrderService by lazy {
        PaymentOrderServiceImpl(clientOptionsWithUserAgent)
    }

    private val paymentReferences: PaymentReferenceService by lazy {
        PaymentReferenceServiceImpl(clientOptionsWithUserAgent)
    }

    private val paymentRequests: PaymentRequestService by lazy {
        PaymentRequestServiceImpl(clientOptionsWithUserAgent)
    }

    private val returns: ReturnService by lazy { ReturnServiceImpl(clientOptionsWithUserAgent) }

    private val transactions: TransactionService by lazy {
        TransactionServiceImpl(clientOptionsWithUserAgent)
    }

    private val validations: ValidationService by lazy {
        ValidationServiceImpl(clientOptionsWithUserAgent)
    }

    private val webhooks: WebhookService by lazy { WebhookServiceImpl(clientOptions) }

    private val virtualAccounts: VirtualAccountService by lazy {
        VirtualAccountServiceImpl(clientOptionsWithUserAgent)
    }

    private val bulkRequests: BulkRequestService by lazy {
        BulkRequestServiceImpl(clientOptionsWithUserAgent)
    }

    private val bulkResults: BulkResultService by lazy {
        BulkResultServiceImpl(clientOptionsWithUserAgent)
    }

    private val ledgerAccountSettlements: LedgerAccountSettlementService by lazy {
        LedgerAccountSettlementServiceImpl(clientOptionsWithUserAgent)
    }

    private val foreignExchangeQuotes: ForeignExchangeQuoteService by lazy {
        ForeignExchangeQuoteServiceImpl(clientOptionsWithUserAgent)
    }

    private val connectionLegalEntities: ConnectionLegalEntityService by lazy {
        ConnectionLegalEntityServiceImpl(clientOptionsWithUserAgent)
    }

    private val legalEntities: LegalEntityService by lazy {
        LegalEntityServiceImpl(clientOptionsWithUserAgent)
    }

    private val legalEntityAssociations: LegalEntityAssociationService by lazy {
        LegalEntityAssociationServiceImpl(clientOptionsWithUserAgent)
    }

    private val paymentActions: PaymentActionService by lazy {
        PaymentActionServiceImpl(clientOptionsWithUserAgent)
    }

    private val journalEntries: JournalEntryService by lazy {
        JournalEntryServiceImpl(clientOptionsWithUserAgent)
    }

    private val journalSources: JournalSourceService by lazy {
        JournalSourceServiceImpl(clientOptionsWithUserAgent)
    }

    private val journalReports: JournalReportService by lazy {
        JournalReportServiceImpl(clientOptionsWithUserAgent)
    }

    private val holds: HoldService by lazy { HoldServiceImpl(clientOptionsWithUserAgent) }

    private val cases: CaseService by lazy { CaseServiceImpl(clientOptionsWithUserAgent) }

    private val virtualAccountSettings: VirtualAccountSettingService by lazy {
        VirtualAccountSettingServiceImpl(clientOptionsWithUserAgent)
    }

    private val identifications: IdentificationService by lazy {
        IdentificationServiceImpl(clientOptionsWithUserAgent)
    }

    private val embeddableFlows: EmbeddableFlowService by lazy {
        EmbeddableFlowServiceImpl(clientOptionsWithUserAgent)
    }

    override fun async(): ModernTreasuryClientAsync = async

    override fun withRawResponse(): ModernTreasuryClient.WithRawResponse = withRawResponse

    override fun withOptions(modifier: (ClientOptions.Builder) -> Unit): ModernTreasuryClient =
        ModernTreasuryClientImpl(clientOptions.toBuilder().apply(modifier).build())

    override fun connections(): ConnectionService = connections

    override fun counterparties(): CounterpartyService = counterparties

    override fun events(): EventService = events

    override fun expectedPayments(): ExpectedPaymentService = expectedPayments

    override fun externalAccounts(): ExternalAccountService = externalAccounts

    override fun incomingPaymentDetails(): IncomingPaymentDetailService = incomingPaymentDetails

    override fun invoices(): InvoiceService = invoices

    override fun documents(): DocumentService = documents

    override fun accountCollectionFlows(): AccountCollectionFlowService = accountCollectionFlows

    override fun accountDetails(): AccountDetailService = accountDetails

    override fun routingDetails(): RoutingDetailService = routingDetails

    override fun internalAccounts(): InternalAccountService = internalAccounts

    override fun ledgers(): LedgerService = ledgers

    override fun ledgerAccountCategories(): LedgerAccountCategoryService = ledgerAccountCategories

    override fun ledgerAccounts(): LedgerAccountService = ledgerAccounts

    override fun ledgerAccountBalanceMonitors(): LedgerAccountBalanceMonitorService =
        ledgerAccountBalanceMonitors

    override fun ledgerAccountStatements(): LedgerAccountStatementService = ledgerAccountStatements

    override fun ledgerEntries(): LedgerEntryService = ledgerEntries

    override fun ledgerTransactions(): LedgerTransactionService = ledgerTransactions

    override fun lineItems(): LineItemService = lineItems

    override fun paymentFlows(): PaymentFlowService = paymentFlows

    override fun paymentOrders(): PaymentOrderService = paymentOrders

    override fun paymentReferences(): PaymentReferenceService = paymentReferences

    override fun paymentRequests(): PaymentRequestService = paymentRequests

    override fun returns(): ReturnService = returns

    override fun transactions(): TransactionService = transactions

    override fun validations(): ValidationService = validations

    override fun webhooks(): WebhookService = webhooks

    override fun virtualAccounts(): VirtualAccountService = virtualAccounts

    override fun bulkRequests(): BulkRequestService = bulkRequests

    override fun bulkResults(): BulkResultService = bulkResults

    override fun ledgerAccountSettlements(): LedgerAccountSettlementService =
        ledgerAccountSettlements

    override fun foreignExchangeQuotes(): ForeignExchangeQuoteService = foreignExchangeQuotes

    override fun connectionLegalEntities(): ConnectionLegalEntityService = connectionLegalEntities

    override fun legalEntities(): LegalEntityService = legalEntities

    override fun legalEntityAssociations(): LegalEntityAssociationService = legalEntityAssociations

    override fun paymentActions(): PaymentActionService = paymentActions

    override fun journalEntries(): JournalEntryService = journalEntries

    override fun journalSources(): JournalSourceService = journalSources

    override fun journalReports(): JournalReportService = journalReports

    override fun holds(): HoldService = holds

    override fun cases(): CaseService = cases

    override fun virtualAccountSettings(): VirtualAccountSettingService = virtualAccountSettings

    override fun identifications(): IdentificationService = identifications

    override fun embeddableFlows(): EmbeddableFlowService = embeddableFlows

    override fun ping(params: ClientPingParams, requestOptions: RequestOptions): PingResponse =
        // get /api/ping
        withRawResponse().ping(params, requestOptions).parse()

    override fun close() = clientOptions.close()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        ModernTreasuryClient.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val connections: ConnectionService.WithRawResponse by lazy {
            ConnectionServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val counterparties: CounterpartyService.WithRawResponse by lazy {
            CounterpartyServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val events: EventService.WithRawResponse by lazy {
            EventServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val expectedPayments: ExpectedPaymentService.WithRawResponse by lazy {
            ExpectedPaymentServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val externalAccounts: ExternalAccountService.WithRawResponse by lazy {
            ExternalAccountServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val incomingPaymentDetails: IncomingPaymentDetailService.WithRawResponse by lazy {
            IncomingPaymentDetailServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val invoices: InvoiceService.WithRawResponse by lazy {
            InvoiceServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val documents: DocumentService.WithRawResponse by lazy {
            DocumentServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val accountCollectionFlows: AccountCollectionFlowService.WithRawResponse by lazy {
            AccountCollectionFlowServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val accountDetails: AccountDetailService.WithRawResponse by lazy {
            AccountDetailServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val routingDetails: RoutingDetailService.WithRawResponse by lazy {
            RoutingDetailServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val internalAccounts: InternalAccountService.WithRawResponse by lazy {
            InternalAccountServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val ledgers: LedgerService.WithRawResponse by lazy {
            LedgerServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val ledgerAccountCategories: LedgerAccountCategoryService.WithRawResponse by lazy {
            LedgerAccountCategoryServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val ledgerAccounts: LedgerAccountService.WithRawResponse by lazy {
            LedgerAccountServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val ledgerAccountBalanceMonitors:
            LedgerAccountBalanceMonitorService.WithRawResponse by lazy {
            LedgerAccountBalanceMonitorServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val ledgerAccountStatements: LedgerAccountStatementService.WithRawResponse by lazy {
            LedgerAccountStatementServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val ledgerEntries: LedgerEntryService.WithRawResponse by lazy {
            LedgerEntryServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val ledgerTransactions: LedgerTransactionService.WithRawResponse by lazy {
            LedgerTransactionServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val lineItems: LineItemService.WithRawResponse by lazy {
            LineItemServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val paymentFlows: PaymentFlowService.WithRawResponse by lazy {
            PaymentFlowServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val paymentOrders: PaymentOrderService.WithRawResponse by lazy {
            PaymentOrderServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val paymentReferences: PaymentReferenceService.WithRawResponse by lazy {
            PaymentReferenceServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val paymentRequests: PaymentRequestService.WithRawResponse by lazy {
            PaymentRequestServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val returns: ReturnService.WithRawResponse by lazy {
            ReturnServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val transactions: TransactionService.WithRawResponse by lazy {
            TransactionServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val validations: ValidationService.WithRawResponse by lazy {
            ValidationServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val virtualAccounts: VirtualAccountService.WithRawResponse by lazy {
            VirtualAccountServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val bulkRequests: BulkRequestService.WithRawResponse by lazy {
            BulkRequestServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val bulkResults: BulkResultService.WithRawResponse by lazy {
            BulkResultServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val ledgerAccountSettlements:
            LedgerAccountSettlementService.WithRawResponse by lazy {
            LedgerAccountSettlementServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val foreignExchangeQuotes: ForeignExchangeQuoteService.WithRawResponse by lazy {
            ForeignExchangeQuoteServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val connectionLegalEntities: ConnectionLegalEntityService.WithRawResponse by lazy {
            ConnectionLegalEntityServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val legalEntities: LegalEntityService.WithRawResponse by lazy {
            LegalEntityServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val legalEntityAssociations: LegalEntityAssociationService.WithRawResponse by lazy {
            LegalEntityAssociationServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val paymentActions: PaymentActionService.WithRawResponse by lazy {
            PaymentActionServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val journalEntries: JournalEntryService.WithRawResponse by lazy {
            JournalEntryServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val journalSources: JournalSourceService.WithRawResponse by lazy {
            JournalSourceServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val journalReports: JournalReportService.WithRawResponse by lazy {
            JournalReportServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val holds: HoldService.WithRawResponse by lazy {
            HoldServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val cases: CaseService.WithRawResponse by lazy {
            CaseServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val virtualAccountSettings: VirtualAccountSettingService.WithRawResponse by lazy {
            VirtualAccountSettingServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val identifications: IdentificationService.WithRawResponse by lazy {
            IdentificationServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val embeddableFlows: EmbeddableFlowService.WithRawResponse by lazy {
            EmbeddableFlowServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): ModernTreasuryClient.WithRawResponse =
            ModernTreasuryClientImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier).build()
            )

        override fun connections(): ConnectionService.WithRawResponse = connections

        override fun counterparties(): CounterpartyService.WithRawResponse = counterparties

        override fun events(): EventService.WithRawResponse = events

        override fun expectedPayments(): ExpectedPaymentService.WithRawResponse = expectedPayments

        override fun externalAccounts(): ExternalAccountService.WithRawResponse = externalAccounts

        override fun incomingPaymentDetails(): IncomingPaymentDetailService.WithRawResponse =
            incomingPaymentDetails

        override fun invoices(): InvoiceService.WithRawResponse = invoices

        override fun documents(): DocumentService.WithRawResponse = documents

        override fun accountCollectionFlows(): AccountCollectionFlowService.WithRawResponse =
            accountCollectionFlows

        override fun accountDetails(): AccountDetailService.WithRawResponse = accountDetails

        override fun routingDetails(): RoutingDetailService.WithRawResponse = routingDetails

        override fun internalAccounts(): InternalAccountService.WithRawResponse = internalAccounts

        override fun ledgers(): LedgerService.WithRawResponse = ledgers

        override fun ledgerAccountCategories(): LedgerAccountCategoryService.WithRawResponse =
            ledgerAccountCategories

        override fun ledgerAccounts(): LedgerAccountService.WithRawResponse = ledgerAccounts

        override fun ledgerAccountBalanceMonitors():
            LedgerAccountBalanceMonitorService.WithRawResponse = ledgerAccountBalanceMonitors

        override fun ledgerAccountStatements(): LedgerAccountStatementService.WithRawResponse =
            ledgerAccountStatements

        override fun ledgerEntries(): LedgerEntryService.WithRawResponse = ledgerEntries

        override fun ledgerTransactions(): LedgerTransactionService.WithRawResponse =
            ledgerTransactions

        override fun lineItems(): LineItemService.WithRawResponse = lineItems

        override fun paymentFlows(): PaymentFlowService.WithRawResponse = paymentFlows

        override fun paymentOrders(): PaymentOrderService.WithRawResponse = paymentOrders

        override fun paymentReferences(): PaymentReferenceService.WithRawResponse =
            paymentReferences

        override fun paymentRequests(): PaymentRequestService.WithRawResponse = paymentRequests

        override fun returns(): ReturnService.WithRawResponse = returns

        override fun transactions(): TransactionService.WithRawResponse = transactions

        override fun validations(): ValidationService.WithRawResponse = validations

        override fun virtualAccounts(): VirtualAccountService.WithRawResponse = virtualAccounts

        override fun bulkRequests(): BulkRequestService.WithRawResponse = bulkRequests

        override fun bulkResults(): BulkResultService.WithRawResponse = bulkResults

        override fun ledgerAccountSettlements(): LedgerAccountSettlementService.WithRawResponse =
            ledgerAccountSettlements

        override fun foreignExchangeQuotes(): ForeignExchangeQuoteService.WithRawResponse =
            foreignExchangeQuotes

        override fun connectionLegalEntities(): ConnectionLegalEntityService.WithRawResponse =
            connectionLegalEntities

        override fun legalEntities(): LegalEntityService.WithRawResponse = legalEntities

        override fun legalEntityAssociations(): LegalEntityAssociationService.WithRawResponse =
            legalEntityAssociations

        override fun paymentActions(): PaymentActionService.WithRawResponse = paymentActions

        override fun journalEntries(): JournalEntryService.WithRawResponse = journalEntries

        override fun journalSources(): JournalSourceService.WithRawResponse = journalSources

        override fun journalReports(): JournalReportService.WithRawResponse = journalReports

        override fun holds(): HoldService.WithRawResponse = holds

        override fun cases(): CaseService.WithRawResponse = cases

        override fun virtualAccountSettings(): VirtualAccountSettingService.WithRawResponse =
            virtualAccountSettings

        override fun identifications(): IdentificationService.WithRawResponse = identifications

        override fun embeddableFlows(): EmbeddableFlowService.WithRawResponse = embeddableFlows

        private val pingHandler: Handler<PingResponse> =
            jsonHandler<PingResponse>(clientOptions.jsonMapper)

        override fun ping(
            params: ClientPingParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<PingResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "ping")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { pingHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }
    }
}
