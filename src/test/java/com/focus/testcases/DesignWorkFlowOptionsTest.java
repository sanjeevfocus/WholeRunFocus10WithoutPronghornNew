package com.focus.testcases;

import java.awt.AWTException;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.focus.Pages.DesignWorkFLowOptionsPage;
import com.focus.base.BaseEngine;

public class DesignWorkFlowOptionsTest extends BaseEngine 
{

	static DesignWorkFLowOptionsPage dp;

	@Test(priority=10)	 
	 public void checkLogin() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException
	 {
		dp=new DesignWorkFLowOptionsPage(getDriver());
		 Assert.assertEquals(dp.checkLogin(), true);
	 }
	
	//@Test(priority=11)
	public void checkRestoreAutomationCompany() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException
	 {
		dp=new DesignWorkFLowOptionsPage(getDriver());
		 Assert.assertEquals(dp.checkRestoreAutomationCompany(), true);
	 }
	
	
	@Test(enabled=false)
	public  static void checkLoginAndRestoreOptionsCompanyAndLogin() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkLoginAndRestoreOptionsCompanyAndLogin(),true);
	}
	
	@Test(priority=11)
	public  static void checkBackup() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());	
		Assert.assertEquals(dp.checkBackup(),true);
	}
	/*
	@Test(priority=22)
	public void checkTransactionAuthorizationPurchasesOrderDocumentKeepUnpostedSelectingLinkBaseAndLink() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException
	 {
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkTransactionAuthorizationPurchasesOrderDocumentKeepUnpostedSelectingLinkBaseAndLink(),true);
	 }
	
	@Test(priority=23)
	public void checkSavingPurchasesOrdersVoucher1WithDiffrentItem() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException
	 {
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkSavingPurchasesOrdersVoucher1WithDiffrentItem(),true);
	 }
	
	@Test(priority=24)
	public void checkSavingPurchasesOrdersVoucher2WithDiffrentItem() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException
	 {
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkSavingPurchasesOrdersVoucher2WithDiffrentItem(),true);
	 }
	
	@Test(priority=25)
	public void checkLogoutAndLoginWithUserTransactionAuthorizationWithKeepUnpostedLinkBaseOptions() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException
	 {
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkLogoutAndLoginWithUserTransactionAuthorizationWithKeepUnpostedLinkBaseOptions(),true);
	 }
	
	@Test(priority=26)
	public void checkApproveThePurchasesOrderVoucher2() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException
	 {
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkApproveThePurchasesOrderVoucher2(),true);
	 }
	
	@Test(priority=27)
	public void checkLogoutAndLoginWithSUWithDiffrentItem() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException
	 {
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkLogoutAndLogin(),true);
	 }
	
	@Test(priority=28)
	public void checkEditAuthorizedDocumnentAndConvertLinkDocumentAndSaveTheLinkdocumentforDiffertentItmes() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException
	 {
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkEditAuthorizedDocumnentAndConvertLinkDocumentAndSaveTheLinkdocumentforDiffertentItmes(),true);
	 }
	
	@Test(priority=29)
	public void checkEraseAllTransactionsLogoutAndLogin() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException
	 {
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkEraseAllTransactionsLogoutAndLogin(),true);
	 }
	
	
	
	@Test(priority=30)
	public void checkSavingPurchasesOrdersVoucher1WithSameItem() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException
	 {
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkSavingPurchasesOrdersVoucher1WithSameItem(),true);
	 }
	
	@Test(priority=31)
	public void checkSavingPurchasesOrdersVoucher2WithSameItem() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException
	 {
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkSavingPurchasesOrdersVoucher2WithSameItem(),true);
	 }
	
	@Test(priority=32)
	public void checkLogoutAndLoginWithUserTransactionAuthorizationWithKeepUnpostedLinkBaseOptions1() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException
	 {
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkLogoutAndLoginWithUserTransactionAuthorizationWithKeepUnpostedLinkBaseOptions(),true);
	 }
	
	@Test(priority=33)
	public void checkApproveThePurchasesOrderVoucher2ForSameItemsScenario() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException
	 {
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkApproveThePurchasesOrderVoucher2ForSameItemsScenario(),true);
	 }
	
	@Test(priority=34)
	public void checkLogoutAndLoginWithSU1ForSameItemsScenario() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException
	 {
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkLogoutAndLogin(),true);
	 }
	
	@Test(priority=35)
	public void checkEditAuthorizedDocumnentAndConvertLinkDocumentAndSaveTheLinkdocumentForSameItemsScenario() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException
	 {
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkEditAuthorizedDocumnentAndConvertLinkDocumentAndSaveTheLinkdocumentForSameItemsScenario(),true);
	 }
	
	@Test(priority=36)
	public void checkDeleteTransactionAuthorizationForPODocument() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException
	 {
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkDeleteTransactionAuthorizationForPODocument(),true);
	 }
	*/
	
	@Test(priority=20) 
	public void enableCannotExceedTheBaseValueOptionInBothFlowOneBaseTwoLinkDocs() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.enableCannotExceedTheBaseValueOptionInBothFlowOneBaseTwoLinkDocs(),true);
	}
	
	
	@Test(priority=21) 
	public void SaveBaseDocumentPOVoucher() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.SaveBaseDocumentPOVoucher(),true);
	}
	
	@Test(priority=22) 
	public void SaveLinkDocumentPurchaseVoucherNAndSuspendTheDocument() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.SaveLinkDocumentPurchaseVoucherNAndSuspendTheDocument(),true);
	}
	
	@Test(priority=23) 
	public void SaveLinkDocumentPurchasesVoucherVat() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.SaveLinkDocumentPurchasesVoucherVat(),true);
	}
	
	@Test(priority=24) 
	public void tryToReSaveLinkDocumentPurchaseVoucherN() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.tryToReSaveLinkDocumentPurchaseVoucherN(),true);
	}
	
	@Test(priority=25)
	public void checkEraseAllTransactions() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkEraseAllTransactionsAfterIntialCheck(),true);
	}
	
	@Test(priority=26) 
	public void SaveBaseDocumentPOVoucherForPartialScenario() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.SaveBaseDocumentPOVoucherForPartialScenario(),true);
	}
	
	@Test(priority=27) 
	public void SaveLinkDocumentPurchaseVoucherNWithPartialQty() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.SaveLinkDocumentPurchaseVoucherNWithPartialQty(),true);
	}
	
	@Test(priority=28) 
	public void SaveLinkDocumentPurchasesVoucherVatWithRemainingQty() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.SaveLinkDocumentPurchasesVoucherVatWithRemainingQty(),true);
	}
	
	@Test(priority=29) 
	public void suspendLInkDocumentPurchasesVoucherVat() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.suspendLInkDocumentPurchasesVoucherVat(),true);
	}
	
	@Test(priority=30) 
	public void suspendLInkDocumentPurchasesVoucherN() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.suspendLInkDocumentPurchasesVoucherN(),true);
	}
	
	@Test(priority=31) 
	public void deleteBaseDocumentPurchaseOrederVoucher() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.deleteBaseDocumentPurchaseOrederVoucher(),true);
	}
	
	@Test(priority=32) 
	public void checkLInkDocumentPurchasesVoucherNLsalesOrdercolumn() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkLInkDocumentPurchasesVoucherNLsalesOrdercolumn(),true);
	}
	
	@Test(priority=33) 
	public void checkLInkDocumentPurchasesVoucherVatLsalesOrdercolumn() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkLInkDocumentPurchasesVoucherVatLsalesOrdercolumn(),true);
	}
	
	@Test(priority=34)
	public void checkEraseAllTransactions1() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkEraseAllTransactionsAfterIntialCheck(),true);
	}
	
	@Test(priority=35) 
	public void selectLinkFieldAsVendorAccountInWorkflow() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.selectLinkFieldAsVendorAccountInWorkflow(),true);
	}
	
	
	@Test(priority=36) 
	public void SaveBaseDocumentPOVoucherWithVendorA() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.SaveBaseDocumentPOVoucherWithVendorA(),true);
	}
	
	@Test(priority=37) 
	public void SaveLinkDocumentPurchaseVoucherNWithVendorAAndSuspendTheDocument() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.SaveLinkDocumentPurchaseVoucherNWithVendorAAndSuspendTheDocument(),true);
	}
	
	@Test(priority=38) //doubt
	public void checkReSaveBaseDocumentPOVoucherWithVendorB() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkReSaveBaseDocumentPOVoucherWithVendorB(),true);
	}
	
	
	
	@Test(priority=39) 
	public void SaveBaseDocumentPOVoucherWithBackDatedDate() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.SaveBaseDocumentPOVoucherWithBackDatedDate(),true);
	}
	
	@Test(priority=40) 
	public void saveLinkDocumentWithBackDatedDateAndSuspendTheDocument() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.saveLinkDocumentWithBackDatedDateAndSuspendTheDocument(),true);
	}
	
	@Test(priority=41) 
	public void checkChangeTransactionDateInBaseDocumentPOVoucher() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkChangeTransactionDateInBaseDocumentPOVoucher(),true);
	}
	
	
	@Test(priority=42) 
	public void disableCannotExceedTheBaseValueOptionInBothFlowOneBaseTwoLinkDocs() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.disableCannotExceedTheBaseValueOptionInBothFlowOneBaseTwoLinkDocs(),true);
	}
	
	
	@Test(priority=43)
	public void checkEraseAllTransactions2() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkEraseAllTransactionsAfterIntialCheck(),true);
	}
	
	@Test(priority=44)
	public void SaveBaseDocumentPOVoucher1ForCopyDocumentScenario() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.SaveBaseDocumentPOVoucher1ForCopyDocumentScenario(),true);
	}
	
	@Test(priority=45)
	public void SaveBaseDocumentPOVoucher2ForCopyDocumentScenario() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.SaveBaseDocumentPOVoucher2ForCopyDocumentScenario(),true);
	}
	
	@Test(priority=46)
	public void editPO2VoucherAndCopyThePO1AndSaveTheVoucher() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.editPO2VoucherAndCopyThePO1AndSaveTheVoucher(),true);
	}
	
	@Test(priority=47)
	public void tryToSaveLinkDocumentUsingBaseDoumentDoc2EntryScreenCopydocumentScenario() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.tryToSaveLinkDocumentUsingBaseDoumentDoc2EntryScreenCopydocumentScenario(),true);
	}
	
	
	@Test(priority=48)
	public void tryToSaveLinkDocumentUsingControlLOptionandValidateLinkValues() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.tryToSaveLinkDocumentUsingControlLOptionandValidateLinkValues(),true);
	}
	
	@Test(priority=49)
	public void tryToSaveLinkDocumentUsingPendingViewTabForCopydocumentScenario() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.tryToSaveLinkDocumentUsingPendingViewTabForCopydocumentScenario(),true);
	}
	
	@Test(priority=50)
	public void checkEraseAllTransactions3() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkEraseAllTransactionsAfterIntialCheck(),true);
	}
	
	
	
	@Test(priority = 51)
	public void checkTransactionAuthorizationPVVATDocumentEnableKeepUnpostedFinancialAccountingLinkBaseInventoryAndLinksOptions()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(
				dp.checkTransactionAuthorizationPVVATDocumentEnableKeepUnpostedFinancialAccountingLinkBaseInventoryAndLinksOptions(),
				true);
	}
	
	@Test(priority = 52)
	public void CheckSavePVVATVoucher()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.CheckSavePVVATVoucher(), true);
	}
	
	@Test(priority = 53)
	public void checkAuthorizationStatusInVoucherHomePageAndTryToConvertTheVoucher()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkAuthorizationStatusInVoucherHomePageAndTryToConvertTheVoucher(), true);
	}
	
	@Test(priority = 54)
	public void checkLogoutAndLoginWithUser2()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkLogoutAndLoginWithUser2(), true);
	}
	
	@Test(priority = 55)
	public void checkApproveTheVoucherUsingAlertsAndCovertVoucherFromBaseVoucherAndSaveTheLinkdocument()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkApproveTheVoucherUsingAlertsAndCovertVoucherFromBaseVoucherAndSaveTheLinkdocument(),
				true);
	}
	
	@Test(priority = 56)
	public void checkStockLedgerReportAndShouldDisplayAprovedData()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkStockLedgerReportAndShouldDisplayAprovedData(), true);
	}
	
	@Test(priority = 57)
	public void checkLedgerReportAndShouldDisplayAprovedData()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkLedgerReportAndShouldDisplayAprovedData(), true);
	}
	
	@Test(priority = 58)
	public void checkLogoutAndLoginWithSU()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkLogoutAndLoginWithSU(), true);
	}
	
	@Test(priority = 59)
	public void checkUpdatingTheCreatedUser()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkUpdatingTheCreatedUser(), true);
	}
	
	@Test(priority = 60)
	public void CheckSavePVVATVoucher2()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.CheckSavePVVATVoucher2(), true);
	}
	
	@Test(priority = 61)
	public void checkValidatingLinkdocumentHasPendingLink()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkValidatingLinkdocumentHasPendingLink(), true);
	}
	
	@Test(priority = 62)
	public void checkLogoutAndLoginWithUser3()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkLogoutAndLoginWithUser3(), true);
	}

	@Test(priority = 63)
	public void checkApproveTheVoucherUsingAlerts()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkApproveTheVoucherUsingAlerts(), true);
	}
	
	@Test(priority = 64)
	public void checkSavingLinkdocumentusingcontrL()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkSavingLinkdocumentusingcontrL(), true);
	}

	@Test(priority = 65)
	public void checkStockLedgerReportAndShouldDisplayAprovedData1()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkStockLedgerReportAndShouldDisplayAprovedData1(), true);
	}

	@Test(priority = 66)
	public void checkLedgerReportAndShouldDisplayAprovedData1()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkLedgerReportAndShouldDisplayAprovedData1(), true);
	}

	@Test(priority = 67)
	public void checkLogoutAndLoginWithSU1()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkLogoutAndLoginWithSU(), true);
	}
	
	
	
	@Test(priority = 69)
	public void checkCreateUserWithAllMandatoryFileds()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkCreateUserWithAllMandatoryFileds(), true);
	}

	//@Test(priority = 70)
	public void CheckReSavePVVATVoucher3()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.CheckReSavePVVATVoucher3(), true);
	}
	
	@Test(priority = 70)
	public void CheckSavePVVATVoucher3()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.CheckSavePVVATVoucher3(), true);
	}
	
	@Test(priority = 71)
	public void checkLogoutAndLoginWithUser4()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkLogoutAndLoginWithUser4(), true);
	}

	@Test(priority = 72)
	public void checkApproveTheVoucherUsingAlerts2()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkApproveTheVoucherUsingAlerts2(), true);
	}
	
	@Test(priority = 73)
	public void checkSavingLinkdocumentusingPendingView()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkSavingLinkdocumentusingPendingView(), true);
	}
	
	@Test(priority = 74)
	public void checkStockLedgerReportAndShouldDisplayAprovedData2()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkStockLedgerReportAndShouldDisplayAprovedData2(), true);
	}

	@Test(priority = 75)
	public void checkLedgerReportAndShouldDisplayAprovedData2()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkLedgerReportAndShouldDisplayAprovedData2(), true);
	}
	
	@Test(priority = 76)
	public void checkLogoutAndLoginWithSU2()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkLogoutAndLoginWithSU(), true);
	}
	
	
	@Test(priority = 78)
	public void checkTransactionAuthorizationPVVATDocumentChangeTheRole2ToUseralloptionsInUserselectionTab()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(
				dp.checkTransactionAuthorizationPVVATDocumentChangeTheRole2ToUseralloptionsInUserselectionTab(), true);
	}
	
	//@Test(priority = 79)
	public void CheckReSavePVVATVoucher4()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.CheckReSavePVVATVoucher4(), true);
	}
	
	@Test(priority = 79)
	public void CheckSavePVVATVoucher4()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.CheckSavePVVATVoucher4(), true);
	}
	
	@Test(priority = 80)
	public void checkLogoutAndLoginWithUserAlloptions()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkLogoutAndLoginWithUserAlloptions(), true);
	}

	@Test(priority = 81)
	public void checkApproveTheVoucherUsingAlerts3()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkApproveTheVoucherUsingAlerts3(), true);
	}
	
	@Test(priority = 82)
	public void checkSavingLinkdocumentusingPendingView1()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkSavingLinkdocumentusingPendingView1(), true);
	}
	
	@Test(priority = 83)
	public void checkStockLedgerReportAndShouldDisplayAprovedData3()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkStockLedgerReportAndShouldDisplayAprovedData3(), true);
	}

	@Test(priority = 84)
	public void checkLedgerReportAndShouldDisplayAprovedData3()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkLedgerReportAndShouldDisplayAprovedData3(), true);
	}
	
	@Test(priority = 85)
	public void checkLogoutAndLoginWithSU3()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkLogoutAndLoginWithSU3(), true);
	}
	
	@Test(priority = 100)
	public static void tryToSaveLinkDocumentWhenEnableDonotInputQuantityAndRateColumnsinbothScreens() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException,
			InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.tryToSaveLinkDocumentWhenEnableDonotInputQuantityAndRateColumnsinbothScreens(),	true);
	}
	
	
	@Test(priority = 101)
	public static void tryToSaveLinkDocumentWithAddingNewLineInExistingVoucherUsingCtrlL() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException,
			InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.tryToSaveLinkDocumentWithAddingNewLineInExistingVoucherUsingCtrlL(),	true);
	}	
	
	@Test(priority = 102)
	public static void checkDisableTransactionAuthorizationForPVVATDocument() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException,
			InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkDisableTransactionAuthorizationForPVVATDocument(),	true);
	}
	
	@Test(priority = 103)
	public static void checkGrossScenarioUnderLinkValueDropdown() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException,
			InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkGrossScenarioUnderLinkValueDropdown(),	true);
	}
	
	@Test(priority = 104)
	public static void checkNetScenarioUnderLinkValueDropdown() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException,
			InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkNetScenarioUnderLinkValueDropdown(),	true);
	}
	
	
	@Test(priority = 105)
	public static void OnEditingLinkDocumentWhenWeInsertTheRowAndLoadTheLinkAndSaveTheVoucher() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException,
			InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.OnEditingLinkDocumentWhenWeInsertTheRowAndLoadTheLinkAndSaveTheVoucher(),	true);
	}
	
	
	@Test(priority=201)
	public  static void checkSavingOpeningStockVoucher1WithBatchItem() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkSavingOpeningStockVoucher1WithBatchItem(),true);
	}
	
	@Test(priority=202)
	public  static void checkSavingShortageInStocksVoucher1() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkSavingShortageInStocksVoucher1(),true);
	}
	
	@Test(priority=203)
	public  static void checkExcessesInStocksVoucherBatchNosByConvertingPendingShortageInStocks() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkExcessesInStocksVoucherBatchNosByConvertingPendingShortageInStocks(),true);
	}
	
	@Test(priority=204)
	public  static void checkExcessesInStocksVoucherBatchNosByWorkFlow() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkExcessesInStocksVoucherBatchNosByWorkFlow(),true);
	}
	
	@Test(priority=205)
	public  static void checkEraseAllTransactionsAfterExcessesInStocks() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkEraseAllTransactionsAfterIntialCheck(),true);
	}
	
	
	
	@Test(priority=1002)
	public  static void checkInputingWorkflowNameAsPurchasesFlow() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkInputingWorkflowNameAsPurchasesFlow(),true);
	}
	
	@Test(priority=1003)
	public  static void checkLinkBetweenPurchaseOrderAndPVN() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkLinkBetweenPurchaseOrderAndPVN(),true);
	}
	
	@Test(priority=1004)
	public  static void CheckLinkValueDropDownOptions() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.CheckLinkValueDropDownOptions(),true);
	}
	
	@Test(priority=1005)
	public  static void checkSelectingQuantityinLinkValueOptionBetweenPurchaseOrderAndPvn() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkSelectingQuantityinLinkValueOptionBetweenPurchaseOrderAndPvn(),true);
	}
	
	@Test(priority=1006)
	public  static void checkSelectingItemOptionBetweenPurchaseOrderAndPvn() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkSelectingItemOptionBetweenPurchaseOrderAndPvn(),true);
	}
	
	@Test(priority=1007)
	public  static void checkMapOptionAndMappedFields() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkMapOptionAndMappedFields(),true);
	}
	
	@Test(priority=1008)
	public  static void checkSavingPurchaseOrders() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkSavingPurchaseOrders(),true);
	}
	
	@Test(priority=1009)
	public  static void checkPendingPurchaseOrdersPurchaseVoucherNHomePage() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkPendingPurchaseOrdersPurchaseVoucherNHomePage(),true);
	}
	
	@Test(priority=1010)
	public  static void checkPendingLinksThroughConvertOptionWithSelectingRow() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkPendingLinksThroughConvertOptionWithSelectingRow(),true);
	}
	
	@Test(priority=1011) 
	public  static void checkSavingPurchaseVoucherWithCovertOptionWithAllMandatoryFields() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkSavingPurchaseVoucherWithCovertOptionWithAllMandatoryFields(),true);
	}
	
	@Test(priority=1012)
	public  static void checkEraseAllTransactionsAfterIntialCheck() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkEraseAllTransactionsAfterIntialCheck(),true);
	}
	
	
	
	
	//@Test(priority=1013)
	@Test(enabled=false)
	public  static void checkUpdatingMapFieldsInBetweenPurchaseOrdersAndPvn() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkUpdatingMapFieldsInBetweenPurchaseOrdersAndPvn(),true);
	}
	
	@Test(priority=1014)
	public  static void checkSavingPurchaseOrdersAfterUpdatingMapFields() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkSavingPurchaseOrdersAfterUpdatingMapFields(),true);
	}
	
	@Test(priority=1015) 
	public  static void checkPendingLinksThroughConvertOptionAfterMapFieldsUpdating() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkPendingLinksThroughConvertOptionAfterMapFieldsUpdating(),true);
	}
	
	
	@Test(priority=1016)
	public  static void CheckSavingAndDeleteAllTransactions() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.CheckSavingAndDeleteAllTransactions(),true);
	}
	
	
	
	@Test(priority=1017)
	//@Test(enabled=false)
	public  static void checkRaiseLinkDocumentWhenBaseIsSavedOption() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkRaiseLinkDocumentWhenBaseIsSavedOption(),true);
	}
	
	
	
	@Test(priority=1018)
	public  static void checkAutoCLoseInDaysOption() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkAutoCLoseInDaysOption(),true);
	}
	
	
	
	@Test(priority=1019) // Quantity after Consolidating is not as expected.
	public  static void checkConsolidateOnDocumentWhenDisplayingInSelection() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkConsolidateOnDocumentWhenDisplayingInSelection(),true);
	}
	
	
	
	@Test(priority=1020) 
	public  static void checkCheckStockWhileLinkingOption() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkCheckStockWhileLinkingOption(),true);
	}
	
	
	@Test(priority=1021) 
	public  static void checkCannotExceedTheBaseValueOption() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkCannotExceedTheBaseValueOption(),true);
	}
	
	
	@Test(priority=1022)
	public  static void checkBaseDocumentCannotBeEditiedAfterItIsLinkedOption() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkBaseDocumentCannotBeEditiedAfterItIsLinkedOption(),true);
	}
	
	
	
	@Test(priority=1023)
	public  static void checkCloseLinkAfterDueDateElapses() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkCloseLinkAfterDueDateElapses(),true);
	}
	
	
	@Test(priority=1024)
	public  static void checkLinkIsMandatoryOption() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkLinkIsMandatoryOption(),true);
	}	
	
	@Test(priority=1025)
	public  static void checkDoNotClubWithCommonBaseOption() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkDoNotClubWithCommonBaseOption(),true);
	}	
	
	
	@Test(priority=1026)
	public  static void checkDoNotAllowSelectionIfLinksFieldsAreNotSelectedOption() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkDoNotAllowSelectionIfLinksFieldsAreNotSelectedOption(),true);
	}	
	
	
	
	@Test(priority=1027)
	public  static void checkAllowBackDatedLinkingOption() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkAllowBackDatedLinkingOption(),true);
	}
	
	
	//@Test(priority=1027)
	public void checkAllowBackDatedLinkingOptionWithFutureDate() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkAllowBackDatedLinkingOptionWithFutureDate(),true);
	}
	
	//@Test(priority=1027)
	public void checkAllowBackDatedLinkingOptionWithFutureDateBB() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkAllowBackDatedLinkingOptionWithFutureDateBB(),true);
	}
	
	//@Test(priority=1027)
	public void checkAllowBackDatedLinkingOptionWithFutureDateCC() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkAllowBackDatedLinkingOptionWithFutureDateCC(),true);
	}
	
	//@Test(priority=1027)
	public void checkAllowBackDatedLinkingOptionWithFutureDateZZ() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkAllowBackDatedLinkingOptionWithFutureDateZZ(),true);
	}
	
	
	
	//@Test(priority=1028)  //option is not available in focusx
	public  static void checkRecheckBeforeTheSavingIfLinkIsConsumedElseWhereOnTheNetWorkOption() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkRecheckBeforeTheSavingIfLinkIsConsumedElseWhereOnTheNetWorkOption(),true);
	}
	
	
	
	
	
	//@Test(priority=1029)
	public  static void checkUseThisLinkOnlyForLoadingOption() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkUseThisLinkOnlyForLoadingOption(),true);
	}
	

	
	
	
	@Test(priority=1030)
	public  static void checkLoadTheBaseDocumentDetailsAtTheTimeOfLinkingOption() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkLoadTheBaseDocumentDetailsAtTheTimeOfLinkingOption(),true);
	}
	
	
	
	
	@Test(priority=1031)  // pending in foucs X
	public  static void checkLinkIsOptionalIfTheDocumentIsLinkedToOtherBaseDocumentOption() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkLinkIsOptionalIfTheDocumentIsLinkedToOtherBaseDocumentOption(),true);
	}	
	
	@Test(priority=1032)
	public  static void checkRaiseLinkDocumentWhenBaseIsSaved() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkRaiseLinkDocumentWhenBaseIsSaved(),true);
	}
	
	
	
	@Test(priority=1033)
	public  static void checkLoadPendingDocumentsAndBasedOnFieldOption() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkLoadPendingDocumentsAndBasedOnFieldOption(),true);      
	}	
	
	
	@Test(priority=1034)  
	public  static void checkLoadPendingDocumentsAndBasedOnFieldOptionWithExtraField() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkLoadPendingDocumentsAndBasedOnFieldOptionWithExtraField(),true);
	}
	  
	
	
	@Test(priority=1035)
	public  static void CheckToleranceValueAndUseItemWiseToleranceWhenAvailableOption() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.CheckToleranceValueAndUseItemWiseToleranceWhenAvailableOption(),true);
	}
	
	
	
	
	// Customize Button is not working in FocusX
	
	@Test(priority=1036) // Customization Issue in Workflow. Hiding Suspend Column.
	public  static void checkCustomizeOptionAndHideThisColumnInControlPlusL() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkCustomizeOptionAndHideThisColumnInControlPlusL(),true);
	}
	
	@Test(priority=1037)
	public  static void checkCustomizeOptionAndAddingExtraFieldsInControlPlusL() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkCustomizeOptionAndAddingExtraFieldsInControlPlusL(),true);
	}
	
	
	@Test(priority=1038) // Customization Issue in Workflow. Hiding Suspend Column in Linewise.
	public  static void checkCustomizeOptionAndHideThisColumnInLineWise() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkCustomizeOptionAndHideThisColumnInLineWise(),true);
	}
	
	@Test(priority=1039) 
	public  static void checkCustomizeOptionAndAddingExtraFieldsInLineWise() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkCustomizeOptionAndAddingExtraFieldsInLineWise(),true);
	}
	
	
	@Test(priority=1040)
	public  static void checkRestoringForLinks() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkRestoreOfCompany11(),true);	
		
	}
	
	
	// Links  issue in Focus X 
	
	@Test(priority=1041)
	public  static void checkCloseLinkAndPartialOptionInPurchaseOrderHavingTwoLinkDocuments() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkCloseLinkAndPartialOptionInPurchaseOrderHavingTwoLinkDocuments(),true);
	}
	
	@Test(priority=1042)
	public  static void checkCloseLinkOptionOnPartialRowSelectionInPurchaseOrderHavingTwoLinkDocuments() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkCloseLinkOptionOnPartialRowSelectionInPurchaseOrderHavingTwoLinkDocuments(),true);
	}
	
	@Test(priority=1043) 
	public  static void checkDeletingPurchaseFlowAndSavingNewFlowWithOneBaseAndOneLinkDocument() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkDeletingPurchaseFlowAndSavingNewFlowWithOneBaseAndOneLinkDocument(),true);
	}
	
	@Test(priority=1044)
	public  static void checkCloseLinkAndPartialOptionInPurchaseOrderHavingOneLinkDocument() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkCloseLinkAndPartialOptionInPurchaseOrderHavingOneLinkDocument(),true);
	}
	
	@Test(priority=1045)
	public  static void checkCloseLinkOptionOnPartialRowSelectionInPurchaseOrderHavingOneLinkDocument() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkCloseLinkOptionOnPartialRowSelectionInPurchaseOrderHavingOneLinkDocument(),true);
	}
	
	
	
	
	@Test(priority=1046)
	public  static void checkRestoringForTransactionsForOrderManagement() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkRestoreOfCompany(),true);	
		
	}
		
	
	@Test(priority=1047)
	public void checkTransactionAuthorizationPurchasesOrderDocumentKeepUnpostedSelectingLinkBaseAndInventory() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException
	 {
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkTransactionAuthorizationPurchasesOrderDocumentKeepUnpostedSelectingLinkBaseAndInventory(),true);
	 }
	
	@Test(priority=1048)
	public void checkEditAndChangingConditonAsKeepUnpostedSelectingLinksAndInventory() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException
	 {
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkEditAndChangingConditonAsKeepUnpostedSelectingLinksAndInventory(),true);
	 }
	
	@Test(priority=1049)
	public void checkSavingPurchasesOrdersVoucher1WithKeepUnpostedLinkBaseOptions() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException
	 {
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkSavingPurchasesOrdersVoucher1WithKeepUnpostedLinkBaseOptions(),true);	
	 }
	
	@Test(priority=1050)
	public void checkValidatingLinkdocumentHasPendingLinks() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException
	 {
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkValidatingLinkdocumentHasPendingLinks(),true);
	 }
	
	@Test(priority=1051)
	public void checkLogoutAndLoginWithUserTransactionAuthorizationWithKeepUnpostedLinkBaseOptionsAfterSavingPurchsaesOrder() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException
	 {
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkLogoutAndLoginWithUserTransactionAuthorizationWithKeepUnpostedLinkBaseOptionsAfterSavingPurchsaesOrder(),true);
	 }
	
	@Test(priority=1052)
	public void checkPurchasesOrderAuthorizationStatusWithUserTransactionAuthorizationKeepUnpostedSelectingLinkBaseAndInventoryOption() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException
	 {
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkPurchasesOrderAuthorizationStatusWithUserTransactionAuthorizationKeepUnpostedSelectingLinkBaseAndInventoryOption(),true);
	 }
	
	@Test(priority=1053)
	public void checkLogoutAndLoginWithSUToCheckAuthorizationStatusWithKeepUnpostedSelectingLinkBaseAndInventoryOption() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException
	 {
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkLogoutAndLoginWithSUToCheckAuthorizationStatusWithKeepUnpostedSelectingLinkBaseAndInventoryOption(),true);
	 }
	
	
	@Test(priority=1054)
	public void checkValidatingLinkdocumentHasPendingLinksAfterAuthorizeBaseDocument() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException
	 {
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkValidatingLinkdocumentHasPendingLinksAfterAuthorizeBaseDocument(),true);
	 }
	
	@Test(priority=1055)
	public void checkLogoutAndLoginWithUserAllOptionsAuthorizationWithKeepUnpostedLinkBaseOptionsAfterSavingLlinkDocument() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException
	 {
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkLogoutAndLoginWithUserAllOptionsAuthorizationWithKeepUnpostedLinkBaseOptionsAfterSavingLlinkDocument(),true);
	 }
	
	
	@Test(priority=1056)
	public void checkAuthorizePurchaseVoucherNAndVerifyAuthorizationStatusWithUserTransactionAuthorizationKeepUnpostedSelectingLinkBaseAndInventoryOption() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException
	 {
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkAuthorizePurchaseVoucherNAndVerifyAuthorizationStatusWithUserTransactionAuthorizationKeepUnpostedSelectingLinkBaseAndInventoryOption(),true);
	 }
	
	@Test(priority=1057)
	public void tryToAuthorizePendingDocumentAndDeleteAuthorizedVoucherVerifyPendingDocumentIsShowingInPendingView() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException
	 {
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.tryToAuthorizePendingDocumentAndDeleteAuthorizedVoucherVerifyPendingDocumentIsShowingInPendingView(),true);
	 }
	
	@Test(priority=1058)
	public  static void checkRestoringForTransactionsForOrderManagement1() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkRestoreOfCompany(),true);
	}
	
	
	// Transactions For Order management
	//PO 1
	@Test(priority=1060)   
	public  static void checkSavingPurchaseOrderAndPurchaseVoucherNPartialConsumeCloseLink() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkSavingPurchaseOrderAndPurchaseVoucherNPartialConsumeCloseLink(),true);
	}
	
	
	//PO 2
	@Test(priority=1061)
	public  static void checkSavingPurchaseOrderAndPurchaseVoucherNRowWisePartialConsumeCloseLink() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkSavingPurchaseOrderAndPurchaseVoucherNRowWisePartialConsumeCloseLink(),true);
	}
	
	
	//PO 3
	@Test(priority=1062)
	public  static void checkSavingPurchaseOrderVoucherForCloseLinkAndEditingLinkOptionAndSlabChangeVoucherSave() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkSavingPurchaseOrderVoucherForCloseLinkAndEditingLinkOptionAndSlabChangeVoucherSave(),true);
	}
	
	
	@Test(priority=1063)
	public  static void checkAuthorizingPurchaseVoucher() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkAuthorizingPurchaseVoucher(),true);
	}
	
	
	// Order ManageMent Report
	
	@Test(priority=1064)
	public  static void checkListingOfDocumentsReport() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkListingOfDocumentsReport(),true);
	}
	
	
	
	@Test(priority=1065)
	public  static void checkListingOfDocumentsByDueDateReport() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkListingOfDocumentsByDueDateReport(),true);
	}
	

	@Test(priority=1066)
	public  static void checkAgeingOfPendingDocumentsReport() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkAgeingOfPendingDocumentsReport(),true);
	}
	
	
	@Test(priority=1067)
	public  static void checkAgeingOfPendingDocumentsByDueDateReport() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkAgeingOfPendingDocumentsByDueDateReport(),true);
	}
	
	@Test(priority=1068)
	public  static void checkLinkChainAnalysisReport() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkLinkChainAnalysisReport(),true);
	}
	
	@Test(priority=1069)
	public  static void checkPendingVoucherReport() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkPendingVoucherReport(),true);
	}
	
	
	
	@Test(priority=1070)
	public void checkValidatingAddingNewFieldInLinksCustomization() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkValidatingAddingNewFieldInLinksCustomization(),true);
	}
	
	
	@Test(priority=1071)
	public void checkValidatingExportFunctionalityInLinksCustomization() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkValidatingExportFunctionalityInLinksCustomization(),true);
	}
	
	
	@Test(priority=1072)
	public void checkValidatingImportFunctionalityInLinksCustomization() throws NullPointerException, IOException,
			InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkValidatingImportFunctionalityInLinksCustomization(), true);
	}
	
	@Test(priority = 1073)
	public void checkValidatingDeleteFunctionalityInLinksCustomization() throws NullPointerException, IOException,
			InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkValidatingDeleteFunctionalityInLinksCustomization(), true);
	}
	
	@Test(priority=1074)  
	public void checkFilterOptionsUnderPendingPurchaseOrderLink() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkFilterOptionsUnderPendingPurchaseOrderLink(),true);
	}	
	
	@Test(priority=1075) 
	public void checkCannotExceedTheBaseValueOptionForMultipleRowsWithSameItem() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkCannotExceedTheBaseValueOptionForMultipleRowsWithSameItem(),true);
	} 
	
	@Test(priority=1076) 
	public void checkCannotExceedTheBaseValueOptionForMultipleRowsWithDifferentItem() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkCannotExceedTheBaseValueOptionForMultipleRowsWithDifferentItem(),true);
	} 
	
	//@Test(priority=1077) 
	public void checkCannotExceedTheBaseValueOptionForMultipleRowsWithSameItem1() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkCannotExceedTheBaseValueOptionForMultipleRowsWithSameItem1(),true);
	} 
	
	
	//@Test(priority=1078) 
	public void checkCannotExceedTheBaseValueOptionOnEditing() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkCannotExceedTheBaseValueOptionOnEditing(),true);
	} 
	
	
	//@Test(priority=1079)
	public void checkBaseDocumentCannotBeEditedAndDeletedWhenOptionIsDisable() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkBaseDocumentCannotBeEditedAndDeletedWhenOptionIsDisable(),true);
	}
	
	
	@Test(priority = 1080)
	public static void disableBaseDocumentCannotBeEditedAfterItIsLinkedOption() throws NullPointerException,
			IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.disableBaseDocumentCannotBeEditedAfterItIsLinkedOption(), true);
	}
	
	@Test(priority = 1081)
	public static void SaveBaseDoumentWithMultipleItemsForBaseDocumentCannotBeEditedAfterItIsLinkedOptionDisable()
			throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException,
			InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.SaveBaseDoumentWithMultipleItemsForBaseDocumentCannotBeEditedAfterItIsLinkedOptionDisable(), true);
	}
	
	@Test(priority = 1082)
	public static void saveLinkDocumentForBaseDocumentCannotBeEditedAfterItIsLinkedOptionDisable()
			throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException,
			InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.saveLinkDocumentForBaseDocumentCannotBeEditedAfterItIsLinkedOptionDisable(), true);
	}
	
	@Test(priority = 1083)
	public static void trySaveBaseDocumentWithgreaterThanLinkVoucherDate() throws NullPointerException, IOException,
			InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.trySaveBaseDocumentWithgreaterThanLinkVoucherDate(), true);
	}
	
	@Test(priority = 1084)
	public static void increasingBaseDocumentQtyGreaterthanConsumedValueVerifyPendingQtyInLinkPopup()
			throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException,
			InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.increasingBaseDocumentQtyGreaterthanConsumedValueVerifyPendingQtyInLinkPopup(), true);
	}
	
	@Test(priority = 1085)
	public static void tryToSaveBaseDocumentWithLesserThanTheLinkValueRaisedQtyAndConsumeFullQtyInLinkDocument()
			throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException,
			InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.tryToSaveBaseDocumentWithLesserThanTheLinkValueRaisedQtyAndConsumeFullQtyInLinkDocument(), true);
	}
	
	@Test(priority = 1086)
	public static void onEditingAddingNewRowInBaseDocumentAndConsumepartialQtyInLinkDocument()
			throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException,
			InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.onEditingAddingNewRowInBaseDocumentAndConsumepartialQtyInLinkDocument(), true);
	}
	
	@Test(priority = 1087)
	public static void onEditingincreasingBaseDocumentQtyGreaterthanConsumedValueVerifyPendingQtyInLinkPopup()
			throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException,
			InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.onEditingincreasingBaseDocumentQtyGreaterthanConsumedValueVerifyPendingQtyInLinkPopup(),
				true);
	}
	
	@Test(priority = 1088)
	public static void EnableAutoCloseOptionScenario1() throws NullPointerException, IOException,
			InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.EnableAutoCloseOptionScenario1(), true);
	}
	
	@Test(priority=1089)
	public void checkListingOfDocumentsReportsAndCheckStatus() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkListingOfDocumentsReportsAndCheckStatus(),true);
	}
	
	
	
	//@Test(priority=2000)
	public  static void checkLogout() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkLogout(),true);
	} 
	
	

	// New Scenarios
	/*
	@Test(priority=1068)
	public  static void EnableLoadTheBaseDocumentDetailsAtTheTimeOfLinkingCloseLinkAfterTheDueDateOptionLinkIsMandatoryOptionDonotAllowSelectionAndAllowBackdatedLinkingOption() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.EnableLoadTheBaseDocumentDetailsAtTheTimeOfLinkingCloseLinkAfterTheDueDateOptionLinkIsMandatoryOptionDonotAllowSelectionAndAllowBackdatedLinkingOption(),true);
	}
	
	@Test(priority=1069)
	public  static void EnableDueDateOptionInBaseVoucher() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.EnableDueDateOptionInBaseVoucher(),true);
	}
	
	@Test(priority=1070)
	public  static void MapDueDateFieldInWorkflow() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.MapDueDateFieldInWorkflow(),true);
	}
	
	@Test(priority=1071)
	public static void SaveBaseDoumentWithMultipleItems() throws NullPointerException, IOException,
			InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.SaveBaseDoumentWithMultipleItems(), true);
	}

	@Test(priority=1072)
	public static void VerifyCloseLinkAfterDuedateElapsesBeforeAndAfterDate() throws NullPointerException, IOException,
			InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.VerifyCloseLinkAfterDuedateElapsesBeforeAndAfterDate(), true);
	}
	
	@Test(priority=1073)
	public static void VerifyDonotAllowSelectionIfLinksFieldsAreNotSelected() throws NullPointerException, IOException,
			InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.VerifyDonotAllowSelectionIfLinksFieldsAreNotSelected(), true);
	}
	
	@Test(priority=1074)
	public static void VerifyLinkIsMandatoryOption() throws NullPointerException, IOException,
			InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.VerifyLinkIsMandatoryOption(), true);
	}
	
	@Test(priority=1075)
	public static void VerifyAllowBackDatedLinkingOption() throws NullPointerException, IOException,
			InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.VerifyAllowBackDatedLinkingOption(), true);
	}
	
	@Test(priority = 1076)
	public static void EnableCannotExccedTheBaseValueOptionDonotClubWithCommaonBaseOptionAutoCloseIndaysLoadPendingDocumentbasedOnFieldToleranceOptionAndDisableRemainingOptions()
			throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException,
			InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.EnableCannotExccedTheBaseValueOptionDonotClubWithCommaonBaseOptionAutoCloseIndaysLoadPendingDocumentbasedOnFieldToleranceOptionAndDisableRemainingOptions(),
				true);
	}
	
	// PO 2
	@Test(priority=1077)
	public static void SaveBaseDoumentWithMultipleItemsVoucher2() throws NullPointerException, IOException,
			InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.SaveBaseDoumentWithMultipleItemsVoucher2(), true);
	}
	
	@Test(priority = 1078)   
	public static void VerifyAutoCloseOption() throws NullPointerException, IOException,
			InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.VerifyAutoCloseOption(), true);
	}
	
	@Test(priority = 1079)
	public static void ValidatingLoadPendingDocumentsBasedOnField() throws NullPointerException, IOException,
			InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.ValidatingLoadPendingDocumentsBasedOnField(), true);
	}	
	
	@Test(priority=1080)  // row1 (Item field) getting issue because of row1 showing disable mode
	public  static void ValidatingLoadPendingDocumentsBasedOnFieldOptionWithExtraField() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.ValidatingLoadPendingDocumentsBasedOnFieldOptionWithExtraField(),true);
	}
	
	// PO 3
	@Test(priority = 1081)
	public static void SaveBaseDoumentWithStockItem() throws NullPointerException, IOException,
			InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.SaveBaseDoumentWithStockItem(), true);
	}
	// PVN 2
	@Test(priority = 1082)
	public static void ValidatingTolrenceOptionWithAmtAndTolerenceWithPercentage() throws NullPointerException, IOException,
			InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.ValidatingTolrenceOptionWithAmtAndTolerenceWithPercentage(), true);
	}
	
	@Test(priority = 1083)
	public static void ValidatingDonotClubWithCommonBaseOption() throws NullPointerException, IOException,
			InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.ValidatingDonotClubWithCommonBaseOption(), true);
	}
	
	@Test(priority = 1084)
	public static void EnableItemWiseTolerenceCannotExceedBaseValueBaseDocumentCannotEditedwhenItIsLinkedAndDisableRemainingOptions()
			throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException,
			InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.EnableItemWiseTolerenceCannotExceedBaseValueBaseDocumentCannotEditedwhenItIsLinkedAndDisableRemainingOptions(),
				true);
	}
	
	@Test(priority = 1085)
	public static void SaveTheTolerenceValuesInItemMasterWithAmountAndWithPercentages() throws NullPointerException, IOException,
			InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.SaveTheTolerenceValuesInItemMasterWithAmountAndWithPercentages(), true);
	}
	// PO 4
	@Test(priority = 1086)
	public static void SaveBaseDoumentWith2StockItemsTocheckItemWiseTolerenceOption() throws NullPointerException,
			IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.SaveBaseDoumentWith2StockItemsTocheckItemWiseTolerenceOption(), true);
	}
	// PVVAT 1
	@Test(priority = 1087)
	public static void ValidatingItemWiseTolrenceOptionWithAmtAndTolerenceWithPercentage() throws NullPointerException, IOException,
			InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.ValidatingItemWiseTolrenceOptionWithAmtAndTolerenceWithPercentage(), true);
	}	
	
	// PVVAT 2
	@Test(priority = 1088)
	public static void ValidatingBaseDocumentCannotbeEditedAndDeletedAfterItIsLinked() throws NullPointerException, IOException,
			InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.ValidatingBaseDocumentCannotbeEditedAndDeletedAfterItIsLinked(), true);
	}
	
	@Test(priority = 1089)
	public static void ValidatingBaseDocumentCannotbeEditedAndDeletedAfterItIsLinked1() throws NullPointerException,
			IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.ValidatingBaseDocumentCannotbeEditedAndDeletedAfterItIsLinked1(), true);
	}
	
	@Test(priority = 1090)
	public static void EnableIConsolidateOnDocumentWhenDisplayingInSelectionUseThisLinkOnlyForLoadingAndDisableRemainingOptions()
			throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException,
			InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.EnableIConsolidateOnDocumentWhenDisplayingInSelectionUseThisLinkOnlyForLoadingAndDisableRemainingOptions(),
				true);
	}
	
	// PO 5
	@Test(priority = 1091)
	public static void SaveBaseDoumentWithMultipleItemsVoucherToCheckConsolidateOnDocumentWhenDisplayingInSelectionOption() throws NullPointerException,
			IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.SaveBaseDoumentWithMultipleItemsVoucherToCheckConsolidateOnDocumentWhenDisplayingInSelectionOption(), true);
	}
	
	// PVVAT 3
	@Test(priority = 1092)
	public static void ValidatingToCheckConsolidateOnDocumentWhenDisplayingInSelectionOption() throws NullPointerException,
			IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.ValidatingToCheckConsolidateOnDocumentWhenDisplayingInSelectionOption(), true);
	}
	
	// PVVAT 4
	@Test(priority = 1093)
	public static void ValidatingToCheckUseThisLinkOnlyForLoadingOption() throws NullPointerException,
			IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.ValidatingToCheckUseThisLinkOnlyForLoadingOption(), true);
	}
	// PVVAT 5
	@Test(priority = 1094)
	public static void ValidatingToCheckUseThisLinkOnlyForLoadingOptionWithOutOption() throws NullPointerException,
			IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.ValidatingToCheckUseThisLinkOnlyForLoadingOptionWithOutOption(), true);
	}
	
	
	@Test(priority = 1095)
	public static void verifyRaiseLinkDocumentWhenBaseIsSavedOption() throws NullPointerException,
			IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.verifyRaiseLinkDocumentWhenBaseIsSavedOption(), true);
	}	
	
	@Test(priority=1096)
	public  static void verifyLinkIsOptionalIfTheDocumentIsLinkedToAnotherBaseDocumentOptionAndSaveLinkDocWithoutLinks() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.verifyLinkIsOptionalIfTheDocumentIsLinkedToAnotherBaseDocumentOptionAndSaveLinkDocWithoutLinks(),true);
	}
	
	@Test(priority=1097) // Save Base Doc and try to save link doc(PVN) without links(Material Requisition) 
	public  static void verifyLinkIsOptionalIfTheDocumentIsLinkedToAnotherBaseDocumentOption() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.verifyLinkIsOptionalIfTheDocumentIsLinkedToAnotherBaseDocumentOption(),true);
	}
	
	@Test(priority=1098) // Save Material Requisition Doc and  save link doc (PVN) with links(Material Requisition) (need to Save)
	public  static void verifyLinkIsOptionalIfTheDocumentIsLinkedToAnotherBaseDocumentOption2() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.verifyLinkIsOptionalIfTheDocumentIsLinkedToAnotherBaseDocumentOption2(),true);
	}
	
	@Test(priority=1099) // Enable option  and  save link doc (PVN) with links(Purchase orders) (need to Save)
	public  static void EnableLinkIsOptionalIfTheDocumentIsLinkedToAnotherBaseDocumentOptionAndSavePVNWithLinkPurchaseorderVoucher() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.EnableLinkIsOptionalIfTheDocumentIsLinkedToAnotherBaseDocumentOptionAndSavePVNWithLinkPurchaseorderVoucher(),true);
	}
	
	@Test(priority=1100) // Save PO and Save Material Requisition and  save link doc (PVN) with two links(Purchase orders And Material Requisition) (need to Save)
	public  static void saveLinkDocumentWithTwoLinksPOAndMaterialRequisition() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.saveLinkDocumentWithTwoLinksPOAndMaterialRequisition(),true);
	}	
	
	@Test(priority=1101) 
	public void checkCannotExceedTheBaseValueOptionForMultipleRowsWithSameItemNewScenario() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkCannotExceedTheBaseValueOptionForMultipleRowsWithSameItemNewScenario(),true);
	} 
	
	@Test(priority=1102) 
	public void checkCannotExceedTheBaseValueOptionLinkDocumentSuspendScenario() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkCannotExceedTheBaseValueOptionLinkDocumentSuspendScenario(),true);
	} 
	
	@Test(priority=1103) // Customization Issue in Workflow. Hiding Suspend Column.
	public  static void VerifyCustomizeOptionAndHideThisColumnInControlPlusL() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.VerifyCustomizeOptionAndHideThisColumnInControlPlusL(),true);
	}
	
	@Test(priority=1104)
	public  static void VerifyCustomizeOptionAndAddingExtraFieldsInControlPlusL() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.VerifyCustomizeOptionAndAddingExtraFieldsInControlPlusL(),true);
	}	
	
	@Test(priority=1105) // Customization Issue in Workflow. Hiding Suspend Column in Linewise.
	public  static void VerifyCustomizeOptionAndHideThisColumnInLineWise() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.VerifyCustomizeOptionAndHideThisColumnInLineWise(),true);
	}
	
	@Test(priority=1106) 
	public  static void VerifyCustomizeOptionAndAddingExtraFieldsInLineWise() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.VerifyCustomizeOptionAndAddingExtraFieldsInLineWise(),true);
	}
	
	@Test(priority=1107) 
	public  static void checkSavingOpeningStockVoucherToCheckStockWhileLinkingOption() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkSavingOpeningStockVoucherToCheckStockWhileLinkingOption(),true);
	}	
	
	@Test(priority=1108) 
	public  static void checkEnableStopCheckNegativeStockAndDisableIntegrateInventoryWithAccounts() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkEnableStopCheckNegativeStockAndDisableIntegrateInventoryWithAccounts(),true);
	}	
	
	@Test(priority=1109) 
	public  static void checkSalesOrderInReservationTypeIsNone() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkSalesOrderInReservationTypeIsNone(),true);
	}	
	
	@Test(priority=1110) 
	public  static void checkSavingSalesOrderVoucher1ToCheckStockWhileLinkingOption() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkSavingSalesOrderVoucher1ToCheckStockWhileLinkingOption(),true);
	}	
		
	@Test(priority=1111) 
	public  static void checkSavingsavingSalesInvoiceVatVoucher1ToCheckStockWhileLinkingOption() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkSavingsavingSalesInvoiceVatVoucher1ToCheckStockWhileLinkingOption(),true);
	}
	
	@Test(priority=1112) 
	public  static void checkSavingSalesOrderVoucher2ToCheckStockWhileLinkingOption() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkSavingSalesOrderVoucher2ToCheckStockWhileLinkingOption(),true);
	}
	
	@Test(priority=1113) 
	public  static void checkSavingShortageInStockVoucher1ToCheckStockWhileLinkingOption() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkSavingShortageInStockVoucher1ToCheckStockWhileLinkingOption(),true);
	}
	
	@Test(priority=1114) 
	public  static void checkSavingsavingSalesInvoiceVatVoucher2ToCheckStockWhileLinkingOption() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkSavingsavingSalesInvoiceVatVoucher2ToCheckStockWhileLinkingOption(),true);
	}	
	
	@Test(priority=1115)
	public  static void VerifyCloseLinkAndPartialOptionInPurchaseOrderHavingTwoLinkDocuments() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.VerifyCloseLinkAndPartialOptionInPurchaseOrderHavingTwoLinkDocuments(),true);
	}
	
	@Test(priority=1116)
	public  static void VerifyCloseLinkOptionOnPartialRowSelectionInPurchaseOrderHavingTwoLinkDocuments() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.VerifyCloseLinkOptionOnPartialRowSelectionInPurchaseOrderHavingTwoLinkDocuments(),true);
	}
	
	
	@Test(priority=1117) 
	public  static void checkDeletingPurchaseFlowAndSavingNewFlowWithOneBaseAndOneLinkDocument1() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkDeletingPurchaseFlowAndSavingNewFlowWithOneBaseAndOneLinkDocument1(),true);
	}
	
	@Test(priority=1118)
	public  static void checkCloseLinkAndPartialOptionInPurchaseOrderHavingOneLinkDocument1() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkCloseLinkAndPartialOptionInPurchaseOrderHavingOneLinkDocument1(),true);
	}
	
	@Test(priority=1119)
	public  static void checkCloseLinkOptionOnPartialRowSelectionInPurchaseOrderHavingOneLinkDocument1() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkCloseLinkOptionOnPartialRowSelectionInPurchaseOrderHavingOneLinkDocument1(),true);
	}
	
	
	@Test(priority=1120)
	public  static void checkRestoringForTransactionsForOrderManagement1() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkRestoreOfCompany1(),true);
	}	
	
	
	// Reports vouchers
	@Test(priority=1121)   
	public  static void checkSavingPurchaseOrderAndPurchaseVoucherNPartialConsumeCloseLink1() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkSavingPurchaseOrderAndPurchaseVoucherNPartialConsumeCloseLink1(),true);
	}
	
	@Test(priority=1122)
	public  static void checkSavingPurchaseOrderAndPurchaseVoucherNRowWisePartialConsumeCloseLink1() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkSavingPurchaseOrderAndPurchaseVoucherNRowWisePartialConsumeCloseLink1(),true);
	}
	
	@Test(priority=1123)
	public  static void checkSavingPurchaseOrderVoucherForCloseLinkAndEditingLinkOptionAndSlabChangeVoucherSave1() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkSavingPurchaseOrderVoucherForCloseLinkAndEditingLinkOptionAndSlabChangeVoucherSave1(),true);
	}
	
	@Test(priority = 1124)
	public static void checkAuthorizingPurchaseVoucher1() throws NullPointerException, IOException,
			InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkAuthorizingPurchaseVoucher1(), true);
	}
	
	// Order ManageMent Report
	
	@Test(priority = 1125)
	public static void checkListingOfDocumentsReport1() throws NullPointerException, IOException, InterruptedException,
			EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkListingOfDocumentsReport1(), true);
	}
	
	@Test(priority=1126)
	public  static void checkListingOfDocumentsByDueDateReport1() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkListingOfDocumentsByDueDateReport1(),true);
	}
	
	@Test(priority=1127)
	public  static void checkAgeingOfPendingDocumentsReport1() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkAgeingOfPendingDocumentsReport1(),true);
	}
	
	
	@Test(priority=1128)
	public  static void checkAgeingOfPendingDocumentsByDueDateReport1() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkAgeingOfPendingDocumentsByDueDateReport1(),true);
	}
	
	@Test(priority=1129)
	public  static void checkLinkChainAnalysisReport1() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkLinkChainAnalysisReport1(),true);
	}
	
	@Test(priority=1130)
	public  static void checkPendingVoucherReport1() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkPendingVoucherReport1(),true);
	}
	
	@Test(priority=1131)
	public void checkValidatingAddingNewFieldInLinksCustomization1() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkValidatingAddingNewFieldInLinksCustomization1(),true);
	}	
	
	@Test(priority=1132)
	public void checkValidatingExportFunctionalityInLinksCustomization1() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkValidatingExportFunctionalityInLinksCustomization1(),true);
	}
	
	@Test(priority=1133)
	public void checkValidatingImportFunctionalityInLinksCustomization1() throws NullPointerException, IOException,
			InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkValidatingImportFunctionalityInLinksCustomization1(), true);
	}

	@Test(priority = 1134)
	public void checkValidatingDeleteFunctionalityInLinksCustomization1() throws NullPointerException, IOException,
			InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkValidatingDeleteFunctionalityInLinksCustomization1(), true);
	}
	
	@Test(priority=1135)  
	public void checkFilterOptionsUnderPendingPurchaseOrderLink1() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp=new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkFilterOptionsUnderPendingPurchaseOrderLink1(),true);
	}
	
	*/
	
	// Design Workflow Negative Scenarios
	
	// starting Scenario for Consolidate on document when displaying in selection
	
	@Test(priority = 2000)
	public static void EnableIConsolidateOnDocumentWhenDisplayingInSelectionAndDisableRemainingOptions()
			throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException,
			InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.EnableIConsolidateOnDocumentWhenDisplayingInSelectionAndDisableRemainingOptions(),true);
	}
	
	@Test(priority = 2001)
	public static void SaveBaseDoumentWithMultipleItemsForConsolidateOnDocumentWhenDisplayingInSelectionNegativeScenarios()
			throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException,
			InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.SaveBaseDoumentWithMultipleItemsForConsolidateOnDocumentWhenDisplayingInSelectionNegativeScenarios(),true);
	}
	
	@Test(priority = 2002)
	public static void CheckvalidatingConsolidateOnDocumentWhenDisplayingInSelectionNegativeScenarios()
			throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException,
			InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.CheckvalidatingConsolidateOnDocumentWhenDisplayingInSelectionNegativeScenarios(),true);
	}
	
	@Test(priority = 2003)
	public static void partialLinkCloseInBaseDocumentAndvalidatingInLinkDocument()
			throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException,
			InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.partialLinkCloseInBaseDocumentAndvalidatingInLinkDocument(),true);
	}
	
	@Test(priority = 2004)
	public static void deleteRow1InBaseDocumentAndvalidatingInLinkDocument()
			throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException,
			InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.deleteRow1InBaseDocumentAndvalidatingInLinkDocument(),true);
	}
	
	@Test(priority = 2005)
	public static void ValidatingToCheckConsolidateOnDocumentWhenDisplayingInSelectionOptionForPVVAT()
			throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException,
			InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.ValidatingToCheckConsolidateOnDocumentWhenDisplayingInSelectionOptionForPVVAT(),true);
	}
	
	// End Scenario for Consolidate on document when displaying in selection
	
	// starting Scenario for Cannot Exceed the base value option
	@Test(priority = 2006)
	public static void EnableICannotExceedTheBaseValueOptionAndDisableRemainingOptions()
			throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException,
			InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.EnableICannotExceedTheBaseValueOptionAndDisableRemainingOptions(),true);
	}	
	
	@Test(priority = 2007)
	public static void SaveBaseDoumentWith10PcsForCannotExceedTheBaseValueOptionNegativeScenarios()
			throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException,
			InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.SaveBaseDoumentWith10PcsForCannotExceedTheBaseValueOptionNegativeScenarios(),true);
	}
	
	@Test(priority = 2008)
	public static void tryToSaveLinkDocumentWith10DzsForCannotExceedTheBaseValueOptionNegativeScenarios()
			throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException,
			InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.tryToSaveLinkDocumentWith10DzsForCannotExceedTheBaseValueOptionNegativeScenarios(),true);
	}
	
	@Test(priority = 2009)
	public static void editAndSaveBaseDoumentWith10DzsForCannotExceedTheBaseValueOptionNegativeScenarios()
			throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException,
			InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.editAndSaveBaseDoumentWith10DzsForCannotExceedTheBaseValueOptionNegativeScenarios(),true);
	}
	
	@Test(priority = 2010)
	public static void saveLinkDocumentWith15PcsForCannotExceedTheBaseValueOptionNegativeScenarios()
			throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException,
			InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.saveLinkDocumentWith15PcsForCannotExceedTheBaseValueOptionNegativeScenarios(),true);
	}
	
	@Test(priority = 2011)
	public static void tryToSaveLinkDocumentWith15DzsForCannotExceedTheBaseValueOptionNegativeScenarios1()
			throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException,
			InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.tryToSaveLinkDocumentWith15DzsForCannotExceedTheBaseValueOptionNegativeScenarios1(),true);
	}
	
	//@Test(priority = 2012)
	public static void editBaseDoumentAndChangeUnitsDozsToPcsForCannotExceedTheBaseValueOptionNegativeScenarios()
			throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException,
			InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.editBaseDoumentAndChangeUnitsDozsToPcsForCannotExceedTheBaseValueOptionNegativeScenarios(),true);
	}
	
	//@Test(priority = 2013)
	public static void verifyLinkDocumentLinkPopUpQty() throws NullPointerException, IOException, InterruptedException,
			EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.verifyLinkDocumentLinkPopUpQty(), true);
	}
	
	// End Scenario for Cannot Exceed the base value option
	
	// starting Scenario for Base document cannot be edited after it is linked option
	@Test(priority = 2014)
	public static void EnableBaseDocumentCannotBeEditedAfterItIsLinkedOptionAndDisableRemainingOptions() throws NullPointerException,
			IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.EnableBaseDocumentCannotBeEditedAfterItIsLinkedOptionAndDisableRemainingOptions(), true);
	}
	
	@Test(priority = 2015)
	public static void SaveBaseDoumentWithMultipleItemsForBaseDocumentCannotBeEditedAfterItIsLinkedOptionForNegativeScenarios()
			throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException,
			InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.SaveBaseDoumentWithMultipleItemsForBaseDocumentCannotBeEditedAfterItIsLinkedOptionForNegativeScenarios(),true);
	}
	
	@Test(priority = 2016)
	public static void saveLinkDocumentForBaseDocumentCannotBeEditedAfterItIsLinkedOptionNegativeScenarios()
			throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException,
			InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.saveLinkDocumentForBaseDocumentCannotBeEditedAfterItIsLinkedOptionNegativeScenarios(),true);
	}
	
	@Test(priority = 2017)
	public static void tryToSuspendAndDeleteBaseDoument()
			throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException,
			InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.tryToSuspendAndDeleteBaseDoument(),true);
	}
	
	@Test(priority = 2018)
	public static void deleteLinkDocumentAndEditBaseDoument()
			throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException,
			InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.deleteLinkDocumentAndEditBaseDoument(),true);
	}
	
	@Test(priority = 2019)
	public static void tryToSuspendAndDeleteBaseDoument1()
			throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException,
			InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.tryToSuspendAndDeleteBaseDoument1(),true);
	}
	
	
	// End Scenario for Base document cannot be edited after it is linked option
	
	// starting Scenario for Close Link After The Due Date Option
	
	
	@Test(priority = 2020)
	public static void EnableCloseLinkAfterTheDueDateOptionAndDisableRemainingOptions() throws NullPointerException,
			IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.EnableCloseLinkAfterTheDueDateOptionAndDisableRemainingOptions(), true);
	}
	
	@Test(priority = 2021)
	public static void VerifyCloseLinkAfterDuedateElapsesBeforeAndAfterDateScenarios1() throws NullPointerException,
			IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.VerifyCloseLinkAfterDuedateElapsesBeforeAndAfterDateScenarios1(), true);
	}
	
	@Test(priority = 2022)
	public static void SaveBaseDoumentWithPastDate()
			throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException,InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.SaveBaseDoumentWithPastDate(), true);
	}
	
	@Test(priority = 2023)
	public static void VerifyLinkDocumnentIsVisible() throws NullPointerException, IOException, InterruptedException,
			EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.VerifyLinkDocumnentIsVisible(), true);
	}
	
	@Test(priority = 2024)
	public static void giveCreditDaysAs5InVendorAccount() throws NullPointerException,
			IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.giveCreditDaysAs5InVendorAccount(), true);
	}
	
	@Test(priority = 2025)
	public static void SaveBaseDoumentWithMultipleItemsForCloseLinkAfterDuedateElapsesOptionForNegativeScenarios() throws NullPointerException,
			IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.SaveBaseDoumentWithMultipleItemsForCloseLinkAfterDuedateElapsesOptionForNegativeScenarios(), true);
	}
	
	@Test(priority=2026)
	public static void VerifyCloseLinkAfterDuedateElapsesBeforeAndAfterDateNegativeScenarios() throws NullPointerException, IOException,
			InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.VerifyCloseLinkAfterDuedateElapsesBeforeAndAfterDateNegativeScenarios(), true);
	}
	
	// End Scenario for Close Link After The Due Date Option
	
	// starting Scenario for DoNotAllowSelectionIfLinksFieldsAreNotSelectedOption
	@Test(priority = 2030)
	public static void EnableDoNotAllowSelectionIfLinksFieldsAreNotSelectedOptionAndDisableRemainingOptions() throws NullPointerException,
			IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.EnableDoNotAllowSelectionIfLinksFieldsAreNotSelectedOptionAndDisableRemainingOptions(), true);
	}
	
	@Test(priority = 2031)
	public static void SaveBaseDoumentWithMultipleItemsForDoNotAllowSelectionIfLinksFieldsAreNotSelectedOptionForNegativeScenarios() throws NullPointerException,
			IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.SaveBaseDoumentWithMultipleItemsForDoNotAllowSelectionIfLinksFieldsAreNotSelectedOptionForNegativeScenarios(), true);
	}
	
	@Test(priority=2032)  // on warehouse this scenario not working
	public static void VerifyDoNotAllowSelectionIfLinksFieldsAreNotSelectedOptionNegativeScenarios() throws NullPointerException, IOException,
			InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.VerifyDoNotAllowSelectionIfLinksFieldsAreNotSelectedOptionNegativeScenarios(), true);
	}
	
	
	
	// end Scenario for DoNotAllowSelectionIfLinksFieldsAreNotSelectedOption
	
	// Starting Scenario for AutoCloseIndaysOption and LoadPendingDocumentBaseOnfield
	
	@Test(priority = 2033)
	public static void EnableAutoCloseIndaysOptionLoadPendingDocumentBaseOnfieldAndDisableRemainingOptions() throws NullPointerException,
			IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.EnableAutoCloseIndaysOptionLoadPendingDocumentBaseOnfieldAndDisableRemainingOptions(), true);
	}
	
	@Test(priority = 2034)
	public static void SaveBaseDoumentForAutoCloseIndaysOptionLoadPendingDocumentBaseOnfieldOptionForNegativeScenarios() throws NullPointerException,
			IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.SaveBaseDoumentForAutoCloseIndaysOptionLoadPendingDocumentBaseOnfieldOptionForNegativeScenarios(), true);
	}
	
	@Test(priority=2035)
	public static void VerifyAutoCloseIndaysOptionNegativeScenarios() throws NullPointerException, IOException,
			InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.VerifyAutoCloseIndaysOptionNegativeScenarios(), true);
	}
	
	@Test(priority=2036)
	public static void VerifyLoadPendingDocumentBaseOnfieldOptionNegativeScenarios() throws NullPointerException, IOException,
			InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.VerifyLoadPendingDocumentBaseOnfieldOptionNegativeScenarios(), true);
	}
	
	// end Scenario for AutoCloseIndaysOption and LoadPendingDocumentBaseOnfield
	
	
	// Starting Scenario for RaiseLinkDocumentWhenBaseIsSavedOption
	
	@Test(priority = 2037)
	public static void EnableRaiseLinkDocumentWhenBaseIsSavedOptionCannotExceedBaseValueOptionAndDisableRemainingOptions() throws NullPointerException,
			IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.EnableRaiseLinkDocumentWhenBaseIsSavedOptionCannotExceedBaseValueOptionAndDisableRemainingOptions(), true);
	}
	
	@Test(priority = 2038) //
	public static void verifyRaiseLinkDocumentWhenBaseIsSavedOptionForNegativeScenario() throws NullPointerException,
			IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.verifyRaiseLinkDocumentWhenBaseIsSavedOptionForNegativeScenario(), true);
	}
	
	@Test(priority = 2039)
	public static void verifyRaiseLinkDocumentWhenBaseIsSavedOptionForNegativeScenario2() throws NullPointerException,
			IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.verifyRaiseLinkDocumentWhenBaseIsSavedOptionForNegativeScenario2(), true);
	}
	
	// end Scenario for RaiseLinkDocumentWhenBaseIsSavedOption
	
	// Start Scenario for LoadTheBaseDocumentDetailsAtTheTimeOfLinking	
	
	@Test(priority = 2040)
	public static void createExtraFieldsInBaseDocument() throws NullPointerException,
			IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException
	{
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.createExtraFieldsInBaseDocument(), true);
	}
	
	@Test(priority = 2041)
	public static void createExtraFieldsInLinkDocument() throws NullPointerException,
			IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException
	{
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.createExtraFieldsInLinkDocument(), true);
	}
	
	@Test(priority = 2042)
	public static void EnableLoadTheBaseDocumentDetailsAtTheTimeOfLinkingAndDisableRemainingOptions() throws NullPointerException,
			IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.EnableLoadTheBaseDocumentDetailsAtTheTimeOfLinkingAndDisableRemainingOptions(), true);
	}
	
	@Test(priority = 2043)
	public static void SaveBaseDoumentForLoadTheBaseDocumentDetailsAtTheTimeOfLinkingNegativeScenarios() throws NullPointerException,
			IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.SaveBaseDoumentForLoadTheBaseDocumentDetailsAtTheTimeOfLinkingNegativeScenarios(), true);
	}
	
	@Test(priority = 2044)
	public static void verifyBaseDocumentDetailsAtTheTimeOfLinkingOptionForNegativeScenario() throws NullPointerException,
			IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.verifyBaseDocumentDetailsAtTheTimeOfLinkingOptionForNegativeScenario(), true);
	}
	
	@Test(priority=2045)
	public void checkLogout2() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkLogout(),true);
	} 
	
	//end Scenario for LoadTheBaseDocumentDetailsAtTheTimeOfLinking	
	
	// LInks Currency Scenario's
	
	
	@Test(priority = 2046)
	public void checkLoginWithLinksCurrencyScenarios()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkLoginWithLinksCurrencyScenarios(), true);
	}
	
	@Test(priority = 2050)
	public static void EnableICannotExceedTheBaseValueOptionForLinkCurrencyScenarios() throws NullPointerException,
			IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.EnableICannotExceedTheBaseValueOptionForLinkCurrencyScenarios(), true);
	}
	
	
	
	@Test(priority = 2051)
	public void CheckSavePVVATVoucherWithVendorAAndVerifyCurrencyFiled()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.CheckSavePVVATVoucherWithVendorAAndVerifyCurrencyFiled(), true);
	}
	
	@Test(priority = 2052)
	public void CheckSavePVVATVoucherWithBankAndVerifyCurrencyFiled()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.CheckSavePVVATVoucherWithBankAndVerifyCurrencyFiled(), true);
	}
	
	@Test(priority = 2053)
	public void checkSaveLinkDocumentWithVendorAAndVerifyCurrencyFiled()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkSaveLinkDocumentWithVendorAAndVerifyCurrencyFiled(), true);
	}
	
	@Test(priority = 2054)
	public void checkVerifyLinkDocumentWithBankAccountAndVerifyCurrencyFiled()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkVerifyLinkDocumentWithBankAccountAndVerifyCurrencyFiled(), true);
	}
	
	@Test(priority = 2055)
	public void tryToSaveLinkDocumentWithVendorAAccountAndVerifyCurrencyFiled()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.tryToSaveLinkDocumentWithVendorAAccountAndVerifyCurrencyFiled(), true);
	}
	
	@Test(priority = 2056)
	public void checkSaveLinkDocumentWithBankAccountAndVerifyCurrencyFiled()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkSaveLinkDocumentWithBankAccountAndVerifyCurrencyFiled(), true);
	}
	
	@Test(priority = 2057)
	public void tryToSaveLinkDocumentWithVendorBAccountAndVerifyCurrencyFiledOnEditing()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.tryToSaveLinkDocumentWithVendorBAccountAndVerifyCurrencyFiledOnEditing(), true);
	}
	
	@Test(priority = 2058)
	public void CheckSavePVVATVoucherWithAppleItemWhenKeyFieldAsItemInDesignworkFlow()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.CheckSavePVVATVoucherWithAppleItemWhenKeyFieldAsItemInDesignworkFlow(), true);
	}
	
	@Test(priority = 2059)
	public void checkVerifyLinkDocumentLsalesOrderColumnwhenChangeItemAppleToStockItemManually()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkVerifyLinkDocumentLsalesOrderColumnwhenChangeItemAppleToStockItemManually(), true);
	}
	
	@Test(priority = 2060)
	public void checkVerifyLinkDocumentLsalesOrderColumnwhenChangeItemAppleToStockItemPasteTheItem()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkVerifyLinkDocumentLsalesOrderColumnwhenChangeItemAppleToStockItemPasteTheItem(), true);
	}
	
	
	@Test(priority = 2061)
	public void SaveTheLinkDocumentWithAppleItem()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.SaveTheLinkDocumentWithAppleItem(), true);
	}
	
	@Test(priority = 2062)
	public void checkVerifyLinkDocumentLsalesOrderColumnwhenChangeItemAppleToStockItemManuallyOnEditingScenario()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkVerifyLinkDocumentLsalesOrderColumnwhenChangeItemAppleToStockItemManuallyOnEditingScenario(), true);
	}
	
	@Test(priority = 2063)
	public void checkVerifyLinkDocumentLsalesOrderColumnwhenChangeItemAppleToStockItemPasteTheItemOneditingScenario()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkVerifyLinkDocumentLsalesOrderColumnwhenChangeItemAppleToStockItemPasteTheItemOneditingScenario(), true);
	}
	
	
	
	@Test(priority = 2064)
	public void CheckSavePVVATVoucherWithwarehouseAsHydWhenKeyFieldAsWarehouseInDesignworkFlow()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.CheckSavePVVATVoucherWithwarehouseAsHydWhenKeyFieldAsWarehouseInDesignworkFlow(), true);
	}
	
	@Test(priority = 2065)
	public void checkVerifyLinkDocumentLsalesOrderColumnwhenChangeWarehouseHydToSecLocationManually()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkVerifyLinkDocumentLsalesOrderColumnwhenChangeWarehouseHydToSecLocationManually(), true);
	}
	
	@Test(priority = 2066)
	public void checkVerifyLinkDocumentLsalesOrderColumnwhenChangeWarehouseHydToSecLocationPasteTheLocation()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkVerifyLinkDocumentLsalesOrderColumnwhenChangeWarehouseHydToSecLocationPasteTheLocation(), true);
	}
	
	
	@Test(priority = 2067)
	public void SaveTheLinkDocumentWithWareHousehyd()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.SaveTheLinkDocumentWithWareHousehyd(), true);
	}
	
	@Test(priority = 2070)
	public void checkVerifyLinkDocumentLsalesOrderColumnwhenChangeWarehouseHydToSecLocationManuallyOnEditingScenario()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkVerifyLinkDocumentLsalesOrderColumnwhenChangeWarehouseHydToSecLocationManuallyOnEditingScenario(), true);
	}
	
	@Test(priority = 2071)
	public void checkVerifyLinkDocumentLsalesOrderColumnwhenChangeWarehouseHydToSecLocationPasteTheLocationOneditingScenario()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException {
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkVerifyLinkDocumentLsalesOrderColumnwhenChangeWarehouseHydToSecLocationPasteTheLocationOneditingScenario(), true);
	}
	
	
	
	
	
	@Test(priority=2080)
	public void checkLogout3() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		dp = new DesignWorkFLowOptionsPage(getDriver());
		Assert.assertEquals(dp.checkLogout(),true);
	} 
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
