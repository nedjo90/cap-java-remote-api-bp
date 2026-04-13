```mermaid
classDiagram
  namespace API_BUSINESS_PARTNER {
    class `API_BUSINESS_PARTNER.A_AddressEmailAddress`["A_AddressEmailAddress"]
    class `API_BUSINESS_PARTNER.A_AddressFaxNumber`["A_AddressFaxNumber"]
    class `API_BUSINESS_PARTNER.A_AddressHomePageURL`["A_AddressHomePageURL"]
    class `API_BUSINESS_PARTNER.A_AddressPhoneNumber`["A_AddressPhoneNumber"]
    class `API_BUSINESS_PARTNER.A_BPAddrDepdntIntlLocNumber`["A_BPAddrDepdntIntlLocNumber"]
    class `API_BUSINESS_PARTNER.A_BPAddressIndependentEmail`["A_BPAddressIndependentEmail"]
    class `API_BUSINESS_PARTNER.A_BPAddressIndependentFax`["A_BPAddressIndependentFax"]
    class `API_BUSINESS_PARTNER.A_BPAddressIndependentMobile`["A_BPAddressIndependentMobile"]
    class `API_BUSINESS_PARTNER.A_BPAddressIndependentPhone`["A_BPAddressIndependentPhone"]
    class `API_BUSINESS_PARTNER.A_BPAddressIndependentWebsite`["A_BPAddressIndependentWebsite"]
    class `API_BUSINESS_PARTNER.A_BPContactPersonEmlAddr`["A_BPContactPersonEmlAddr"]
    class `API_BUSINESS_PARTNER.A_BPContactPersonFaxNmbr`["A_BPContactPersonFaxNmbr"]
    class `API_BUSINESS_PARTNER.A_BPContactPersonMblNmbr`["A_BPContactPersonMblNmbr"]
    class `API_BUSINESS_PARTNER.A_BPContactPersonTelNmbr`["A_BPContactPersonTelNmbr"]
    class `API_BUSINESS_PARTNER.A_BPContactPersonWbsteURL`["A_BPContactPersonWbsteURL"]
    class `API_BUSINESS_PARTNER.A_BPContactToAddress`["A_BPContactToAddress"]
    class `API_BUSINESS_PARTNER.A_BPContactToFuncAndDept`["A_BPContactToFuncAndDept"]
    class `API_BUSINESS_PARTNER.A_BPCreditWorthiness`["A_BPCreditWorthiness"]
    class `API_BUSINESS_PARTNER.A_BPDataController`["A_BPDataController"]
    class `API_BUSINESS_PARTNER.A_BPEmployment`["A_BPEmployment"]
    class `API_BUSINESS_PARTNER.A_BPFinancialServicesExtn`["A_BPFinancialServicesExtn"]
    class `API_BUSINESS_PARTNER.A_BPFinancialServicesReporting`["A_BPFinancialServicesReporting"]
    class `API_BUSINESS_PARTNER.A_BPFiscalYearInformation`["A_BPFiscalYearInformation"]
    class `API_BUSINESS_PARTNER.A_BPIntlAddressVersion`["A_BPIntlAddressVersion"]
    class `API_BUSINESS_PARTNER.A_BPRelationship`["A_BPRelationship"]
    class `API_BUSINESS_PARTNER.A_BuPaAddressUsage`["A_BuPaAddressUsage"]
    class `API_BUSINESS_PARTNER.A_BuPaIdentification`["A_BuPaIdentification"]
    class `API_BUSINESS_PARTNER.A_BuPaIndustry`["A_BuPaIndustry"]
    class `API_BUSINESS_PARTNER.A_BusinessPartner`["A_BusinessPartner"]
    class `API_BUSINESS_PARTNER.A_BusinessPartnerAddress`["A_BusinessPartnerAddress"]
    class `API_BUSINESS_PARTNER.A_BusinessPartnerAlias`["A_BusinessPartnerAlias"]
    class `API_BUSINESS_PARTNER.A_BusinessPartnerBank`["A_BusinessPartnerBank"]
    class `API_BUSINESS_PARTNER.A_BusinessPartnerContact`["A_BusinessPartnerContact"]
    class `API_BUSINESS_PARTNER.A_BusinessPartnerIsBank`["A_BusinessPartnerIsBank"]
    class `API_BUSINESS_PARTNER.A_BusinessPartnerPaymentCard`["A_BusinessPartnerPaymentCard"]
    class `API_BUSINESS_PARTNER.A_BusinessPartnerRating`["A_BusinessPartnerRating"]
    class `API_BUSINESS_PARTNER.A_BusinessPartnerRole`["A_BusinessPartnerRole"]
    class `API_BUSINESS_PARTNER.A_BusinessPartnerTaxNumber`["A_BusinessPartnerTaxNumber"]
    class `API_BUSINESS_PARTNER.A_BusPartAddrDepdntTaxNmbr`["A_BusPartAddrDepdntTaxNmbr"]
    class `API_BUSINESS_PARTNER.A_CustAddrDepdntExtIdentifier`["A_CustAddrDepdntExtIdentifier"]
    class `API_BUSINESS_PARTNER.A_CustAddrDepdntInformation`["A_CustAddrDepdntInformation"]
    class `API_BUSINESS_PARTNER.A_Customer`["A_Customer"]
    class `API_BUSINESS_PARTNER.A_CustomerCompany`["A_CustomerCompany"]
    class `API_BUSINESS_PARTNER.A_CustomerCompanyText`["A_CustomerCompanyText"]
    class `API_BUSINESS_PARTNER.A_CustomerDunning`["A_CustomerDunning"]
    class `API_BUSINESS_PARTNER.A_CustomerSalesArea`["A_CustomerSalesArea"]
    class `API_BUSINESS_PARTNER.A_CustomerSalesAreaTax`["A_CustomerSalesAreaTax"]
    class `API_BUSINESS_PARTNER.A_CustomerSalesAreaText`["A_CustomerSalesAreaText"]
    class `API_BUSINESS_PARTNER.A_CustomerTaxGrouping`["A_CustomerTaxGrouping"]
    class `API_BUSINESS_PARTNER.A_CustomerText`["A_CustomerText"]
    class `API_BUSINESS_PARTNER.A_CustomerUnloadingPoint`["A_CustomerUnloadingPoint"]
    class `API_BUSINESS_PARTNER.A_CustomerWithHoldingTax`["A_CustomerWithHoldingTax"]
    class `API_BUSINESS_PARTNER.A_CustSalesPartnerFunc`["A_CustSalesPartnerFunc"]
    class `API_BUSINESS_PARTNER.A_CustSlsAreaAddrDepdntInfo`["A_CustSlsAreaAddrDepdntInfo"]
    class `API_BUSINESS_PARTNER.A_CustSlsAreaAddrDepdntTaxInfo`["A_CustSlsAreaAddrDepdntTaxInfo"]
    class `API_BUSINESS_PARTNER.A_CustUnldgPtAddrDepdntInfo`["A_CustUnldgPtAddrDepdntInfo"]
    class `API_BUSINESS_PARTNER.A_Supplier`["A_Supplier"]
    class `API_BUSINESS_PARTNER.A_SupplierCompany`["A_SupplierCompany"]
    class `API_BUSINESS_PARTNER.A_SupplierCompanyText`["A_SupplierCompanyText"]
    class `API_BUSINESS_PARTNER.A_SupplierDunning`["A_SupplierDunning"]
    class `API_BUSINESS_PARTNER.A_SupplierPartnerFunc`["A_SupplierPartnerFunc"]
    class `API_BUSINESS_PARTNER.A_SupplierPurchasingOrg`["A_SupplierPurchasingOrg"]
    class `API_BUSINESS_PARTNER.A_SupplierPurchasingOrgText`["A_SupplierPurchasingOrgText"]
    class `API_BUSINESS_PARTNER.A_SupplierText`["A_SupplierText"]
    class `API_BUSINESS_PARTNER.A_SupplierWithHoldingTax`["A_SupplierWithHoldingTax"]
  }

  `API_BUSINESS_PARTNER.A_BPContactToAddress` --> "*" `API_BUSINESS_PARTNER.A_BPContactPersonEmlAddr`
  `API_BUSINESS_PARTNER.A_BPContactToAddress` --> "*" `API_BUSINESS_PARTNER.A_BPContactPersonFaxNmbr`
  `API_BUSINESS_PARTNER.A_BPContactToAddress` --> "*" `API_BUSINESS_PARTNER.A_BPContactPersonMblNmbr`
  `API_BUSINESS_PARTNER.A_BPContactToAddress` --> "*" `API_BUSINESS_PARTNER.A_BPContactPersonTelNmbr`
  `API_BUSINESS_PARTNER.A_BPContactToAddress` --> "*" `API_BUSINESS_PARTNER.A_BPContactPersonWbsteURL`
  `API_BUSINESS_PARTNER.A_BPContactToAddress` --> "*" `API_BUSINESS_PARTNER.A_AddressEmailAddress`
  `API_BUSINESS_PARTNER.A_BPContactToAddress` --> "*" `API_BUSINESS_PARTNER.A_AddressFaxNumber`
  `API_BUSINESS_PARTNER.A_BPContactToAddress` --> "*" `API_BUSINESS_PARTNER.A_AddressPhoneNumber`
  `API_BUSINESS_PARTNER.A_BPContactToAddress` --> "*" `API_BUSINESS_PARTNER.A_AddressPhoneNumber`
  `API_BUSINESS_PARTNER.A_BPContactToAddress` --> "*" `API_BUSINESS_PARTNER.A_AddressHomePageURL`
  `API_BUSINESS_PARTNER.A_BusinessPartner` --> "*" `API_BUSINESS_PARTNER.A_BPAddressIndependentEmail`
  `API_BUSINESS_PARTNER.A_BusinessPartner` --> "*" `API_BUSINESS_PARTNER.A_BPAddressIndependentFax`
  `API_BUSINESS_PARTNER.A_BusinessPartner` --> "*" `API_BUSINESS_PARTNER.A_BPAddressIndependentMobile`
  `API_BUSINESS_PARTNER.A_BusinessPartner` --> "*" `API_BUSINESS_PARTNER.A_BPAddressIndependentPhone`
  `API_BUSINESS_PARTNER.A_BusinessPartner` --> "*" `API_BUSINESS_PARTNER.A_BPAddressIndependentWebsite`
  `API_BUSINESS_PARTNER.A_BusinessPartner` -->  `API_BUSINESS_PARTNER.A_BPCreditWorthiness`
  `API_BUSINESS_PARTNER.A_BusinessPartner` --> "*" `API_BUSINESS_PARTNER.A_BPDataController`
  `API_BUSINESS_PARTNER.A_BusinessPartner` --> "*" `API_BUSINESS_PARTNER.A_BPEmployment`
  `API_BUSINESS_PARTNER.A_BusinessPartner` -->  `API_BUSINESS_PARTNER.A_BPFinancialServicesReporting`
  `API_BUSINESS_PARTNER.A_BusinessPartner` --> "*" `API_BUSINESS_PARTNER.A_BPFiscalYearInformation`
  `API_BUSINESS_PARTNER.A_BusinessPartner` --> "*" `API_BUSINESS_PARTNER.A_BPRelationship`
  `API_BUSINESS_PARTNER.A_BusinessPartner` --> "*" `API_BUSINESS_PARTNER.A_BuPaIdentification`
  `API_BUSINESS_PARTNER.A_BusinessPartner` --> "*" `API_BUSINESS_PARTNER.A_BuPaIndustry`
  `API_BUSINESS_PARTNER.A_BusinessPartner` -->  `API_BUSINESS_PARTNER.A_BPFinancialServicesExtn`
  `API_BUSINESS_PARTNER.A_BusinessPartner` --> "*" `API_BUSINESS_PARTNER.A_BusinessPartnerAddress`
  `API_BUSINESS_PARTNER.A_BusinessPartner` --> "*" `API_BUSINESS_PARTNER.A_BusinessPartnerAlias`
  `API_BUSINESS_PARTNER.A_BusinessPartner` --> "*" `API_BUSINESS_PARTNER.A_BusinessPartnerBank`
  `API_BUSINESS_PARTNER.A_BusinessPartner` --> "*" `API_BUSINESS_PARTNER.A_BusinessPartnerContact`
  `API_BUSINESS_PARTNER.A_BusinessPartner` -->  `API_BUSINESS_PARTNER.A_BusinessPartnerIsBank`
  `API_BUSINESS_PARTNER.A_BusinessPartner` --> "*" `API_BUSINESS_PARTNER.A_BusinessPartnerRating`
  `API_BUSINESS_PARTNER.A_BusinessPartner` --> "*" `API_BUSINESS_PARTNER.A_BusinessPartnerRole`
  `API_BUSINESS_PARTNER.A_BusinessPartner` --> "*" `API_BUSINESS_PARTNER.A_BusinessPartnerTaxNumber`
  `API_BUSINESS_PARTNER.A_BusinessPartner` --> "*" `API_BUSINESS_PARTNER.A_BusPartAddrDepdntTaxNmbr`
  `API_BUSINESS_PARTNER.A_BusinessPartner` -->  `API_BUSINESS_PARTNER.A_Customer`
  `API_BUSINESS_PARTNER.A_BusinessPartner` --> "*" `API_BUSINESS_PARTNER.A_BusinessPartnerPaymentCard`
  `API_BUSINESS_PARTNER.A_BusinessPartner` -->  `API_BUSINESS_PARTNER.A_Supplier`
  `API_BUSINESS_PARTNER.A_BusinessPartnerAddress` --> "*" `API_BUSINESS_PARTNER.A_BuPaAddressUsage`
  `API_BUSINESS_PARTNER.A_BusinessPartnerAddress` -->  `API_BUSINESS_PARTNER.A_BPAddrDepdntIntlLocNumber`
  `API_BUSINESS_PARTNER.A_BusinessPartnerAddress` --> "*" `API_BUSINESS_PARTNER.A_BPIntlAddressVersion`
  `API_BUSINESS_PARTNER.A_BusinessPartnerAddress` --> "*" `API_BUSINESS_PARTNER.A_AddressEmailAddress`
  `API_BUSINESS_PARTNER.A_BusinessPartnerAddress` --> "*" `API_BUSINESS_PARTNER.A_AddressFaxNumber`
  `API_BUSINESS_PARTNER.A_BusinessPartnerAddress` --> "*" `API_BUSINESS_PARTNER.A_AddressPhoneNumber`
  `API_BUSINESS_PARTNER.A_BusinessPartnerAddress` --> "*" `API_BUSINESS_PARTNER.A_AddressPhoneNumber`
  `API_BUSINESS_PARTNER.A_BusinessPartnerAddress` --> "*" `API_BUSINESS_PARTNER.A_AddressHomePageURL`
  `API_BUSINESS_PARTNER.A_BusinessPartnerContact` --> "*" `API_BUSINESS_PARTNER.A_BPContactToAddress`
  `API_BUSINESS_PARTNER.A_BusinessPartnerContact` -->  `API_BUSINESS_PARTNER.A_BPContactToFuncAndDept`
  `API_BUSINESS_PARTNER.A_Customer` --> "*" `API_BUSINESS_PARTNER.A_CustAddrDepdntExtIdentifier`
  `API_BUSINESS_PARTNER.A_Customer` --> "*" `API_BUSINESS_PARTNER.A_CustAddrDepdntInformation`
  `API_BUSINESS_PARTNER.A_Customer` --> "*" `API_BUSINESS_PARTNER.A_CustomerCompany`
  `API_BUSINESS_PARTNER.A_Customer` --> "*" `API_BUSINESS_PARTNER.A_CustomerSalesArea`
  `API_BUSINESS_PARTNER.A_Customer` --> "*" `API_BUSINESS_PARTNER.A_CustomerTaxGrouping`
  `API_BUSINESS_PARTNER.A_Customer` --> "*" `API_BUSINESS_PARTNER.A_CustomerText`
  `API_BUSINESS_PARTNER.A_Customer` --> "*" `API_BUSINESS_PARTNER.A_CustomerUnloadingPoint`
  `API_BUSINESS_PARTNER.A_Customer` --> "*" `API_BUSINESS_PARTNER.A_CustUnldgPtAddrDepdntInfo`
  `API_BUSINESS_PARTNER.A_CustomerCompany` --> "*" `API_BUSINESS_PARTNER.A_CustomerCompanyText`
  `API_BUSINESS_PARTNER.A_CustomerCompany` --> "*" `API_BUSINESS_PARTNER.A_CustomerDunning`
  `API_BUSINESS_PARTNER.A_CustomerCompany` --> "*" `API_BUSINESS_PARTNER.A_CustomerWithHoldingTax`
  `API_BUSINESS_PARTNER.A_CustomerSalesArea` --> "*" `API_BUSINESS_PARTNER.A_CustSalesPartnerFunc`
  `API_BUSINESS_PARTNER.A_CustomerSalesArea` --> "*" `API_BUSINESS_PARTNER.A_CustomerSalesAreaTax`
  `API_BUSINESS_PARTNER.A_CustomerSalesArea` --> "*" `API_BUSINESS_PARTNER.A_CustomerSalesAreaText`
  `API_BUSINESS_PARTNER.A_CustomerSalesArea` --> "*" `API_BUSINESS_PARTNER.A_CustSlsAreaAddrDepdntInfo`
  `API_BUSINESS_PARTNER.A_CustomerSalesAreaTax` --> "*" `API_BUSINESS_PARTNER.A_CustSlsAreaAddrDepdntTaxInfo`
  `API_BUSINESS_PARTNER.A_Supplier` --> "*" `API_BUSINESS_PARTNER.A_SupplierCompany`
  `API_BUSINESS_PARTNER.A_Supplier` --> "*" `API_BUSINESS_PARTNER.A_SupplierPurchasingOrg`
  `API_BUSINESS_PARTNER.A_Supplier` --> "*" `API_BUSINESS_PARTNER.A_SupplierText`
  `API_BUSINESS_PARTNER.A_SupplierCompany` --> "*" `API_BUSINESS_PARTNER.A_SupplierCompanyText`
  `API_BUSINESS_PARTNER.A_SupplierCompany` -->  `API_BUSINESS_PARTNER.A_Supplier`
  `API_BUSINESS_PARTNER.A_SupplierCompany` --> "*" `API_BUSINESS_PARTNER.A_SupplierDunning`
  `API_BUSINESS_PARTNER.A_SupplierCompany` --> "*" `API_BUSINESS_PARTNER.A_SupplierWithHoldingTax`
  `API_BUSINESS_PARTNER.A_SupplierPurchasingOrg` --> "*" `API_BUSINESS_PARTNER.A_SupplierPartnerFunc`
  `API_BUSINESS_PARTNER.A_SupplierPurchasingOrg` --> "*" `API_BUSINESS_PARTNER.A_SupplierPurchasingOrgText`
```
