// File generated from our OpenAPI spec by Stainless.

package com.moderntreasury.api.services.async

import com.moderntreasury.api.TestServerExtension
import com.moderntreasury.api.client.okhttp.ModernTreasuryOkHttpClientAsync
import com.moderntreasury.api.core.JsonValue
import com.moderntreasury.api.models.BankSettings
import com.moderntreasury.api.models.ChildLegalEntityCreate
import com.moderntreasury.api.models.IdentificationCreateRequest
import com.moderntreasury.api.models.LegalEntityAddressCreateRequest
import com.moderntreasury.api.models.LegalEntityAssociationInlineCreate
import com.moderntreasury.api.models.LegalEntityCreateParams
import com.moderntreasury.api.models.LegalEntityIndustryClassification
import com.moderntreasury.api.models.LegalEntityUpdateParams
import com.moderntreasury.api.models.LegalEntityUpdateStatusParams
import com.moderntreasury.api.models.ThirdPartyVerification
import com.moderntreasury.api.models.WealthAndEmploymentDetails
import java.time.LocalDate
import java.time.OffsetDateTime
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
@Disabled("Prism doesn't generate valid recursive LegalEntityAssociation structures")
internal class LegalEntityServiceAsyncTest {

    @Disabled("Mock server doesn't generate valid example responses for recursive schemas")
    @Test
    suspend fun create() {
        val client =
            ModernTreasuryOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .organizationId("my-organization-ID")
                .build()
        val legalEntityServiceAsync = client.legalEntities()

        val legalEntity =
            legalEntityServiceAsync.create(
                LegalEntityCreateParams.builder()
                    .legalEntityType(LegalEntityCreateParams.LegalEntityType.BUSINESS)
                    .addAddress(
                        LegalEntityAddressCreateRequest.builder()
                            .country("country")
                            .line1("line1")
                            .locality("locality")
                            .addAddressType(LegalEntityAddressCreateRequest.AddressType.BUSINESS)
                            .line2("line2")
                            .postalCode("postal_code")
                            .primary(true)
                            .region("region")
                            .build()
                    )
                    .bankSettings(
                        BankSettings.builder()
                            .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                            .backupWithholdingPercentage(0L)
                            .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .discardedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .enableBackupWithholding(true)
                            .liveMode(true)
                            .object_("object")
                            .privacyOptOut(true)
                            .regulationO(true)
                            .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .build()
                    )
                    .businessDescription("business_description")
                    .businessDesignation(
                        LegalEntityCreateParams.BusinessDesignation.EXEMPT_FINANCIAL_INSTITUTION
                    )
                    .businessName("business_name")
                    .citizenshipCountry("citizenship_country")
                    .complianceDetails(JsonValue.from(mapOf<String, Any>()))
                    .connectionId("connection_id")
                    .countryOfIncorporation("US")
                    .dateFormed(LocalDate.parse("2019-12-27"))
                    .dateOfBirth(LocalDate.parse("2019-12-27"))
                    .addDocument(
                        LegalEntityCreateParams.Document.builder()
                            .documentType(
                                LegalEntityCreateParams.Document.DocumentType
                                    .AGENT_AUTHORIZATION_LETTER
                            )
                            .fileData("file_data")
                            .filename("filename")
                            .build()
                    )
                    .addDoingBusinessAsName("string")
                    .email("email")
                    .expectedActivityVolume(0L)
                    .externalId("external_id")
                    .firstName("first_name")
                    .addIdentification(
                        IdentificationCreateRequest.builder()
                            .idNumber("id_number")
                            .idType(IdentificationCreateRequest.IdType.AD_NRT)
                            .addDocument(
                                IdentificationCreateRequest.Document.builder()
                                    .documentType(
                                        IdentificationCreateRequest.Document.DocumentType
                                            .AGENT_AUTHORIZATION_LETTER
                                    )
                                    .fileData("file_data")
                                    .filename("filename")
                                    .build()
                            )
                            .expirationDate(LocalDate.parse("2019-12-27"))
                            .issuingCountry("issuing_country")
                            .issuingRegion("issuing_region")
                            .build()
                    )
                    .addIndustryClassification(
                        LegalEntityIndustryClassification.builder()
                            .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                            .addClassificationCode("string")
                            .classificationType(
                                LegalEntityIndustryClassification.ClassificationType.ANZSIC
                            )
                            .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .discardedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .liveMode(true)
                            .object_("object")
                            .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .build()
                    )
                    .intendedUse("intended_use")
                    .lastName("last_name")
                    .addLegalEntityAssociation(
                        LegalEntityAssociationInlineCreate.builder()
                            .addRelationshipType(
                                LegalEntityAssociationInlineCreate.RelationshipType
                                    .AUTHORIZED_SIGNER
                            )
                            .childLegalEntity(
                                ChildLegalEntityCreate.builder()
                                    .addAddress(
                                        LegalEntityAddressCreateRequest.builder()
                                            .country("country")
                                            .line1("line1")
                                            .locality("locality")
                                            .addAddressType(
                                                LegalEntityAddressCreateRequest.AddressType.BUSINESS
                                            )
                                            .line2("line2")
                                            .postalCode("postal_code")
                                            .primary(true)
                                            .region("region")
                                            .build()
                                    )
                                    .bankSettings(
                                        BankSettings.builder()
                                            .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                                            .backupWithholdingPercentage(0L)
                                            .createdAt(
                                                OffsetDateTime.parse("2019-12-27T18:11:19.117Z")
                                            )
                                            .discardedAt(
                                                OffsetDateTime.parse("2019-12-27T18:11:19.117Z")
                                            )
                                            .enableBackupWithholding(true)
                                            .liveMode(true)
                                            .object_("object")
                                            .privacyOptOut(true)
                                            .regulationO(true)
                                            .updatedAt(
                                                OffsetDateTime.parse("2019-12-27T18:11:19.117Z")
                                            )
                                            .build()
                                    )
                                    .businessDescription("business_description")
                                    .businessDesignation(
                                        ChildLegalEntityCreate.BusinessDesignation
                                            .EXEMPT_FINANCIAL_INSTITUTION
                                    )
                                    .businessName("business_name")
                                    .citizenshipCountry("citizenship_country")
                                    .complianceDetails(JsonValue.from(mapOf<String, Any>()))
                                    .connectionId("connection_id")
                                    .countryOfIncorporation("US")
                                    .dateFormed(LocalDate.parse("2019-12-27"))
                                    .dateOfBirth(LocalDate.parse("2019-12-27"))
                                    .addDocument(
                                        ChildLegalEntityCreate.Document.builder()
                                            .documentType(
                                                ChildLegalEntityCreate.Document.DocumentType
                                                    .AGENT_AUTHORIZATION_LETTER
                                            )
                                            .fileData("file_data")
                                            .filename("filename")
                                            .build()
                                    )
                                    .addDoingBusinessAsName("string")
                                    .email("email")
                                    .expectedActivityVolume(0L)
                                    .externalId("external_id")
                                    .firstName("first_name")
                                    .addIdentification(
                                        IdentificationCreateRequest.builder()
                                            .idNumber("id_number")
                                            .idType(IdentificationCreateRequest.IdType.AD_NRT)
                                            .addDocument(
                                                IdentificationCreateRequest.Document.builder()
                                                    .documentType(
                                                        IdentificationCreateRequest.Document
                                                            .DocumentType
                                                            .AGENT_AUTHORIZATION_LETTER
                                                    )
                                                    .fileData("file_data")
                                                    .filename("filename")
                                                    .build()
                                            )
                                            .expirationDate(LocalDate.parse("2019-12-27"))
                                            .issuingCountry("issuing_country")
                                            .issuingRegion("issuing_region")
                                            .build()
                                    )
                                    .addIndustryClassification(
                                        LegalEntityIndustryClassification.builder()
                                            .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                                            .addClassificationCode("string")
                                            .classificationType(
                                                LegalEntityIndustryClassification.ClassificationType
                                                    .ANZSIC
                                            )
                                            .createdAt(
                                                OffsetDateTime.parse("2019-12-27T18:11:19.117Z")
                                            )
                                            .discardedAt(
                                                OffsetDateTime.parse("2019-12-27T18:11:19.117Z")
                                            )
                                            .liveMode(true)
                                            .object_("object")
                                            .updatedAt(
                                                OffsetDateTime.parse("2019-12-27T18:11:19.117Z")
                                            )
                                            .build()
                                    )
                                    .intendedUse("intended_use")
                                    .lastName("last_name")
                                    .legalEntityAssociations(listOf())
                                    .legalEntityType(
                                        ChildLegalEntityCreate.LegalEntityType.BUSINESS
                                    )
                                    .legalStructure(
                                        ChildLegalEntityCreate.LegalStructure.CORPORATION
                                    )
                                    .listedExchange("listed_exchange")
                                    .metadata(
                                        ChildLegalEntityCreate.Metadata.builder()
                                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                                            .putAdditionalProperty("key", JsonValue.from("value"))
                                            .putAdditionalProperty(
                                                "modern",
                                                JsonValue.from("treasury"),
                                            )
                                            .build()
                                    )
                                    .middleName("middle_name")
                                    .addOperatingJurisdiction("US")
                                    .addOperatingJurisdiction("CA")
                                    .addPhoneNumber(
                                        ChildLegalEntityCreate.PhoneNumber.builder()
                                            .phoneNumber("phone_number")
                                            .build()
                                    )
                                    .politicallyExposedPerson(true)
                                    .preferredName("preferred_name")
                                    .prefix("prefix")
                                    .addPrimarySocialMediaSite("string")
                                    .addRegulator(
                                        ChildLegalEntityCreate.LegalEntityRegulator.builder()
                                            .jurisdiction("jurisdiction")
                                            .name("name")
                                            .registrationNumber("registration_number")
                                            .build()
                                    )
                                    .riskRating(ChildLegalEntityCreate.RiskRating.LOW)
                                    .serviceProviderLegalEntityId(
                                        "182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e"
                                    )
                                    .suffix("suffix")
                                    .termsOfUse(
                                        ChildLegalEntityCreate.TermsOfUse.builder()
                                            .acceptedAt(
                                                OffsetDateTime.parse("2019-12-27T18:11:19.117Z")
                                            )
                                            .ipAddress("ip_address")
                                            .build()
                                    )
                                    .thirdPartyVerification(
                                        ThirdPartyVerification.builder()
                                            .outcome(ThirdPartyVerification.Outcome.PASSED)
                                            .vendor(ThirdPartyVerification.Vendor.PERSONA)
                                            .vendorVerificationId("vendor_verification_id")
                                            .verificationCategory(
                                                ThirdPartyVerification.VerificationCategory
                                                    .LEGAL_NAME
                                            )
                                            .verificationMethod("verification_method")
                                            .verificationTime(
                                                OffsetDateTime.parse("2019-12-27T18:11:19.117Z")
                                            )
                                            .comment("comment")
                                            .build()
                                    )
                                    .addThirdPartyVerification(
                                        ThirdPartyVerification.builder()
                                            .outcome(ThirdPartyVerification.Outcome.PASSED)
                                            .vendor(ThirdPartyVerification.Vendor.PERSONA)
                                            .vendorVerificationId("vendor_verification_id")
                                            .verificationCategory(
                                                ThirdPartyVerification.VerificationCategory
                                                    .LEGAL_NAME
                                            )
                                            .verificationMethod("verification_method")
                                            .verificationTime(
                                                OffsetDateTime.parse("2019-12-27T18:11:19.117Z")
                                            )
                                            .comment("comment")
                                            .build()
                                    )
                                    .tickerSymbol("ticker_symbol")
                                    .wealthAndEmploymentDetails(
                                        WealthAndEmploymentDetails.builder()
                                            .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                                            .annualIncome(0L)
                                            .createdAt(
                                                OffsetDateTime.parse("2019-12-27T18:11:19.117Z")
                                            )
                                            .discardedAt(
                                                OffsetDateTime.parse("2019-12-27T18:11:19.117Z")
                                            )
                                            .employerCountry("employer_country")
                                            .employerName("employer_name")
                                            .employerState("employer_state")
                                            .employmentStatus(
                                                WealthAndEmploymentDetails.EmploymentStatus.EMPLOYED
                                            )
                                            .incomeCountry("income_country")
                                            .incomeSource(
                                                WealthAndEmploymentDetails.IncomeSource
                                                    .FAMILY_SUPPORT
                                            )
                                            .incomeState("income_state")
                                            .industry(
                                                WealthAndEmploymentDetails.Industry.ACCOUNTING
                                            )
                                            .liveMode(true)
                                            .object_("object")
                                            .occupation(
                                                WealthAndEmploymentDetails.Occupation.CONSULTING
                                            )
                                            .sourceOfFunds(
                                                WealthAndEmploymentDetails.SourceOfFunds.ALIMONY
                                            )
                                            .updatedAt(
                                                OffsetDateTime.parse("2019-12-27T18:11:19.117Z")
                                            )
                                            .wealthSource(
                                                WealthAndEmploymentDetails.WealthSource
                                                    .BUSINESS_SALE
                                            )
                                            .build()
                                    )
                                    .website("website")
                                    .build()
                            )
                            .childLegalEntityId("child_legal_entity_id")
                            .ownershipPercentage(0L)
                            .title("title")
                            .build()
                    )
                    .legalStructure(LegalEntityCreateParams.LegalStructure.CORPORATION)
                    .listedExchange("listed_exchange")
                    .metadata(
                        LegalEntityCreateParams.Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .putAdditionalProperty("key", JsonValue.from("value"))
                            .putAdditionalProperty("modern", JsonValue.from("treasury"))
                            .build()
                    )
                    .middleName("middle_name")
                    .addOperatingJurisdiction("US")
                    .addOperatingJurisdiction("CA")
                    .addPhoneNumber(
                        LegalEntityCreateParams.PhoneNumber.builder()
                            .phoneNumber("phone_number")
                            .build()
                    )
                    .politicallyExposedPerson(true)
                    .preferredName("preferred_name")
                    .prefix("prefix")
                    .addPrimarySocialMediaSite("string")
                    .addRegulator(
                        LegalEntityCreateParams.LegalEntityRegulator.builder()
                            .jurisdiction("jurisdiction")
                            .name("name")
                            .registrationNumber("registration_number")
                            .build()
                    )
                    .riskRating(LegalEntityCreateParams.RiskRating.LOW)
                    .serviceProviderLegalEntityId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .status(LegalEntityCreateParams.Status.DRAFT)
                    .suffix("suffix")
                    .termsOfUse(
                        LegalEntityCreateParams.TermsOfUse.builder()
                            .acceptedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .ipAddress("ip_address")
                            .build()
                    )
                    .thirdPartyVerification(
                        ThirdPartyVerification.builder()
                            .outcome(ThirdPartyVerification.Outcome.PASSED)
                            .vendor(ThirdPartyVerification.Vendor.PERSONA)
                            .vendorVerificationId("vendor_verification_id")
                            .verificationCategory(
                                ThirdPartyVerification.VerificationCategory.LEGAL_NAME
                            )
                            .verificationMethod("verification_method")
                            .verificationTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .comment("comment")
                            .build()
                    )
                    .addThirdPartyVerification(
                        ThirdPartyVerification.builder()
                            .outcome(ThirdPartyVerification.Outcome.PASSED)
                            .vendor(ThirdPartyVerification.Vendor.PERSONA)
                            .vendorVerificationId("vendor_verification_id")
                            .verificationCategory(
                                ThirdPartyVerification.VerificationCategory.LEGAL_NAME
                            )
                            .verificationMethod("verification_method")
                            .verificationTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .comment("comment")
                            .build()
                    )
                    .tickerSymbol("ticker_symbol")
                    .wealthAndEmploymentDetails(
                        WealthAndEmploymentDetails.builder()
                            .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                            .annualIncome(0L)
                            .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .discardedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .employerCountry("employer_country")
                            .employerName("employer_name")
                            .employerState("employer_state")
                            .employmentStatus(WealthAndEmploymentDetails.EmploymentStatus.EMPLOYED)
                            .incomeCountry("income_country")
                            .incomeSource(WealthAndEmploymentDetails.IncomeSource.FAMILY_SUPPORT)
                            .incomeState("income_state")
                            .industry(WealthAndEmploymentDetails.Industry.ACCOUNTING)
                            .liveMode(true)
                            .object_("object")
                            .occupation(WealthAndEmploymentDetails.Occupation.CONSULTING)
                            .sourceOfFunds(WealthAndEmploymentDetails.SourceOfFunds.ALIMONY)
                            .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .wealthSource(WealthAndEmploymentDetails.WealthSource.BUSINESS_SALE)
                            .build()
                    )
                    .website("website")
                    .build()
            )

        legalEntity.validate()
    }

    @Disabled("Mock server doesn't generate valid example responses for recursive schemas")
    @Test
    suspend fun retrieve() {
        val client =
            ModernTreasuryOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .organizationId("my-organization-ID")
                .build()
        val legalEntityServiceAsync = client.legalEntities()

        val legalEntity = legalEntityServiceAsync.retrieve("id")

        legalEntity.validate()
    }

    @Disabled("Mock server doesn't generate valid example responses for recursive schemas")
    @Test
    suspend fun update() {
        val client =
            ModernTreasuryOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .organizationId("my-organization-ID")
                .build()
        val legalEntityServiceAsync = client.legalEntities()

        val legalEntity =
            legalEntityServiceAsync.update(
                LegalEntityUpdateParams.builder()
                    .id("id")
                    .addAddress(
                        LegalEntityAddressCreateRequest.builder()
                            .country("country")
                            .line1("line1")
                            .locality("locality")
                            .addAddressType(LegalEntityAddressCreateRequest.AddressType.BUSINESS)
                            .line2("line2")
                            .postalCode("postal_code")
                            .primary(true)
                            .region("region")
                            .build()
                    )
                    .bankSettings(
                        BankSettings.builder()
                            .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                            .backupWithholdingPercentage(0L)
                            .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .discardedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .enableBackupWithholding(true)
                            .liveMode(true)
                            .object_("object")
                            .privacyOptOut(true)
                            .regulationO(true)
                            .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .build()
                    )
                    .businessDescription("business_description")
                    .businessDesignation(
                        LegalEntityUpdateParams.BusinessDesignation.EXEMPT_FINANCIAL_INSTITUTION
                    )
                    .businessName("business_name")
                    .citizenshipCountry("citizenship_country")
                    .countryOfIncorporation("US")
                    .dateFormed(LocalDate.parse("2019-12-27"))
                    .dateOfBirth(LocalDate.parse("2019-12-27"))
                    .addDoingBusinessAsName("string")
                    .email("email")
                    .expectedActivityVolume(0L)
                    .externalId("external_id")
                    .firstName("first_name")
                    .addIdentification(
                        IdentificationCreateRequest.builder()
                            .idNumber("id_number")
                            .idType(IdentificationCreateRequest.IdType.AD_NRT)
                            .addDocument(
                                IdentificationCreateRequest.Document.builder()
                                    .documentType(
                                        IdentificationCreateRequest.Document.DocumentType
                                            .AGENT_AUTHORIZATION_LETTER
                                    )
                                    .fileData("file_data")
                                    .filename("filename")
                                    .build()
                            )
                            .expirationDate(LocalDate.parse("2019-12-27"))
                            .issuingCountry("issuing_country")
                            .issuingRegion("issuing_region")
                            .build()
                    )
                    .addIndustryClassification(
                        LegalEntityIndustryClassification.builder()
                            .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                            .addClassificationCode("string")
                            .classificationType(
                                LegalEntityIndustryClassification.ClassificationType.ANZSIC
                            )
                            .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .discardedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .liveMode(true)
                            .object_("object")
                            .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .build()
                    )
                    .intendedUse("intended_use")
                    .lastName("last_name")
                    .legalStructure(LegalEntityUpdateParams.LegalStructure.CORPORATION)
                    .listedExchange("listed_exchange")
                    .metadata(
                        LegalEntityUpdateParams.Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .putAdditionalProperty("key", JsonValue.from("value"))
                            .putAdditionalProperty("modern", JsonValue.from("treasury"))
                            .build()
                    )
                    .middleName("middle_name")
                    .addOperatingJurisdiction("US")
                    .addOperatingJurisdiction("CA")
                    .addPhoneNumber(
                        LegalEntityUpdateParams.PhoneNumber.builder()
                            .phoneNumber("phone_number")
                            .build()
                    )
                    .politicallyExposedPerson(true)
                    .preferredName("preferred_name")
                    .prefix("prefix")
                    .addPrimarySocialMediaSite("string")
                    .addRegulator(
                        LegalEntityUpdateParams.LegalEntityRegulator.builder()
                            .jurisdiction("jurisdiction")
                            .name("name")
                            .registrationNumber("registration_number")
                            .build()
                    )
                    .riskRating(LegalEntityUpdateParams.RiskRating.LOW)
                    .serviceProviderLegalEntityId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .status(LegalEntityUpdateParams.Status.PENDING)
                    .suffix("suffix")
                    .termsOfUse(
                        LegalEntityUpdateParams.TermsOfUse.builder()
                            .acceptedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .ipAddress("ip_address")
                            .build()
                    )
                    .thirdPartyVerification(
                        ThirdPartyVerification.builder()
                            .outcome(ThirdPartyVerification.Outcome.PASSED)
                            .vendor(ThirdPartyVerification.Vendor.PERSONA)
                            .vendorVerificationId("vendor_verification_id")
                            .verificationCategory(
                                ThirdPartyVerification.VerificationCategory.LEGAL_NAME
                            )
                            .verificationMethod("verification_method")
                            .verificationTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .comment("comment")
                            .build()
                    )
                    .addThirdPartyVerification(
                        ThirdPartyVerification.builder()
                            .outcome(ThirdPartyVerification.Outcome.PASSED)
                            .vendor(ThirdPartyVerification.Vendor.PERSONA)
                            .vendorVerificationId("vendor_verification_id")
                            .verificationCategory(
                                ThirdPartyVerification.VerificationCategory.LEGAL_NAME
                            )
                            .verificationMethod("verification_method")
                            .verificationTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .comment("comment")
                            .build()
                    )
                    .tickerSymbol("ticker_symbol")
                    .wealthAndEmploymentDetails(
                        WealthAndEmploymentDetails.builder()
                            .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                            .annualIncome(0L)
                            .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .discardedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .employerCountry("employer_country")
                            .employerName("employer_name")
                            .employerState("employer_state")
                            .employmentStatus(WealthAndEmploymentDetails.EmploymentStatus.EMPLOYED)
                            .incomeCountry("income_country")
                            .incomeSource(WealthAndEmploymentDetails.IncomeSource.FAMILY_SUPPORT)
                            .incomeState("income_state")
                            .industry(WealthAndEmploymentDetails.Industry.ACCOUNTING)
                            .liveMode(true)
                            .object_("object")
                            .occupation(WealthAndEmploymentDetails.Occupation.CONSULTING)
                            .sourceOfFunds(WealthAndEmploymentDetails.SourceOfFunds.ALIMONY)
                            .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .wealthSource(WealthAndEmploymentDetails.WealthSource.BUSINESS_SALE)
                            .build()
                    )
                    .website("website")
                    .build()
            )

        legalEntity.validate()
    }

    @Disabled("Mock server doesn't generate valid example responses for recursive schemas")
    @Test
    suspend fun list() {
        val client =
            ModernTreasuryOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .organizationId("my-organization-ID")
                .build()
        val legalEntityServiceAsync = client.legalEntities()

        val page = legalEntityServiceAsync.list()

        page.items().forEach { it.validate() }
    }

    @Disabled("Mock server doesn't generate valid example responses for recursive schemas")
    @Test
    suspend fun updateStatus() {
        val client =
            ModernTreasuryOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .organizationId("my-organization-ID")
                .build()
        val legalEntityServiceAsync = client.legalEntities()

        val legalEntity =
            legalEntityServiceAsync.updateStatus(
                LegalEntityUpdateStatusParams.builder()
                    .id("id")
                    .status(LegalEntityUpdateStatusParams.Status.ACTIVE)
                    .build()
            )

        legalEntity.validate()
    }
}
