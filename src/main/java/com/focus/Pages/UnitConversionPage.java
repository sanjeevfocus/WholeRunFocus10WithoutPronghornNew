package com.focus.Pages;

import java.awt.AWTException;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import com.focus.base.BaseEngine;
import com.focus.supporters.ExcelReader;
import com.focus.utilities.POJOUtility;

public class UnitConversionPage extends BaseEngine

{

	public UnitConversionPage(WebDriver driver) 
	{
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//a[@id='2033']//span[contains(text(),'Stocks')]")
	public static WebElement  inventoryTransactionsStocksMenu;
	
	@FindBy(xpath="//span[text()='Excesses in Stocks']")
	public static WebElement  excessInStocks;	
	
	@FindBy(xpath="//*[@id='navigation_menu']/li[3]/ul/li[2]/ul/li[4]/ul/li/a/span")
	public static List<WebElement> stocksVouchersList;
	
	@FindBy(xpath="//*[@id='id_transaction_entry_detail_table_body']/tr[1]/td[2]")
	public static WebElement  select1stRow_1stColumn;

	@FindBy(xpath="//*[@id='id_transaction_entry_detail_table_body']/tr[1]/td[3]")
	public static WebElement  select1stRow_2ndColumn;

	@FindBy(xpath="//*[@id='id_transaction_entry_detail_table_body']/tr[1]/td[4]")
	public static WebElement  select1stRow_3rdColumn;

	@FindBy(xpath="//*[@id='id_transaction_entry_detail_table_body']/tr[1]/td[5]")
	public static WebElement  select1stRow_4thColumn;

	@FindBy(xpath="//*[@id='id_transaction_entry_detail_table_body']/tr[1]/td[6]")
	public static WebElement  select1stRow_5thColumn;

	@FindBy(xpath="//*[@id='id_transaction_entry_detail_table_body']/tr[1]/td[7]")
	public static WebElement  select1stRow_6thColumn;
	
	@FindBy(xpath="//input[@id='id_body_536870916']")
	public static WebElement enter_WarehouseTxt;
	
	@FindBy(xpath="//input[@id='id_body_23']")
	public static WebElement  enter_ItemTxt;
	
	@FindBy(xpath = "//a[@id='id_transaction_homescreen_new']")
	public static WebElement newBtn;
	
	@FindBy(xpath="//input[@id='id_body_24']")
	public static WebElement  enter_UnitTxt;
	
	@FindBy(xpath="//input[@id='id_body_26']")
	public static WebElement  enter_Quantity;
	
	@FindBy(xpath="//input[@id='id_body_27']")
	public static WebElement  enter_Rate;
	
	@FindBy(xpath="//*[@id='id_body_28']")
	public static WebElement  enter_Gross;
	
	@FindBy(xpath="//input[@id='id_body_22']")
	public static WebElement  enter_Reserve;
	
	@FindBy(xpath="//input[@id='id_body_13']")
	public static WebElement  enter_Batch;
	
	@FindBy(xpath="//input[@id='id_body_37']")
	public static WebElement enter_Expirydate;
	
	@FindBy(xpath="//*[@id='id_transactionentry_save']")
	public static WebElement  vouchersaveBtn;
	
	public boolean checkLogin() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException, AWTException 
	{
		Thread.sleep(2000);

		LoginPage lp=new LoginPage(getDriver()); 
		
	    String unamelt="su";
	  
	    String pawslt="su";
	      
	    lp.enterUserName(unamelt);
	    
	    lp.enterPassword(pawslt);
	    
	    String compname="Unit Conversion";

		Select oSelect = new Select(companyDropDownList);

		List <WebElement> elementCount = oSelect.getOptions();

		int cqSize = elementCount.size();

		System.out.println("CompanyDropdownList Count :"+cqSize);

		int i;

		for(i=0; i<elementCount.size(); i++) 
		{

			elementCount.get(i).getText();

			String optionName = elementCount.get(i).getText();
			if(optionName.toUpperCase().startsWith(compname.toUpperCase()))
			{
				System.out.println("q"+elementCount.get(i).getText());
				elementCount.get(i).click();
			}
		}


		Thread.sleep(2000);
	    
	    lp.clickOnSignInBtn();
	    
	  
		Thread.sleep(5000);
		
		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(userNameDisplay));
		String actUserInfo=userNameDisplay.getText();
		
		System.out.println("User Info  : "+actUserInfo);
		
		System.out.println("User Info Capture Text  :  "+userNameDisplay.getText());
		
		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(companyLogo));
		companyLogo.click();
		
		String getCompanyTxt=companyName.getText();
		//String getLoginCompanyName=getCompanyTxt.substring(0, 15);
		//System.out.println("company name  :  "+ getLoginCompanyName);
		companyLogo.click();
		
		boolean actDashboard = dashboard.isDisplayed();
		
		
		String expUserInfo           ="SU";
		String expLoginCompanyName   ="Unit Conversion";
		boolean expDashboard = true;	
		
		Thread.sleep(2000);
		
		
		System.out.println("actUserInfo   :"+actUserInfo);
		System.out.println("expUserInfo   :"+expUserInfo);
		
		System.out.println("getCompanyTxt   	  :"+getCompanyTxt);
		System.out.println("expLoginCompanyName   :"+expLoginCompanyName);
		
		System.out.println("actDashboard   :"+actDashboard);
		System.out.println("expDashboard   :"+expDashboard);
		
		Thread.sleep(2000);
	
		
		if (actUserInfo.equalsIgnoreCase(expUserInfo) && getCompanyTxt.contains(expLoginCompanyName) && actDashboard==expDashboard) 
		{
			return true;
		}
		else
		{
			return false;
		}
	}
	
	public boolean checkExcessesInStocksVoucherForUnitConvertionScenario()
			throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException {
		
		click(inventoryMenu);
		click(inventoryTransactionsMenu);
		click(inventoryTransactionsStocksMenu);		

		Thread.sleep(3000);
		
		click(excessInStocks);
		
		Thread.sleep(2000);	
		
		ClickUsingJs(newBtn);		
		Thread.sleep(500);
		checkValidationMessage("Screen opened");
		
		click(select1stRow_1stColumn);
		enterText(enter_WarehouseTxt, "HYDERABAD");		
		Thread.sleep(2000);
		tab(enter_WarehouseTxt);
		Thread.sleep(2000);
		
		
		click(enter_ItemTxt);
		enterText(enter_ItemTxt, "DOLO650");		
		Thread.sleep(2000);
		tab(enter_ItemTxt);	
		Thread.sleep(1000);
		
		tab(enter_UnitTxt);	
		Thread.sleep(1000);
		
		click(enter_Quantity);
		enterText(enter_Quantity, "2");		
		Thread.sleep(2000);
		tab(enter_Quantity);
		
		Thread.sleep(3500);
		
		click(enter_Rate);
		enterText(enter_Rate, "10");		
		Thread.sleep(2000);
		tab(enter_Rate);
		Thread.sleep(1000);	
		
		tab(enter_Gross);
		Thread.sleep(1000);	
		
		enterText(enter_Batch, "B1");		
		Thread.sleep(2000);
		tab(enter_Batch);
		Thread.sleep(1000);	

		
		DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
		Calendar R1Exp = Calendar.getInstance();
		R1Exp.add(Calendar.DATE, 5);

		String R1 = df.format(R1Exp.getTime());
		
		
		clearValueFromTextBox(enter_Expirydate);
		Thread.sleep(1200);
		
		enterText(enter_Expirydate, R1);		
		Thread.sleep(2000);
		tab(enter_Expirydate);
		Thread.sleep(1000);		

		// 2nd Row
		
		ClickUsingJs(select2ndRow_1stColumn);
		Thread.sleep(1500);
		tab(enter_WarehouseTxt);
		Thread.sleep(1500);
		
		click(enter_ItemTxt);
		enterText(enter_ItemTxt, "DOLO650");		
		Thread.sleep(2000);
		tab(enter_ItemTxt);	
		Thread.sleep(1000);
		
		
		clearValueFromTextBox(enter_UnitTxt);
		Thread.sleep(1500);
		enterText(enter_UnitTxt, "TABLETS");		
		Thread.sleep(2000);
		tab(enter_UnitTxt);	
		Thread.sleep(1000);
		
		
		click(enter_Quantity);
		enterText(enter_Quantity, "192");		
		Thread.sleep(2000);
		tab(enter_Quantity);
		
		Thread.sleep(3500);
		
		click(enter_Rate);
		enterText(enter_Rate, "10");		
		Thread.sleep(2000);
		tab(enter_Rate);
		Thread.sleep(1000);	
		
		tab(enter_Gross);
		Thread.sleep(1000);	
		
		enterText(enter_Batch, "B2");		
		Thread.sleep(2000);
		tab(enter_Batch);
		Thread.sleep(1000);	
		
		
		
		clearValueFromTextBox(enter_Expirydate);
		Thread.sleep(1200);
		
		enterText(enter_Expirydate, R1);		
		Thread.sleep(2000);
		tab(enter_Expirydate);
		Thread.sleep(1000);	
		
		
		

		

		// 3rd Row
		
		ClickUsingJs(select3rdRow_1stColumn);
		Thread.sleep(1500);
		tab(enter_WarehouseTxt);
		Thread.sleep(1500);
		
		
		click(enter_ItemTxt);
		enterText(enter_ItemTxt, "DOLO650");		
		Thread.sleep(2000);
		tab(enter_ItemTxt);	
		Thread.sleep(1000);
		
		
		clearValueFromTextBox(enter_UnitTxt);
		Thread.sleep(1500);
		enterText(enter_UnitTxt, "STRIPS");		
		Thread.sleep(2000);
		tab(enter_UnitTxt);	
		Thread.sleep(1000);
		
		
		click(enter_Quantity);
		enterText(enter_Quantity, "16");		
		Thread.sleep(2000);
		tab(enter_Quantity);
		
		Thread.sleep(3500);
		
		click(enter_Rate);
		enterText(enter_Rate, "10");		
		Thread.sleep(2000);
		tab(enter_Rate);
		Thread.sleep(1000);	
		
		tab(enter_Gross);
		Thread.sleep(1000);	
		
		enterText(enter_Batch, "B3");		
		Thread.sleep(2000);
		tab(enter_Batch);
		Thread.sleep(1000);	
		
		
		
		clearValueFromTextBox(enter_Expirydate);
		Thread.sleep(1200);
		
		enterText(enter_Expirydate, R1);		
		Thread.sleep(2000);
		tab(enter_Expirydate);
		
		Thread.sleep(2000);
		
		click(vouchersaveBtn);	

		String expMessage1 = "Voucher saved successfully";
		String expMessage2 = "1";
		String actMessage = checkValidationMessage(expMessage1);

		System.out.println(
				"********* Error Message : " + actMessage + "  value expected  " + expMessage1 + " : " + expMessage2);

		if (actMessage.startsWith(expMessage1) && actMessage.endsWith(expMessage2)) {
			return true;
		} else {
			return false;
		}
	}
	
	@FindBy(xpath="//*[@id='2034']/span")
	public static WebElement  shortagesInStockVoucher;
	
	@FindBy(xpath="//input[@id='id_header_1']")
	public static WebElement  documentNumberTxt;
	
	@FindBy(xpath="//label[@id='lblitem']")
	public static WebElement batchItemName;

	@FindBy(xpath="//label[@id='lblTotalQty']")
	public static WebElement batchTotalQtyAmt;

	@FindBy(xpath="//label[@id='lblAdjustQty']")
	public static WebElement batchAdjustQtyAmt;


	@FindBy(xpath="//label[@id='lblBalnceQty']")
	public static WebElement batchBalanceAmt;

	@FindBy(xpath="//div[contains(@class,'col-xs-12 col-sm-12 col-md-12 col-lg-12 P_ingBottom')]//div[2]//input[1]")
	public static WebElement batchExipiringInRadioBtn;

	@FindBy(xpath="//section[@id='page_Content']//div[@class='row']//div//div[3]//input[1]")
	public static WebElement batchExipiringAfetrRadioBtn;

	@FindBy(xpath="//input[@id='txtWithin']")
	public static WebElement batchWithInTxt;

	@FindBy(xpath="//*[@id='Id_MRPBatch_Grid_control_heading_6']")
	public static WebElement batchTableHeaderRateColumn;


	@FindBy(xpath="//td[@id='Id_MRPBatch_Grid_col_1-1']")
	public static WebElement batchTable1stRow1stCol;

	@FindBy(xpath="//td[@id='Id_MRPBatch_Grid_col_1-2']")
	public static WebElement batchTable1stRow2ndCol;

	@FindBy(xpath="//td[@id='Id_MRPBatch_Grid_col_1-6']")
	public static WebElement batchTable1stRow3rdCol;

	@FindBy(xpath="//td[@id='Id_MRPBatch_Grid_col_1-7']")
	public static WebElement batchTable1stRow4thCol;

	@FindBy(xpath="//td[@id='Id_MRPBatch_Grid_col_1-8']")
	public static WebElement batchTable1stRow5thCol;

	@FindBy(xpath="//input[@id='MRPBatch_AdjBatchQty']")
	public static WebElement enter_BatchTableQtyAdjusted;

	@FindBy(xpath="//td[@id='Id_MRPBatch_Grid_col_1-14']")
	public static WebElement batchTable1stRow6thCol;
	
	@FindBy(xpath="//label[@id='lblSum']")
	public static WebElement batchTotalQuantity;
	
	@FindBy(xpath="//label[@id='lblAdjSum']")
	public static WebElement batchTotalAdjustedQty;
	
	
	@FindBy(xpath="//tbody[@id='Id_MRPBatch_Grid_body']//tr[1]//td")
	public static List<WebElement> batchPopupRow1Data;
	
	@FindBy(xpath="//tbody[@id='Id_MRPBatch_Grid_body']//tr[2]//td")
	public static List<WebElement> batchPopupRow2Data;
	
	@FindBy(xpath="//tbody[@id='Id_MRPBatch_Grid_body']//tr[3]//td")
	public static List<WebElement> batchPopupRow3Data;
	
	
	
	public boolean checkBatchPopupRow1InShortageInStocksVoucher1() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException
	{
		
		click(inventoryMenu);
		click(inventoryTransactionsMenu);
		click(inventoryTransactionsStocksMenu);
		click(shortagesInStockVoucher);
		Thread.sleep(3000);		
		ClickUsingJs(newBtn);
		
		checkValidationMessage("Screen opened");
		
		
		click(select1stRow_1stColumn);
		click(enter_WarehouseTxt);
		enterText(enter_WarehouseTxt, "HYDERABAD");
		Thread.sleep(1500);
		tab(enter_WarehouseTxt);
		Thread.sleep(2000);
		
		click(enter_ItemTxt);
		enterText(enter_ItemTxt, "DOLO650");
		Thread.sleep(2000);
		tab(enter_ItemTxt);
		Thread.sleep(2000);
		
		clearValueFromTextBox(enter_UnitTxt);
		Thread.sleep(1200);
		enterText(enter_UnitTxt, "NEWBOX");
		Thread.sleep(2000);
		tab(enter_UnitTxt);
		Thread.sleep(2000);
		
		click(select1stRow_5thColumn);
		click(enter_Quantity);
		enterText(enter_Quantity, "1");
		Thread.sleep(2000);
		

		click(select1stRow_7thColumn);
		click(enter_Rate);
		enterText(enter_Rate, "10");
		Thread.sleep(2000);
		tab(enter_Rate);
		Thread.sleep(2000);

		tab(enter_Gross);	

		Thread.sleep(3500);

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchItemName));
		String actItemName = batchItemName.getText();
		String expItemName = "DOLO650";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalQtyAmt));
		String actTotalQuantityInHeader=batchTotalQtyAmt.getText();
		String expTotalQuantityInHeader="1.00";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchAdjustQtyAmt));
		String actAdjustQuantity=batchAdjustQtyAmt.getText();
		String expAdjustQuantity="0.00";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchBalanceAmt));
		String actBalance=batchBalanceAmt.getText();
		String expBalance="1.00";		

		
		DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
		Calendar exp=Calendar.getInstance();
		exp.add(Calendar.DATE, 5); 
		String expiryDate = df.format(exp.getTime());
		
		Calendar pre=Calendar.getInstance();
		String presentDate = df.format(pre.getTime());

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalQuantity));
		String actTotalQuantity = batchTotalQuantity.getText();
		String expTotalQuantity = "6.00";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalAdjustedQty));
		String actTotalQuantityAdjusted = batchTotalAdjustedQty.getText();
		String expTotalQuantityAdjusted = "0.00";
		

		System.out.println("Item Name               : "+actItemName               +"  value expected  "+expItemName);
		System.out.println("Total Quantity          : "+actTotalQuantityInHeader  +"  value expected  "+expTotalQuantityInHeader);
		System.out.println("Adjust Quantity         : "+actAdjustQuantity         +"  value expected  "+expAdjustQuantity);
		System.out.println("Balance                 : "+actBalance                +"  value expected  "+expBalance);
		System.out.println("Total Quantity          : "+actTotalQuantity          +"  value expected  "+expTotalQuantity);
		System.out.println("Total Quantity Adjusted : "+actTotalQuantityAdjusted  +"  value expected  "+expTotalQuantityAdjusted);
		
		
		
		int RowCount1 =batchPopupRow1Data.size();
		ArrayList<String> arrayList1=new ArrayList<String>();
		for(int i=0 ; i<RowCount1; i++)
		{
			String data =batchPopupRow1Data.get(i).getText();
			if(!data.isEmpty())
				arrayList1.add(data);
		}
		
		String actRow1Data=arrayList1.toString();
		String expRow1Data="[1, B1, 2.00, "+expiryDate+", 100.00, 0, "+getCurrentDateF2()+"]";
		
		System.out.println("actRow1Data   :"+actRow1Data);
		System.out.println("expRow1Data   :"+expRow1Data);
		
		
		int RowCount2 =batchPopupRow2Data.size();
		ArrayList<String> arrayList2=new ArrayList<String>();
		for(int i=0 ; i<RowCount2; i++)
		{
			String data =batchPopupRow2Data.get(i).getText();
			if(!data.isEmpty())
				arrayList2.add(data);
		}
		
		String actRow2Data=arrayList2.toString();
		String expRow2Data="[2, B2, 2.00, "+expiryDate+", 100.00, 0, "+getCurrentDateF2()+"]";
		
		System.out.println("actRow2Data   :"+actRow2Data);
		System.out.println("expRow2Data   :"+expRow2Data);
		
		
		int RowCount3 =batchPopupRow3Data.size();
		ArrayList<String> arrayList3=new ArrayList<String>();
		for(int i=0 ; i<RowCount3; i++)
		{
			String data =batchPopupRow3Data.get(i).getText();
			if(!data.isEmpty())
				arrayList3.add(data);
		}
		
		String actRow3Data=arrayList3.toString();
		String expRow3Data="[3, B3, 2.00, "+expiryDate+", 100.00, 0, "+getCurrentDateF2()+"]";
		
		System.out.println("actRow3Data   :"+actRow3Data);
		System.out.println("expRow3Data   :"+expRow3Data);	
		

		if(actItemName.equalsIgnoreCase(expItemName) && actTotalQuantityInHeader.equalsIgnoreCase(expTotalQuantityInHeader)
				&& actAdjustQuantity.equalsIgnoreCase(expAdjustQuantity) && actBalance.equalsIgnoreCase(expBalance) 
				&& actRow1Data.equalsIgnoreCase(expRow1Data) && actRow2Data.equalsIgnoreCase(expRow2Data)
				&& actRow3Data.equalsIgnoreCase(expRow3Data)
				&& actTotalQuantity.equalsIgnoreCase(expTotalQuantity) 
				&& actTotalQuantityAdjusted.equalsIgnoreCase(expTotalQuantityAdjusted)) 
		{
			
			//excelReader.setCellData(xlfile, xlSheetName, 666, 8, resPass);
			return true;
		}
		else
		{
			//excelReader.setCellData(xlfile, xlSheetName, 666, 8, resFail);
			return false;
		}
	}





	@FindBy(xpath="//tbody[@id='Id_MRPBatch_Grid_body']/tr/td[2]")
	public static List<WebElement> batchPopupBatchNoList;

	@FindBy(xpath="//tbody[@id='Id_MRPBatch_Grid_body']/tr/td[1]")
	public static List<WebElement> batchPopupRowNosList;
	

	public boolean checkSavingShortageInStockVoucher1ConsumingRow1() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException
	{
		
		Thread.sleep(2500);
		
		int actBatchCount = batchPopupBatchNoList.size();
		int expBatchCount = 3;
		

		for (int i = 0; i < actBatchCount; i++) 
		{
			String data = batchPopupBatchNoList.get(i).getText();
			System.out.println(i+1+" : "+data);

			if (data.equalsIgnoreCase("B1")) 
			{
				getAction().doubleClick(batchPopupRowNosList.get(i)).build().perform();
				break;
			}
		}

		Thread.sleep(3500);
		
		DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
		Calendar exp=Calendar.getInstance();
		exp.add(Calendar.DATE, 5); 
		String expiryDate = df.format(exp.getTime());
		
		Calendar pre=Calendar.getInstance();
		String presentDate = df.format(pre.getTime());

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchItemName));
		String actItemName = batchItemName.getText();
		String expItemName = "DOLO650";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalQtyAmt));
		String actTotalQuantityInHeader=batchTotalQtyAmt.getText();
		String expTotalQuantityInHeader="1.00";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchAdjustQtyAmt));
		String actAdjustQuantity=batchAdjustQtyAmt.getText();
		String expAdjustQuantity="1.00";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchBalanceAmt));
		String actBalance=batchBalanceAmt.getText();
		String expBalance="0.00";
		
		
		int RowCount1 =batchPopupRow1Data.size();
		ArrayList<String> arrayList1=new ArrayList<String>();
		for(int i=0 ; i<RowCount1; i++)
		{
			String data =batchPopupRow1Data.get(i).getText();
			if(!data.isEmpty())
				arrayList1.add(data);
		}
		
		String actRow1Data=arrayList1.toString();
		String expRow1Data="[1, B1, 2.00, "+expiryDate+", 100.00, 1.00, "+presentDate+"]";
		
		System.out.println("actRow1Data   :"+actRow1Data);
		System.out.println("expRow1Data   :"+expRow1Data);
		
		
		int RowCount2 =batchPopupRow2Data.size();
		ArrayList<String> arrayList2=new ArrayList<String>();
		for(int i=0 ; i<RowCount2; i++)
		{
			String data =batchPopupRow2Data.get(i).getText();
			if(!data.isEmpty())
				arrayList2.add(data);
		}
		
		String actRow2Data=arrayList2.toString();
		String expRow2Data="[2, B2, 2.00, "+expiryDate+", 100.00, 0.00, "+presentDate+"]";
		
		System.out.println("actRow2Data   :"+actRow2Data);
		System.out.println("expRow2Data   :"+expRow2Data);
		
		
		int RowCount3 =batchPopupRow3Data.size();
		ArrayList<String> arrayList3=new ArrayList<String>();
		for(int i=0 ; i<RowCount3; i++)
		{
			String data =batchPopupRow3Data.get(i).getText();
			if(!data.isEmpty())
				arrayList3.add(data);
		}
		
		String actRow3Data=arrayList3.toString();
		String expRow3Data="[3, B3, 2.00, "+expiryDate+", 100.00, 0.00, "+presentDate+"]";
		
		System.out.println("actRow3Data   :"+actRow3Data);
		System.out.println("expRow3Data   :"+expRow3Data);		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalQuantity));
		String actTotalQuantity = batchTotalQuantity.getText();
		String expTotalQuantity = "6.00";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalAdjustedQty));
		String actTotalQuantityAdjusted = batchTotalAdjustedQty.getText();
		String expTotalQuantityAdjusted = "1.00";
		

		System.out.println("Number of rows Batch Nos: "+actBatchCount             +"  value expected  "+expBatchCount);
		System.out.println("Item Name               : "+actItemName               +"  value expected  "+expItemName);
		System.out.println("Total Quantity          : "+actTotalQuantityInHeader  +"  value expected  "+expTotalQuantityInHeader);
		System.out.println("Adjust Quantity         : "+actAdjustQuantity         +"  value expected  "+expAdjustQuantity);
		System.out.println("Balance                 : "+actBalance                +"  value expected  "+expBalance);
		System.out.println("Total Quantity          : "+actTotalQuantity          +"  value expected  "+expTotalQuantity);
		System.out.println("Total Quantity Adjusted : "+actTotalQuantityAdjusted  +"  value expected  "+expTotalQuantityAdjusted);
		
		
	
		
		ClickUsingJs(batchOkIcon);
		

		Thread.sleep(3500);
	

		if(actBatchCount==expBatchCount && actItemName.equalsIgnoreCase(expItemName) && actTotalQuantityInHeader.equalsIgnoreCase(expTotalQuantityInHeader)
				&& actAdjustQuantity.equalsIgnoreCase(expAdjustQuantity) && actBalance.equalsIgnoreCase(expBalance) 
				&& actRow1Data.equalsIgnoreCase(expRow1Data) && actRow2Data.equalsIgnoreCase(expRow2Data)
				&& actRow3Data.equalsIgnoreCase(expRow3Data)
				&& actTotalQuantity.equalsIgnoreCase(expTotalQuantity) && actTotalQuantityAdjusted.equalsIgnoreCase(expTotalQuantityAdjusted)) 
		{
			
			return true;
		}
		else
		{
			
			return false;
		}
	}
	
	@FindBy(xpath="//*[@id='id_transaction_entry_detail_table_body']/tr[2]/td[6]")
	public static WebElement  select2ndRow_5thColumn;
	
	@FindBy(xpath="//*[@id='id_transaction_entry_detail_table_body']/tr[2]/td[8]")
	public static WebElement  select2ndRow_7thColumn;
	
	
	@FindBy(xpath="//*[@id='id_transaction_entry_detail_table_body']/tr[3]/td[6]")
	public static WebElement  select3rdRow_5thColumn;
	
	@FindBy(xpath="//*[@id='id_transaction_entry_detail_table_body']/tr[3]/td[8]")
	public static WebElement  select3rdRow_7thColumn;
	
	public boolean checkBatchPopupRow2InShortageInStocksVoucher1() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException
	{
		
		
		
		click(select2ndRow_1stColumn);
		click(enter_WarehouseTxt);	
		Thread.sleep(1500);
		tab(enter_WarehouseTxt);
		Thread.sleep(2000);
		
		click(enter_ItemTxt);
		enterText(enter_ItemTxt, "DOLO650");
		Thread.sleep(2000);
		tab(enter_ItemTxt);
		Thread.sleep(2000);
		
		clearValueFromTextBox(enter_UnitTxt);
		Thread.sleep(1200);
		enterText(enter_UnitTxt, "STRIPS");
		Thread.sleep(2000);
		tab(enter_UnitTxt);
		Thread.sleep(2000);
		
		click(select2ndRow_5thColumn);
		click(enter_Quantity);
		enterText(enter_Quantity, "8");
		Thread.sleep(2000);
	

		click(select2ndRow_7thColumn);
		click(enter_Rate);
		enterText(enter_Rate, "10");
		Thread.sleep(2000);
		tab(enter_Rate);
		Thread.sleep(2000);

		tab(enter_Gross);	

		Thread.sleep(3500);

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchItemName));
		String actItemName = batchItemName.getText();
		String expItemName = "DOLO650";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalQtyAmt));
		String actTotalQuantityInHeader=batchTotalQtyAmt.getText();
		String expTotalQuantityInHeader="8.00";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchAdjustQtyAmt));
		String actAdjustQuantity=batchAdjustQtyAmt.getText();
		String expAdjustQuantity="0.00";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchBalanceAmt));
		String actBalance=batchBalanceAmt.getText();
		String expBalance="8.00";
		
		
		DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
		Calendar exp=Calendar.getInstance();
		exp.add(Calendar.DATE, 5); 
		String expiryDate = df.format(exp.getTime());
		
		Calendar pre=Calendar.getInstance();
		String presentDate = df.format(pre.getTime());

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalQuantity));
		String actTotalQuantity = batchTotalQuantity.getText();
		String expTotalQuantity = "5.00";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalAdjustedQty));
		String actTotalQuantityAdjusted = batchTotalAdjustedQty.getText();
		String expTotalQuantityAdjusted = "0.00";
		

		System.out.println("Item Name               : "+actItemName               +"  value expected  "+expItemName);
		System.out.println("Total Quantity          : "+actTotalQuantityInHeader  +"  value expected  "+expTotalQuantityInHeader);
		System.out.println("Adjust Quantity         : "+actAdjustQuantity         +"  value expected  "+expAdjustQuantity);
		System.out.println("Balance                 : "+actBalance                +"  value expected  "+expBalance);
		System.out.println("Total Quantity          : "+actTotalQuantity          +"  value expected  "+expTotalQuantity);
		System.out.println("Total Quantity Adjusted : "+actTotalQuantityAdjusted  +"  value expected  "+expTotalQuantityAdjusted);
		
		
		
		int RowCount1 =batchPopupRow1Data.size();
		ArrayList<String> arrayList1=new ArrayList<String>();
		for(int i=0 ; i<RowCount1; i++)
		{
			String data =batchPopupRow1Data.get(i).getText();
			if(!data.isEmpty())
				arrayList1.add(data);
		}
		
		String actRow1Data=arrayList1.toString();
		String expRow1Data="[1, B1, 1.00, 8.0000000000000, "+expiryDate+", 100.00, 0, "+presentDate+"]";
		
		System.out.println("actRow1Data   :"+actRow1Data);
		System.out.println("expRow1Data   :"+expRow1Data);
		
		
		int RowCount2 =batchPopupRow2Data.size();
		ArrayList<String> arrayList2=new ArrayList<String>();
		for(int i=0 ; i<RowCount2; i++)
		{
			String data =batchPopupRow2Data.get(i).getText();
			if(!data.isEmpty())
				arrayList2.add(data);
		}
		
		String actRow2Data=arrayList2.toString();
		String expRow2Data="[2, B2, 2.00, 16.0000000000000, "+expiryDate+", 100.00, 0, "+presentDate+"]";
		
		System.out.println("actRow2Data   :"+actRow2Data);
		System.out.println("expRow2Data   :"+expRow2Data);
		
		
		int RowCount3 =batchPopupRow3Data.size();
		ArrayList<String> arrayList3=new ArrayList<String>();
		for(int i=0 ; i<RowCount3; i++)
		{
			String data =batchPopupRow3Data.get(i).getText();
			if(!data.isEmpty())
				arrayList3.add(data);
		}
		
		String actRow3Data=arrayList3.toString();
		String expRow3Data="[3, B3, 2.00, 16.0000000000000, "+expiryDate+", 100.00, 0, "+presentDate+"]";
		
		System.out.println("actRow3Data   :"+actRow3Data);
		System.out.println("expRow3Data   :"+expRow3Data);
		
		
		

		if(actItemName.equalsIgnoreCase(expItemName) && actTotalQuantityInHeader.equalsIgnoreCase(expTotalQuantityInHeader)
				&& actAdjustQuantity.equalsIgnoreCase(expAdjustQuantity) && actBalance.equalsIgnoreCase(expBalance) 
				&& actRow1Data.equalsIgnoreCase(expRow1Data) && actRow2Data.equalsIgnoreCase(expRow2Data)
				&& actRow3Data.equalsIgnoreCase(expRow3Data)
				&& actTotalQuantity.equalsIgnoreCase(expTotalQuantity) 
				&& actTotalQuantityAdjusted.equalsIgnoreCase(expTotalQuantityAdjusted)) 
		{
			
			//excelReader.setCellData(xlfile, xlSheetName, 666, 8, resPass);
			return true;
		}
		else
		{
			//excelReader.setCellData(xlfile, xlSheetName, 666, 8, resFail);
			return false;
		}
	}
	
	public boolean checkSavingShortageInStockVoucher1ConsumingRow2() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException
	{
		
		Thread.sleep(2500);
		int actBatchCount = batchPopupBatchNoList.size();
		int expBatchCount = 3;
		

		for (int i = 0; i < actBatchCount; i++) 
		{
			String data = batchPopupBatchNoList.get(i).getText();
			System.out.println(i+1+" : "+data);

			if (data.equalsIgnoreCase("B2")) 
			{
				getAction().doubleClick(batchPopupRowNosList.get(i)).build().perform();
				break;
			}
		}

		Thread.sleep(3500);
		
		DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
		Calendar exp=Calendar.getInstance();
		exp.add(Calendar.DATE, 5); 
		String expiryDate = df.format(exp.getTime());
		
		Calendar pre=Calendar.getInstance();
		String presentDate = df.format(pre.getTime());

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchItemName));
		String actItemName = batchItemName.getText();
		String expItemName = "DOLO650";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalQtyAmt));
		String actTotalQuantityInHeader=batchTotalQtyAmt.getText();
		String expTotalQuantityInHeader="8.00";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchAdjustQtyAmt));
		String actAdjustQuantity=batchAdjustQtyAmt.getText();
		String expAdjustQuantity="8.00";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchBalanceAmt));
		String actBalance=batchBalanceAmt.getText();
		String expBalance="0.00";
		
		
		int RowCount1 =batchPopupRow1Data.size();
		ArrayList<String> arrayList1=new ArrayList<String>();
		for(int i=0 ; i<RowCount1; i++)
		{
			String data =batchPopupRow1Data.get(i).getText();
			if(!data.isEmpty())
				arrayList1.add(data);
		}
		
		String actRow1Data=arrayList1.toString();
		String expRow1Data="[1, B1, 1.00, 8.0000000000000, "+expiryDate+", 100.00, 0.00, "+presentDate+"]";
		
		System.out.println("actRow1Data   :"+actRow1Data);
		System.out.println("expRow1Data   :"+expRow1Data);
		
		
		int RowCount2 =batchPopupRow2Data.size();
		ArrayList<String> arrayList2=new ArrayList<String>();
		for(int i=0 ; i<RowCount2; i++)
		{
			String data =batchPopupRow2Data.get(i).getText();
			if(!data.isEmpty())
				arrayList2.add(data);
		}
		
		String actRow2Data=arrayList2.toString();
		String expRow2Data="[2, B2, 2.00, 16.0000000000000, "+expiryDate+", 100.00, 8.00, "+presentDate+"]";
		
		System.out.println("actRow2Data   :"+actRow2Data);
		System.out.println("expRow2Data   :"+expRow2Data);
		
		
		int RowCount3 =batchPopupRow3Data.size();
		ArrayList<String> arrayList3=new ArrayList<String>();
		for(int i=0 ; i<RowCount3; i++)
		{
			String data =batchPopupRow3Data.get(i).getText();
			if(!data.isEmpty())
				arrayList3.add(data);
		}
		
		String actRow3Data=arrayList3.toString();
		String expRow3Data="[3, B3, 2.00, 16.0000000000000, "+expiryDate+", 100.00, 0.00, "+presentDate+"]";
		
		System.out.println("actRow3Data   :"+actRow3Data);
		System.out.println("expRow3Data   :"+expRow3Data);		


		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalQuantity));
		String actTotalQuantity = batchTotalQuantity.getText();
		String expTotalQuantity = "5.00";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalAdjustedQty));
		String actTotalQuantityAdjusted = batchTotalAdjustedQty.getText();
		String expTotalQuantityAdjusted = "8.00";
		

		System.out.println("Number of rows Batch Nos: "+actBatchCount             +"  value expected  "+expBatchCount);
		System.out.println("Item Name               : "+actItemName               +"  value expected  "+expItemName);
		System.out.println("Total Quantity          : "+actTotalQuantityInHeader  +"  value expected  "+expTotalQuantityInHeader);
		System.out.println("Adjust Quantity         : "+actAdjustQuantity         +"  value expected  "+expAdjustQuantity);
		System.out.println("Balance                 : "+actBalance                +"  value expected  "+expBalance);
		System.out.println("Total Quantity          : "+actTotalQuantity          +"  value expected  "+expTotalQuantity);
		System.out.println("Total Quantity Adjusted : "+actTotalQuantityAdjusted  +"  value expected  "+expTotalQuantityAdjusted);
		
				
		ClickUsingJs(batchOkIcon);
		

		Thread.sleep(3500);
		

		Thread.sleep(2000);

		if(actBatchCount==expBatchCount && actItemName.equalsIgnoreCase(expItemName) && actTotalQuantityInHeader.equalsIgnoreCase(expTotalQuantityInHeader)
				&& actAdjustQuantity.equalsIgnoreCase(expAdjustQuantity) && actBalance.equalsIgnoreCase(expBalance) 
				&& actRow1Data.equalsIgnoreCase(expRow1Data) && actRow2Data.equalsIgnoreCase(expRow2Data)
				&& actRow3Data.equalsIgnoreCase(expRow3Data)
				&& actTotalQuantity.equalsIgnoreCase(expTotalQuantity) && actTotalQuantityAdjusted.equalsIgnoreCase(expTotalQuantityAdjusted)) 
		{
			
			return true;
		}
		else
		{
			
			return false;
		}
	}
	
	
	public boolean checkBatchPopupRow3InShortageInStocksVoucher1() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException
	{
		
		
		
		click(select3rdRow_1stColumn);
		click(enter_WarehouseTxt);	
		Thread.sleep(1500);
		tab(enter_WarehouseTxt);
		Thread.sleep(2000);
		
		click(enter_ItemTxt);
		enterText(enter_ItemTxt, "DOLO650");
		Thread.sleep(2000);
		tab(enter_ItemTxt);
		Thread.sleep(2000);
		
		clearValueFromTextBox(enter_UnitTxt);
		Thread.sleep(1200);
		enterText(enter_UnitTxt, "TABLETS");
		Thread.sleep(2000);
		tab(enter_UnitTxt);
		Thread.sleep(2000);
		
		click(select3rdRow_5thColumn);
		click(enter_Quantity);
		enterText(enter_Quantity, "96");
		Thread.sleep(2000);
		

		click(select3rdRow_7thColumn);
		click(enter_Rate);
		enterText(enter_Rate, "10");
		Thread.sleep(2000);
		tab(enter_Rate);
		Thread.sleep(2000);

		tab(enter_Gross);	

		Thread.sleep(3500);

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchItemName));
		String actItemName = batchItemName.getText();
		String expItemName = "DOLO650";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalQtyAmt));
		String actTotalQuantityInHeader=batchTotalQtyAmt.getText();
		String expTotalQuantityInHeader="96.00";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchAdjustQtyAmt));
		String actAdjustQuantity=batchAdjustQtyAmt.getText();
		String expAdjustQuantity="0.00";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchBalanceAmt));
		String actBalance=batchBalanceAmt.getText();
		String expBalance="96.00";
		

		
		DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
		Calendar exp=Calendar.getInstance();
		exp.add(Calendar.DATE, 5); 
		String expiryDate = df.format(exp.getTime());
		
		Calendar pre=Calendar.getInstance();
		String presentDate = df.format(pre.getTime());

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalQuantity));
		String actTotalQuantity = batchTotalQuantity.getText();
		String expTotalQuantity = "4.00";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalAdjustedQty));
		String actTotalQuantityAdjusted = batchTotalAdjustedQty.getText();
		String expTotalQuantityAdjusted = "0.00";
		

		System.out.println("Item Name               : "+actItemName               +"  value expected  "+expItemName);
		System.out.println("Total Quantity          : "+actTotalQuantityInHeader  +"  value expected  "+expTotalQuantityInHeader);
		System.out.println("Adjust Quantity         : "+actAdjustQuantity         +"  value expected  "+expAdjustQuantity);
		System.out.println("Balance                 : "+actBalance                +"  value expected  "+expBalance);
		System.out.println("Total Quantity          : "+actTotalQuantity          +"  value expected  "+expTotalQuantity);
		System.out.println("Total Quantity Adjusted : "+actTotalQuantityAdjusted  +"  value expected  "+expTotalQuantityAdjusted);
		
		
		
		int RowCount1 =batchPopupRow1Data.size();
		ArrayList<String> arrayList1=new ArrayList<String>();
		for(int i=0 ; i<RowCount1; i++)
		{
			String data =batchPopupRow1Data.get(i).getText();
			if(!data.isEmpty())
				arrayList1.add(data);
		}
		
		String actRow1Data=arrayList1.toString();
		String expRow1Data="[1, B1, 1.00, 96, "+expiryDate+", 100.00, 0, "+presentDate+"]";
		
		System.out.println("actRow1Data   :"+actRow1Data);
		System.out.println("expRow1Data   :"+expRow1Data);
		
		
		int RowCount2 =batchPopupRow2Data.size();
		ArrayList<String> arrayList2=new ArrayList<String>();
		for(int i=0 ; i<RowCount2; i++)
		{
			String data =batchPopupRow2Data.get(i).getText();
			if(!data.isEmpty())
				arrayList2.add(data);
		}
		
		String actRow2Data=arrayList2.toString();
		String expRow2Data="[2, B2, 1.00, 96, "+expiryDate+", 100.00, 0, "+presentDate+"]";
		
		System.out.println("actRow2Data   :"+actRow2Data);
		System.out.println("expRow2Data   :"+expRow2Data);
		
		
		int RowCount3 =batchPopupRow3Data.size();
		ArrayList<String> arrayList3=new ArrayList<String>();
		for(int i=0 ; i<RowCount3; i++)
		{
			String data =batchPopupRow3Data.get(i).getText();
			if(!data.isEmpty())
				arrayList3.add(data);
		}
		
		String actRow3Data=arrayList3.toString();
		String expRow3Data="[3, B3, 2.00, 192, "+expiryDate+", 100.00, 0, "+presentDate+"]";
		
		System.out.println("actRow3Data   :"+actRow3Data);
		System.out.println("expRow3Data   :"+expRow3Data);
		
		

		if(actItemName.equalsIgnoreCase(expItemName) && actTotalQuantityInHeader.equalsIgnoreCase(expTotalQuantityInHeader)
				&& actAdjustQuantity.equalsIgnoreCase(expAdjustQuantity) && actBalance.equalsIgnoreCase(expBalance) 
				&& actRow1Data.equalsIgnoreCase(expRow1Data) && actRow2Data.equalsIgnoreCase(expRow2Data)
				&& actRow3Data.equalsIgnoreCase(expRow3Data)
				&& actTotalQuantity.equalsIgnoreCase(expTotalQuantity) 
				&& actTotalQuantityAdjusted.equalsIgnoreCase(expTotalQuantityAdjusted)) 
		{
			
		
			return true;
		}
		else
		{
			
			return false;
		}
	}
	
	public boolean checkSavingShortageInStockVoucher1ConsumingRow3() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException
	{
		
		Thread.sleep(2500);
		
		int actBatchCount = batchPopupBatchNoList.size();
		int expBatchCount = 3;
		

		for (int i = 0; i < actBatchCount; i++) 
		{
			String data = batchPopupBatchNoList.get(i).getText();
			System.out.println(i+1+" : "+data);

			if (data.equalsIgnoreCase("B3")) 
			{
				getAction().doubleClick(batchPopupRowNosList.get(i)).build().perform();
				break;
			}
		}

		Thread.sleep(3500);

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchItemName));
		String actItemName = batchItemName.getText();
		String expItemName = "DOLO650";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalQtyAmt));
		String actTotalQuantityInHeader=batchTotalQtyAmt.getText();
		String expTotalQuantityInHeader="96.00";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchAdjustQtyAmt));
		String actAdjustQuantity=batchAdjustQtyAmt.getText();
		String expAdjustQuantity="96.00";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchBalanceAmt));
		String actBalance=batchBalanceAmt.getText();
		String expBalance="0.00";
		
		DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
		Calendar exp=Calendar.getInstance();
		exp.add(Calendar.DATE, 5); 
		String expiryDate = df.format(exp.getTime());
		
		Calendar pre=Calendar.getInstance();
		String presentDate = df.format(pre.getTime());
		
		
		int RowCount1 =batchPopupRow1Data.size();
		ArrayList<String> arrayList1=new ArrayList<String>();
		for(int i=0 ; i<RowCount1; i++)
		{
			String data =batchPopupRow1Data.get(i).getText();
			if(!data.isEmpty())
				arrayList1.add(data);
		}
		
		String actRow1Data=arrayList1.toString();
		String expRow1Data="[1, B1, 1.00, 96, "+expiryDate+", 100.00, 0.00, "+presentDate+"]";
		
		System.out.println("actRow1Data   :"+actRow1Data);
		System.out.println("expRow1Data   :"+expRow1Data);
		
		
		int RowCount2 =batchPopupRow2Data.size();
		ArrayList<String> arrayList2=new ArrayList<String>();
		for(int i=0 ; i<RowCount2; i++)
		{
			String data =batchPopupRow2Data.get(i).getText();
			if(!data.isEmpty())
				arrayList2.add(data);
		}
		
		String actRow2Data=arrayList2.toString();
		String expRow2Data="[2, B2, 1.00, 96, "+expiryDate+", 100.00, 0.00, "+presentDate+"]";
		
		System.out.println("actRow2Data   :"+actRow2Data);
		System.out.println("expRow2Data   :"+expRow2Data);
		
		
		int RowCount3 =batchPopupRow3Data.size();
		ArrayList<String> arrayList3=new ArrayList<String>();
		for(int i=0 ; i<RowCount3; i++)
		{
			String data =batchPopupRow3Data.get(i).getText();
			if(!data.isEmpty())
				arrayList3.add(data);
		}
		
		String actRow3Data=arrayList3.toString();
		String expRow3Data="[3, B3, 2.00, 192, "+expiryDate+", 100.00, 96.00, "+presentDate+"]";
		
		System.out.println("actRow3Data   :"+actRow3Data);
		System.out.println("expRow3Data   :"+expRow3Data);		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalQuantity));
		String actTotalQuantity = batchTotalQuantity.getText();
		String expTotalQuantity = "4.00";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalAdjustedQty));
		String actTotalQuantityAdjusted = batchTotalAdjustedQty.getText();
		String expTotalQuantityAdjusted = "96.00";
		

		System.out.println("Number of rows Batch Nos: "+actBatchCount             +"  value expected  "+expBatchCount);
		System.out.println("Item Name               : "+actItemName               +"  value expected  "+expItemName);
		System.out.println("Total Quantity          : "+actTotalQuantityInHeader  +"  value expected  "+expTotalQuantityInHeader);
		System.out.println("Adjust Quantity         : "+actAdjustQuantity         +"  value expected  "+expAdjustQuantity);
		System.out.println("Balance                 : "+actBalance                +"  value expected  "+expBalance);
		System.out.println("Total Quantity          : "+actTotalQuantity          +"  value expected  "+expTotalQuantity);
		System.out.println("Total Quantity Adjusted : "+actTotalQuantityAdjusted  +"  value expected  "+expTotalQuantityAdjusted);
		
			
		
		ClickUsingJs(batchOkIcon);
		

		Thread.sleep(4000);
		click(vouchersaveBtn);	

		
		Thread.sleep(1000);	
		
		String expMessage1= "Voucher saved successfully";
		String expMessage2= ": 1";
		
		String actMessage = checkValidationMessage(expMessage1);	
		
	   
	   
	   System.out.println("SavingMessage  :  "+actMessage +" Value Expected : "+expMessage1+" "+expMessage2);
	   
	   

		Thread.sleep(2000);

		if(actBatchCount==expBatchCount && actMessage.startsWith(expMessage1) && actMessage.endsWith(expMessage2)
				&& actItemName.equalsIgnoreCase(expItemName) && actTotalQuantityInHeader.equalsIgnoreCase(expTotalQuantityInHeader)
				&& actAdjustQuantity.equalsIgnoreCase(expAdjustQuantity) && actBalance.equalsIgnoreCase(expBalance) 
				&& actRow1Data.equalsIgnoreCase(expRow1Data) && actRow2Data.equalsIgnoreCase(expRow2Data)
				&& actRow3Data.equalsIgnoreCase(expRow3Data)
				&& actTotalQuantity.equalsIgnoreCase(expTotalQuantity) 
				&& actTotalQuantityAdjusted.equalsIgnoreCase(expTotalQuantityAdjusted)) 
		{
			click(new_CloseBtn);
			Thread.sleep(1500);
			click(voucherhomeCloseBtn);
			
			return true;
		}
		else
		{
			click(new_CloseBtn);
			Thread.sleep(1500);
			click(voucherhomeCloseBtn);
			
			return false;
		}
	}
	
	
	public boolean checkBatchPopupRow1InShortageInStocksVoucher2Save10Strips() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException
	{
		
		click(inventoryMenu);
		click(inventoryTransactionsMenu);
		click(inventoryTransactionsStocksMenu);
		click(shortagesInStockVoucher);
		Thread.sleep(3000);		
		ClickUsingJs(newBtn);
		
		checkValidationMessage("Screen opened");
		
		
		click(select1stRow_1stColumn);
		click(enter_WarehouseTxt);
		enterText(enter_WarehouseTxt, "HYDERABAD");
		Thread.sleep(1500);
		tab(enter_WarehouseTxt);
		Thread.sleep(2000);
		
		click(enter_ItemTxt);
		enterText(enter_ItemTxt, "DOLO650");
		Thread.sleep(2000);
		tab(enter_ItemTxt);
		Thread.sleep(2000);
		
		clearValueFromTextBox(enter_UnitTxt);
		Thread.sleep(1200);
		enterText(enter_UnitTxt, "STRIPS");
		Thread.sleep(2000);
		tab(enter_UnitTxt);
		Thread.sleep(2000);
		
		click(select1stRow_5thColumn);
		click(enter_Quantity);
		enterText(enter_Quantity, "10");
		Thread.sleep(2000);
		

		click(select1stRow_7thColumn);
		click(enter_Rate);
		enterText(enter_Rate, "10");
		Thread.sleep(2000);
		tab(enter_Rate);
		Thread.sleep(2000);

		tab(enter_Gross);	

		Thread.sleep(3500);

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchItemName));
		String actItemName = batchItemName.getText();
		String expItemName = "DOLO650";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalQtyAmt));
		String actTotalQuantityInHeader=batchTotalQtyAmt.getText();
		String expTotalQuantityInHeader="10.00";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchAdjustQtyAmt));
		String actAdjustQuantity=batchAdjustQtyAmt.getText();
		String expAdjustQuantity="0.00";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchBalanceAmt));
		String actBalance=batchBalanceAmt.getText();
		String expBalance="10.00";		

		
		DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
		Calendar exp=Calendar.getInstance();
		exp.add(Calendar.DATE, 5); 
		String expiryDate = df.format(exp.getTime());
		
		Calendar pre=Calendar.getInstance();
		String presentDate = df.format(pre.getTime());

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalQuantity));
		String actTotalQuantity = batchTotalQuantity.getText();
		String expTotalQuantity = "3.00";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalAdjustedQty));
		String actTotalQuantityAdjusted = batchTotalAdjustedQty.getText();
		String expTotalQuantityAdjusted = "0.00";
		

		System.out.println("Item Name               : "+actItemName               +"  value expected  "+expItemName);
		System.out.println("Total Quantity          : "+actTotalQuantityInHeader  +"  value expected  "+expTotalQuantityInHeader);
		System.out.println("Adjust Quantity         : "+actAdjustQuantity         +"  value expected  "+expAdjustQuantity);
		System.out.println("Balance                 : "+actBalance                +"  value expected  "+expBalance);
		System.out.println("Total Quantity          : "+actTotalQuantity          +"  value expected  "+expTotalQuantity);
		System.out.println("Total Quantity Adjusted : "+actTotalQuantityAdjusted  +"  value expected  "+expTotalQuantityAdjusted);
		
		
		
		int RowCount1 =batchPopupRow1Data.size();
		ArrayList<String> arrayList1=new ArrayList<String>();
		for(int i=0 ; i<RowCount1; i++)
		{
			String data =batchPopupRow1Data.get(i).getText();
			if(!data.isEmpty())
				arrayList1.add(data);
		}
		
		String actRow1Data=arrayList1.toString();
		String expRow1Data="[1, B1, 1.00, 8.0000000000000, "+expiryDate+", 100.00, 0, "+presentDate+"]";
		
		System.out.println("actRow1Data   :"+actRow1Data);
		System.out.println("expRow1Data   :"+expRow1Data);
		
		
		int RowCount2 =batchPopupRow2Data.size();
		ArrayList<String> arrayList2=new ArrayList<String>();
		for(int i=0 ; i<RowCount2; i++)
		{
			String data =batchPopupRow2Data.get(i).getText();
			if(!data.isEmpty())
				arrayList2.add(data);
		}
		
		String actRow2Data=arrayList2.toString();
		String expRow2Data="[2, B2, 1.00, 8.0000000000000, "+expiryDate+", 100.00, 0, "+presentDate+"]";
		
		System.out.println("actRow2Data   :"+actRow2Data);
		System.out.println("expRow2Data   :"+expRow2Data);
		
		
		int RowCount3 =batchPopupRow3Data.size();
		ArrayList<String> arrayList3=new ArrayList<String>();
		for(int i=0 ; i<RowCount3; i++)
		{
			String data =batchPopupRow3Data.get(i).getText();
			if(!data.isEmpty())
				arrayList3.add(data);
		}
		
		String actRow3Data=arrayList3.toString();
		String expRow3Data="[3, B3, 1.00, 8.0000000000000, "+expiryDate+", 100.00, 0, "+presentDate+"]";
		
		System.out.println("actRow3Data   :"+actRow3Data);
		System.out.println("expRow3Data   :"+expRow3Data);	
		

		if(actItemName.equalsIgnoreCase(expItemName) && actTotalQuantityInHeader.equalsIgnoreCase(expTotalQuantityInHeader)
				&& actAdjustQuantity.equalsIgnoreCase(expAdjustQuantity) && actBalance.equalsIgnoreCase(expBalance) 
				&& actRow1Data.equalsIgnoreCase(expRow1Data) && actRow2Data.equalsIgnoreCase(expRow2Data)
				&& actRow3Data.equalsIgnoreCase(expRow3Data)
				&& actTotalQuantity.equalsIgnoreCase(expTotalQuantity) 
				&& actTotalQuantityAdjusted.equalsIgnoreCase(expTotalQuantityAdjusted)) 
		{
			
			
			return true;
		}
		else
		{
		
			return false;
		}
	}
	
	
			
	
			@FindBy(xpath="(//*[@id='div_PICKFIFO'])[1]")
			public static WebElement pickOnFifoBtn;		
	
	public boolean checkSavingShortageInStockVoucher2Saving10Strips() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException
	{
		
		Thread.sleep(2500);
		
		/*int actBatchCount = batchPopupBatchNoList.size();
		int expBatchCount = 3;
		

		for (int i = 0; i < actBatchCount; i++) 
		{
			String data = batchPopupBatchNoList.get(i).getText();
			System.out.println(i+1+" : "+data);

			if (data.equalsIgnoreCase("B1")) 
			{
				getAction().doubleClick(batchPopupRowNosList.get(i)).build().perform();
				break;
			}
		}

		Thread.sleep(3500);*/
		
		
		ClickUsingJs(pickOnFifoBtn);
		
		Thread.sleep(4000);
		
		DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
		Calendar exp=Calendar.getInstance();
		exp.add(Calendar.DATE, 5); 
		String expiryDate = df.format(exp.getTime());
		
		Calendar pre=Calendar.getInstance();
		String presentDate = df.format(pre.getTime());

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchItemName));
		String actItemName = batchItemName.getText();
		String expItemName = "DOLO650";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalQtyAmt));
		String actTotalQuantityInHeader=batchTotalQtyAmt.getText();
		String expTotalQuantityInHeader="10.00";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchAdjustQtyAmt));
		String actAdjustQuantity=batchAdjustQtyAmt.getText();
		String expAdjustQuantity="10.00";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchBalanceAmt));
		String actBalance=batchBalanceAmt.getText();
		String expBalance="0.00";
		
		
		int RowCount1 =batchPopupRow1Data.size();
		ArrayList<String> arrayList1=new ArrayList<String>();
		for(int i=0 ; i<RowCount1; i++)
		{
			String data =batchPopupRow1Data.get(i).getText();
			if(!data.isEmpty())
				arrayList1.add(data);
		}
		
		String actRow1Data=arrayList1.toString();
		String expRow1Data="[1, B1, 1.00, 8.0000000000000, "+expiryDate+", 100.00, 8.00, "+presentDate+"]";
		
		System.out.println("actRow1Data   :"+actRow1Data);
		System.out.println("expRow1Data   :"+expRow1Data);
		
		
		int RowCount2 =batchPopupRow2Data.size();
		ArrayList<String> arrayList2=new ArrayList<String>();
		for(int i=0 ; i<RowCount2; i++)
		{
			String data =batchPopupRow2Data.get(i).getText();
			if(!data.isEmpty())
				arrayList2.add(data);
		}
		
		String actRow2Data=arrayList2.toString();
		String expRow2Data="[2, B2, 1.00, 8.0000000000000, "+expiryDate+", 100.00, 2.00, "+presentDate+"]";
		
		System.out.println("actRow2Data   :"+actRow2Data);
		System.out.println("expRow2Data   :"+expRow2Data);
		
		
		int RowCount3 =batchPopupRow3Data.size();
		ArrayList<String> arrayList3=new ArrayList<String>();
		for(int i=0 ; i<RowCount3; i++)
		{
			String data =batchPopupRow3Data.get(i).getText();
			if(!data.isEmpty())
				arrayList3.add(data);
		}
		
		String actRow3Data=arrayList3.toString();
		String expRow3Data="[3, B3, 1.00, 8.0000000000000, "+expiryDate+", 100.00, 0.00, "+presentDate+"]";
		
		System.out.println("actRow3Data   :"+actRow3Data);
		System.out.println("expRow3Data   :"+expRow3Data);		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalQuantity));
		String actTotalQuantity = batchTotalQuantity.getText();
		String expTotalQuantity = "3.00";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalAdjustedQty));
		String actTotalQuantityAdjusted = batchTotalAdjustedQty.getText();
		String expTotalQuantityAdjusted = "10.00";
		

		
		System.out.println("Item Name               : "+actItemName               +"  value expected  "+expItemName);
		System.out.println("Total Quantity          : "+actTotalQuantityInHeader  +"  value expected  "+expTotalQuantityInHeader);
		System.out.println("Adjust Quantity         : "+actAdjustQuantity         +"  value expected  "+expAdjustQuantity);
		System.out.println("Balance                 : "+actBalance                +"  value expected  "+expBalance);
		System.out.println("Total Quantity          : "+actTotalQuantity          +"  value expected  "+expTotalQuantity);
		System.out.println("Total Quantity Adjusted : "+actTotalQuantityAdjusted  +"  value expected  "+expTotalQuantityAdjusted);
		
		
	
		
		ClickUsingJs(batchOkIcon);
		

		Thread.sleep(3500);
	

		if(actItemName.equalsIgnoreCase(expItemName) && actTotalQuantityInHeader.equalsIgnoreCase(expTotalQuantityInHeader)
				&& actAdjustQuantity.equalsIgnoreCase(expAdjustQuantity) && actBalance.equalsIgnoreCase(expBalance) 
				&& actRow1Data.equalsIgnoreCase(expRow1Data) && actRow2Data.equalsIgnoreCase(expRow2Data)
				&& actRow3Data.equalsIgnoreCase(expRow3Data)
				&& actTotalQuantity.equalsIgnoreCase(expTotalQuantity) && actTotalQuantityAdjusted.equalsIgnoreCase(expTotalQuantityAdjusted)) 
		{
			
			return true;
		}
		else
		{
			
			return false;
		}
	}
	
	
	public boolean checkBatchPopupRow3InShortageInStocksVoucher2Saving75Tablets() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException
	{
		
		
		
		click(select3rdRow_1stColumn);
		click(enter_WarehouseTxt);	
		Thread.sleep(1500);
		tab(enter_WarehouseTxt);
		Thread.sleep(2000);
		
		click(enter_ItemTxt);
		enterText(enter_ItemTxt, "DOLO650");
		Thread.sleep(2000);
		tab(enter_ItemTxt);
		Thread.sleep(2000);
		
		clearValueFromTextBox(enter_UnitTxt);
		Thread.sleep(1200);
		enterText(enter_UnitTxt, "TABLETS");
		Thread.sleep(2000);
		tab(enter_UnitTxt);
		Thread.sleep(2000);
		
		click(select3rdRow_5thColumn);
		click(enter_Quantity);
		enterText(enter_Quantity, "75");
		Thread.sleep(2000);
	

		click(select3rdRow_7thColumn);
		click(enter_Rate);
		enterText(enter_Rate, "10");
		Thread.sleep(2000);
		tab(enter_Rate);
		Thread.sleep(2000);

		tab(enter_Gross);	

		Thread.sleep(3500);

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchItemName));
		String actItemName = batchItemName.getText();
		String expItemName = "DOLO650";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalQtyAmt));
		String actTotalQuantityInHeader=batchTotalQtyAmt.getText();
		String expTotalQuantityInHeader="75.00";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchAdjustQtyAmt));
		String actAdjustQuantity=batchAdjustQtyAmt.getText();
		String expAdjustQuantity="0.00";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchBalanceAmt));
		String actBalance=batchBalanceAmt.getText();
		String expBalance="75.00";
		
		
		DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
		Calendar exp=Calendar.getInstance();
		exp.add(Calendar.DATE, 5); 
		String expiryDate = df.format(exp.getTime());
		
		Calendar pre=Calendar.getInstance();
		String presentDate = df.format(pre.getTime());

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalQuantity));
		String actTotalQuantity = batchTotalQuantity.getText();
		String expTotalQuantity = "1.75";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalAdjustedQty));
		String actTotalQuantityAdjusted = batchTotalAdjustedQty.getText();
		String expTotalQuantityAdjusted = "0.00";
		

		System.out.println("Item Name               : "+actItemName               +"  value expected  "+expItemName);
		System.out.println("Total Quantity          : "+actTotalQuantityInHeader  +"  value expected  "+expTotalQuantityInHeader);
		System.out.println("Adjust Quantity         : "+actAdjustQuantity         +"  value expected  "+expAdjustQuantity);
		System.out.println("Balance                 : "+actBalance                +"  value expected  "+expBalance);
		System.out.println("Total Quantity          : "+actTotalQuantity          +"  value expected  "+expTotalQuantity);
		System.out.println("Total Quantity Adjusted : "+actTotalQuantityAdjusted  +"  value expected  "+expTotalQuantityAdjusted);
		
		
		
		int RowCount1 =batchPopupRow1Data.size();
		ArrayList<String> arrayList1=new ArrayList<String>();
		for(int i=0 ; i<RowCount1; i++)
		{
			String data =batchPopupRow1Data.get(i).getText();
			if(!data.isEmpty())
				arrayList1.add(data);
		}
		
		String actRow1Data=arrayList1.toString();
		String expRow1Data="[1, B2, 0.75, 72, "+expiryDate+", 100.00, 0, "+presentDate+"]";
		
		System.out.println("actRow1Data   :"+actRow1Data);
		System.out.println("expRow1Data   :"+expRow1Data);
		
		
		int RowCount2 =batchPopupRow2Data.size();
		ArrayList<String> arrayList2=new ArrayList<String>();
		for(int i=0 ; i<RowCount2; i++)
		{
			String data =batchPopupRow2Data.get(i).getText();
			if(!data.isEmpty())
				arrayList2.add(data);
		}
		
		String actRow2Data=arrayList2.toString();
		String expRow2Data="[2, B3, 1.00, 96, "+expiryDate+", 100.00, 0, "+presentDate+"]";
		
		System.out.println("actRow2Data   :"+actRow2Data);
		System.out.println("expRow2Data   :"+expRow2Data);
		
		
		/*int RowCount3 =batchPopupRow3Data.size();
		ArrayList<String> arrayList3=new ArrayList<String>();
		for(int i=0 ; i<RowCount3; i++)
		{
			String data =batchPopupRow3Data.get(i).getText();
			if(!data.isEmpty())
				arrayList3.add(data);
		}
		
		String actRow3Data=arrayList3.toString();
		String expRow3Data="[3, B3, 2.00, 16.0000000000000, "+expiryDate+", 100.00, 0, "+presentDate+"]";
		
		System.out.println("actRow3Data   :"+actRow3Data);
		System.out.println("expRow3Data   :"+expRow3Data);*/
		
		
		

		if(actItemName.equalsIgnoreCase(expItemName) && actTotalQuantityInHeader.equalsIgnoreCase(expTotalQuantityInHeader)
				&& actAdjustQuantity.equalsIgnoreCase(expAdjustQuantity) && actBalance.equalsIgnoreCase(expBalance) 
				&& actRow1Data.equalsIgnoreCase(expRow1Data) && actRow2Data.equalsIgnoreCase(expRow2Data)
				/*&& actRow3Data.equalsIgnoreCase(expRow3Data)*/
				&& actTotalQuantity.equalsIgnoreCase(expTotalQuantity) 
				&& actTotalQuantityAdjusted.equalsIgnoreCase(expTotalQuantityAdjusted)) 
		{
			
			//excelReader.setCellData(xlfile, xlSheetName, 666, 8, resPass);
			return true;
		}
		else
		{
			//excelReader.setCellData(xlfile, xlSheetName, 666, 8, resFail);
			return false;
		}
	}
	
	
	public boolean checkSavingShortageInStockVoucher2Saving75TabletsInRow3() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException
	{
		
		Thread.sleep(2500);
		
		/*int actBatchCount = batchPopupBatchNoList.size();
		int expBatchCount = 3;
		

		for (int i = 0; i < actBatchCount; i++) 
		{
			String data = batchPopupBatchNoList.get(i).getText();
			System.out.println(i+1+" : "+data);

			if (data.equalsIgnoreCase("B1")) 
			{
				getAction().doubleClick(batchPopupRowNosList.get(i)).build().perform();
				break;
			}
		}

		Thread.sleep(3500);*/
		
		
		ClickUsingJs(pickOnFifoBtn);
		
		Thread.sleep(4000);
		
		DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
		Calendar exp=Calendar.getInstance();
		exp.add(Calendar.DATE, 5); 
		String expiryDate = df.format(exp.getTime());
		
		Calendar pre=Calendar.getInstance();
		String presentDate = df.format(pre.getTime());

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchItemName));
		String actItemName = batchItemName.getText();
		String expItemName = "DOLO650";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalQtyAmt));
		String actTotalQuantityInHeader=batchTotalQtyAmt.getText();
		String expTotalQuantityInHeader="75.00";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchAdjustQtyAmt));
		String actAdjustQuantity=batchAdjustQtyAmt.getText();
		String expAdjustQuantity="75.00";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchBalanceAmt));
		String actBalance=batchBalanceAmt.getText();
		String expBalance="0.00";
		
		
		int RowCount1 =batchPopupRow1Data.size();
		ArrayList<String> arrayList1=new ArrayList<String>();
		for(int i=0 ; i<RowCount1; i++)
		{
			String data =batchPopupRow1Data.get(i).getText();
			if(!data.isEmpty())
				arrayList1.add(data);
		}
		
		String actRow1Data=arrayList1.toString();
		String expRow1Data="[1, B2, 0.75, 72, "+expiryDate+", 100.00, 72.00, "+presentDate+"]";
		
		System.out.println("actRow1Data   :"+actRow1Data);
		System.out.println("expRow1Data   :"+expRow1Data);
		
		
		int RowCount2 =batchPopupRow2Data.size();
		ArrayList<String> arrayList2=new ArrayList<String>();
		for(int i=0 ; i<RowCount2; i++)
		{
			String data =batchPopupRow2Data.get(i).getText();
			if(!data.isEmpty())
				arrayList2.add(data);
		}
		
		String actRow2Data=arrayList2.toString();
		String expRow2Data="[2, B3, 1.00, 96, "+expiryDate+", 100.00, 3.00, "+presentDate+"]";
		
		System.out.println("actRow2Data   :"+actRow2Data);
		System.out.println("expRow2Data   :"+expRow2Data);
		
		
		/*int RowCount3 =batchPopupRow3Data.size();
		ArrayList<String> arrayList3=new ArrayList<String>();
		for(int i=0 ; i<RowCount3; i++)
		{
			String data =batchPopupRow3Data.get(i).getText();
			if(!data.isEmpty())
				arrayList3.add(data);
		}
		
		String actRow3Data=arrayList3.toString();
		String expRow3Data="[3, B3, 2.00, "+expiryDate+", 100.00, 0.00, "+presentDate+"]";
		
		System.out.println("actRow3Data   :"+actRow3Data);
		System.out.println("expRow3Data   :"+expRow3Data);	*/	

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalQuantity));
		String actTotalQuantity = batchTotalQuantity.getText();
		String expTotalQuantity = "1.75";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalAdjustedQty));
		String actTotalQuantityAdjusted = batchTotalAdjustedQty.getText();
		String expTotalQuantityAdjusted = "75.00";
		

		
		System.out.println("Item Name               : "+actItemName               +"  value expected  "+expItemName);
		System.out.println("Total Quantity          : "+actTotalQuantityInHeader  +"  value expected  "+expTotalQuantityInHeader);
		System.out.println("Adjust Quantity         : "+actAdjustQuantity         +"  value expected  "+expAdjustQuantity);
		System.out.println("Balance                 : "+actBalance                +"  value expected  "+expBalance);
		System.out.println("Total Quantity          : "+actTotalQuantity          +"  value expected  "+expTotalQuantity);
		System.out.println("Total Quantity Adjusted : "+actTotalQuantityAdjusted  +"  value expected  "+expTotalQuantityAdjusted);
		
		
	
		
		ClickUsingJs(batchOkIcon);
		

		Thread.sleep(3500);
	

		if(actItemName.equalsIgnoreCase(expItemName) && actTotalQuantityInHeader.equalsIgnoreCase(expTotalQuantityInHeader)
				&& actAdjustQuantity.equalsIgnoreCase(expAdjustQuantity) && actBalance.equalsIgnoreCase(expBalance) 
				&& actRow1Data.equalsIgnoreCase(expRow1Data) && actRow2Data.equalsIgnoreCase(expRow2Data)
				/*&& actRow3Data.equalsIgnoreCase(expRow3Data)*/
				&& actTotalQuantity.equalsIgnoreCase(expTotalQuantity) && actTotalQuantityAdjusted.equalsIgnoreCase(expTotalQuantityAdjusted)) 
		{
			
			return true;
		}
		else
		{
			
			return false;
		}
	}
	
	@FindBy(xpath = "//*[@id='id_transaction_entry_detail_table_body']/tr[5]/td[2]")
	public static WebElement select5thRow_1stColumn;
	
	@FindBy(xpath = "//*[@id='id_transaction_entry_detail_table_body']/tr[5]/td[6]")
	public static WebElement select5thRow_5thColumn;
	
	@FindBy(xpath = "//*[@id='id_transaction_entry_detail_table_body']/tr[5]/td[8]")
	public static WebElement select5thRow_7thColumn;
	
	public boolean checkBatchPopupRow5InShortageInStocksVoucher2Saving7Strips() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException
	{		
		
		
		click(select5thRow_1stColumn);
		click(enter_WarehouseTxt);	
		Thread.sleep(1500);
		tab(enter_WarehouseTxt);
		Thread.sleep(2000);
		
		click(enter_ItemTxt);
		enterText(enter_ItemTxt, "DOLO650");
		Thread.sleep(2000);
		tab(enter_ItemTxt);
		Thread.sleep(2000);
		
		clearValueFromTextBox(enter_UnitTxt);
		Thread.sleep(1200);
		enterText(enter_UnitTxt, "STRIPS");
		Thread.sleep(2000);
		tab(enter_UnitTxt);
		Thread.sleep(2000);
		
		click(select5thRow_5thColumn);
		click(enter_Quantity);
		enterText(enter_Quantity, "7");
		Thread.sleep(2000);
	

		click(select5thRow_7thColumn);
		click(enter_Rate);
		enterText(enter_Rate, "10");
		Thread.sleep(2000);
		tab(enter_Rate);
		Thread.sleep(2000);

		tab(enter_Gross);	

		Thread.sleep(3500);

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchItemName));
		String actItemName = batchItemName.getText();
		String expItemName = "DOLO650";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalQtyAmt));
		String actTotalQuantityInHeader=batchTotalQtyAmt.getText();
		String expTotalQuantityInHeader="7.00";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchAdjustQtyAmt));
		String actAdjustQuantity=batchAdjustQtyAmt.getText();
		String expAdjustQuantity="0.00";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchBalanceAmt));
		String actBalance=batchBalanceAmt.getText();
		String expBalance="7.00";
		
		
		DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
		Calendar exp=Calendar.getInstance();
		exp.add(Calendar.DATE, 5); 
		String expiryDate = df.format(exp.getTime());
		
		Calendar pre=Calendar.getInstance();
		String presentDate = df.format(pre.getTime());

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalQuantity));
		String actTotalQuantity = batchTotalQuantity.getText();
		String expTotalQuantity = "0.97";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalAdjustedQty));
		String actTotalQuantityAdjusted = batchTotalAdjustedQty.getText();
		String expTotalQuantityAdjusted = "0.00";
		

		System.out.println("Item Name               : "+actItemName               +"  value expected  "+expItemName);
		System.out.println("Total Quantity          : "+actTotalQuantityInHeader  +"  value expected  "+expTotalQuantityInHeader);
		System.out.println("Adjust Quantity         : "+actAdjustQuantity         +"  value expected  "+expAdjustQuantity);
		System.out.println("Balance                 : "+actBalance                +"  value expected  "+expBalance);
		System.out.println("Total Quantity          : "+actTotalQuantity          +"  value expected  "+expTotalQuantity);
		System.out.println("Total Quantity Adjusted : "+actTotalQuantityAdjusted  +"  value expected  "+expTotalQuantityAdjusted);
		
		
		
		int RowCount1 =batchPopupRow1Data.size();
		ArrayList<String> arrayList1=new ArrayList<String>();
		for(int i=0 ; i<RowCount1; i++)
		{
			String data =batchPopupRow1Data.get(i).getText();
			if(!data.isEmpty())
				arrayList1.add(data);
		}
		
		String actRow1Data=arrayList1.toString();
		String expRow1Data="[1, B3, 0.97, 7.7500000000000, "+expiryDate+", 100.00, 0, "+presentDate+"]";
		
		System.out.println("actRow1Data   :"+actRow1Data);
		System.out.println("expRow1Data   :"+expRow1Data);
		
		
		/*int RowCount2 =batchPopupRow2Data.size();
		ArrayList<String> arrayList2=new ArrayList<String>();
		for(int i=0 ; i<RowCount2; i++)
		{
			String data =batchPopupRow2Data.get(i).getText();
			if(!data.isEmpty())
				arrayList2.add(data);
		}
		
		String actRow2Data=arrayList2.toString();
		String expRow2Data="[2, B2, 2.00, 16.0000000000000, "+expiryDate+", 100.00, 0, "+presentDate+"]";
		
		System.out.println("actRow2Data   :"+actRow2Data);
		System.out.println("expRow2Data   :"+expRow2Data);
		
		
		int RowCount3 =batchPopupRow3Data.size();
		ArrayList<String> arrayList3=new ArrayList<String>();
		for(int i=0 ; i<RowCount3; i++)
		{
			String data =batchPopupRow3Data.get(i).getText();
			if(!data.isEmpty())
				arrayList3.add(data);
		}
		
		String actRow3Data=arrayList3.toString();
		String expRow3Data="[3, B3, 2.00, 16.0000000000000, "+expiryDate+", 100.00, 0, "+presentDate+"]";
		
		System.out.println("actRow3Data   :"+actRow3Data);
		System.out.println("expRow3Data   :"+expRow3Data);*/
		
		
		

		if(actItemName.equalsIgnoreCase(expItemName) && actTotalQuantityInHeader.equalsIgnoreCase(expTotalQuantityInHeader)
				&& actAdjustQuantity.equalsIgnoreCase(expAdjustQuantity) && actBalance.equalsIgnoreCase(expBalance) 
				&& actRow1Data.equalsIgnoreCase(expRow1Data) /*&& actRow2Data.equalsIgnoreCase(expRow2Data)
				&& actRow3Data.equalsIgnoreCase(expRow3Data)*/
				&& actTotalQuantity.equalsIgnoreCase(expTotalQuantity) 
				&& actTotalQuantityAdjusted.equalsIgnoreCase(expTotalQuantityAdjusted)) 
		{
			
			//excelReader.setCellData(xlfile, xlSheetName, 666, 8, resPass);
			return true;
		}
		else
		{
			//excelReader.setCellData(xlfile, xlSheetName, 666, 8, resFail);
			return false;
		}
	}
	
	
	public boolean checkSavingShortageInStockVoucher2Saving7StripsInRow5() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException
	{
		
		Thread.sleep(2500);
		
		/*int actBatchCount = batchPopupBatchNoList.size();
		int expBatchCount = 3;
		

		for (int i = 0; i < actBatchCount; i++) 
		{
			String data = batchPopupBatchNoList.get(i).getText();
			System.out.println(i+1+" : "+data);

			if (data.equalsIgnoreCase("B1")) 
			{
				getAction().doubleClick(batchPopupRowNosList.get(i)).build().perform();
				break;
			}
		}

		Thread.sleep(3500);*/
		
		
		ClickUsingJs(pickOnFifoBtn);
		
		Thread.sleep(4000);
		
		DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
		Calendar exp=Calendar.getInstance();
		exp.add(Calendar.DATE, 5); 
		String expiryDate = df.format(exp.getTime());
		
		Calendar pre=Calendar.getInstance();
		String presentDate = df.format(pre.getTime());

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchItemName));
		String actItemName = batchItemName.getText();
		String expItemName = "DOLO650";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalQtyAmt));
		String actTotalQuantityInHeader=batchTotalQtyAmt.getText();
		String expTotalQuantityInHeader="7.00";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchAdjustQtyAmt));
		String actAdjustQuantity=batchAdjustQtyAmt.getText();
		String expAdjustQuantity="7.00";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchBalanceAmt));
		String actBalance=batchBalanceAmt.getText();
		String expBalance="0.00";
		
		
		int RowCount1 =batchPopupRow1Data.size();
		ArrayList<String> arrayList1=new ArrayList<String>();
		for(int i=0 ; i<RowCount1; i++)
		{
			String data =batchPopupRow1Data.get(i).getText();
			if(!data.isEmpty())
				arrayList1.add(data);
		}
		
		String actRow1Data=arrayList1.toString();
		String expRow1Data="[1, B3, 0.97, 7.7500000000000, "+expiryDate+", 100.00, 7.00, "+presentDate+"]";
		
		System.out.println("actRow1Data   :"+actRow1Data);
		System.out.println("expRow1Data   :"+expRow1Data);
		
		/*
		int RowCount2 =batchPopupRow2Data.size();
		ArrayList<String> arrayList2=new ArrayList<String>();
		for(int i=0 ; i<RowCount2; i++)
		{
			String data =batchPopupRow2Data.get(i).getText();
			if(!data.isEmpty())
				arrayList2.add(data);
		}
		
		String actRow2Data=arrayList2.toString();
		String expRow2Data="[2, B2, 2.00, "+expiryDate+", 100.00, 0.00, "+presentDate+"]";
		
		System.out.println("actRow2Data   :"+actRow2Data);
		System.out.println("expRow2Data   :"+expRow2Data);
		
		
		int RowCount3 =batchPopupRow3Data.size();
		ArrayList<String> arrayList3=new ArrayList<String>();
		for(int i=0 ; i<RowCount3; i++)
		{
			String data =batchPopupRow3Data.get(i).getText();
			if(!data.isEmpty())
				arrayList3.add(data);
		}
		
		String actRow3Data=arrayList3.toString();
		String expRow3Data="[3, B3, 2.00, "+expiryDate+", 100.00, 0.00, "+presentDate+"]";
		
		System.out.println("actRow3Data   :"+actRow3Data);
		System.out.println("expRow3Data   :"+expRow3Data);	*/	

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalQuantity));
		String actTotalQuantity = batchTotalQuantity.getText();
		String expTotalQuantity = "0.97";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalAdjustedQty));
		String actTotalQuantityAdjusted = batchTotalAdjustedQty.getText();
		String expTotalQuantityAdjusted = "7.00";
		

		
		System.out.println("Item Name               : "+actItemName               +"  value expected  "+expItemName);
		System.out.println("Total Quantity          : "+actTotalQuantityInHeader  +"  value expected  "+expTotalQuantityInHeader);
		System.out.println("Adjust Quantity         : "+actAdjustQuantity         +"  value expected  "+expAdjustQuantity);
		System.out.println("Balance                 : "+actBalance                +"  value expected  "+expBalance);
		System.out.println("Total Quantity          : "+actTotalQuantity          +"  value expected  "+expTotalQuantity);
		System.out.println("Total Quantity Adjusted : "+actTotalQuantityAdjusted  +"  value expected  "+expTotalQuantityAdjusted);
		
		
	
		
		ClickUsingJs(batchOkIcon);
		

		Thread.sleep(3500);
	

		if(actItemName.equalsIgnoreCase(expItemName) && actTotalQuantityInHeader.equalsIgnoreCase(expTotalQuantityInHeader)
				&& actAdjustQuantity.equalsIgnoreCase(expAdjustQuantity) && actBalance.equalsIgnoreCase(expBalance) 
				&& actRow1Data.equalsIgnoreCase(expRow1Data) /*&& actRow2Data.equalsIgnoreCase(expRow2Data)
				&& actRow3Data.equalsIgnoreCase(expRow3Data)*/
				&& actTotalQuantity.equalsIgnoreCase(expTotalQuantity) && actTotalQuantityAdjusted.equalsIgnoreCase(expTotalQuantityAdjusted)) 
		{
			
			return true;
		}
		else
		{
			
			return false;
		}
	}
	
	@FindBy(xpath = "//*[@id='id_transaction_entry_detail_table_body']/tr[6]/td[2]")
	public static WebElement select6thRow_1stColumn;
	
	@FindBy(xpath = "//*[@id='id_transaction_entry_detail_table_body']/tr[6]/td[6]")
	public static WebElement select6thRow_5thColumn;
	
	@FindBy(xpath = "//*[@id='id_transaction_entry_detail_table_body']/tr[6]/td[8]")
	public static WebElement select6thRow_7thColumn;
	
	
	public boolean checkBatchPopupRow6InShortageInStocksVoucher2Saving9TabletsInRow6() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException
	{		
		
		
		click(select6thRow_1stColumn);
		click(enter_WarehouseTxt);	
		Thread.sleep(1500);
		tab(enter_WarehouseTxt);
		Thread.sleep(2000);
		
		click(enter_ItemTxt);
		enterText(enter_ItemTxt, "DOLO650");
		Thread.sleep(2000);
		tab(enter_ItemTxt);
		Thread.sleep(2000);
		
		clearValueFromTextBox(enter_UnitTxt);
		Thread.sleep(1200);
		enterText(enter_UnitTxt, "TABLETS");
		Thread.sleep(2000);
		tab(enter_UnitTxt);
		Thread.sleep(2000);
		
		click(select6thRow_5thColumn);
		click(enter_Quantity);
		enterText(enter_Quantity, "9");
		Thread.sleep(2000);
	

		click(select6thRow_7thColumn);
		click(enter_Rate);
		enterText(enter_Rate, "10");
		Thread.sleep(2000);
		tab(enter_Rate);
		Thread.sleep(2000);

		tab(enter_Gross);	

		Thread.sleep(3500);

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchItemName));
		String actItemName = batchItemName.getText();
		String expItemName = "DOLO650";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalQtyAmt));
		String actTotalQuantityInHeader=batchTotalQtyAmt.getText();
		String expTotalQuantityInHeader="9.00";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchAdjustQtyAmt));
		String actAdjustQuantity=batchAdjustQtyAmt.getText();
		String expAdjustQuantity="0.00";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchBalanceAmt));
		String actBalance=batchBalanceAmt.getText();
		String expBalance="9.00";
		
		
		DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
		Calendar exp=Calendar.getInstance();
		exp.add(Calendar.DATE, 5); 
		String expiryDate = df.format(exp.getTime());
		
		Calendar pre=Calendar.getInstance();
		String presentDate = df.format(pre.getTime());

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalQuantity));
		String actTotalQuantity = batchTotalQuantity.getText();
		String expTotalQuantity = "0.09";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalAdjustedQty));
		String actTotalQuantityAdjusted = batchTotalAdjustedQty.getText();
		String expTotalQuantityAdjusted = "0.00";
		

		System.out.println("Item Name               : "+actItemName               +"  value expected  "+expItemName);
		System.out.println("Total Quantity          : "+actTotalQuantityInHeader  +"  value expected  "+expTotalQuantityInHeader);
		System.out.println("Adjust Quantity         : "+actAdjustQuantity         +"  value expected  "+expAdjustQuantity);
		System.out.println("Balance                 : "+actBalance                +"  value expected  "+expBalance);
		System.out.println("Total Quantity          : "+actTotalQuantity          +"  value expected  "+expTotalQuantity);
		System.out.println("Total Quantity Adjusted : "+actTotalQuantityAdjusted  +"  value expected  "+expTotalQuantityAdjusted);
		
		
		
		int RowCount1 =batchPopupRow1Data.size();
		ArrayList<String> arrayList1=new ArrayList<String>();
		for(int i=0 ; i<RowCount1; i++)
		{
			String data =batchPopupRow1Data.get(i).getText();
			if(!data.isEmpty())
				arrayList1.add(data);
		}
		
		String actRow1Data=arrayList1.toString();
		String expRow1Data="[1, B3, 0.09, 9, "+expiryDate+", 100.00, 0, "+presentDate+"]";
		
		System.out.println("actRow1Data   :"+actRow1Data);
		System.out.println("expRow1Data   :"+expRow1Data);
		
		
		/*int RowCount2 =batchPopupRow2Data.size();
		ArrayList<String> arrayList2=new ArrayList<String>();
		for(int i=0 ; i<RowCount2; i++)
		{
			String data =batchPopupRow2Data.get(i).getText();
			if(!data.isEmpty())
				arrayList2.add(data);
		}
		
		String actRow2Data=arrayList2.toString();
		String expRow2Data="[2, B2, 2.00, 16.0000000000000, "+expiryDate+", 100.00, 0, "+presentDate+"]";
		
		System.out.println("actRow2Data   :"+actRow2Data);
		System.out.println("expRow2Data   :"+expRow2Data);
		
		
		int RowCount3 =batchPopupRow3Data.size();
		ArrayList<String> arrayList3=new ArrayList<String>();
		for(int i=0 ; i<RowCount3; i++)
		{
			String data =batchPopupRow3Data.get(i).getText();
			if(!data.isEmpty())
				arrayList3.add(data);
		}
		
		String actRow3Data=arrayList3.toString();
		String expRow3Data="[3, B3, 2.00, 16.0000000000000, "+expiryDate+", 100.00, 0, "+presentDate+"]";
		
		System.out.println("actRow3Data   :"+actRow3Data);
		System.out.println("expRow3Data   :"+expRow3Data);*/
		
		
		

		if(actItemName.equalsIgnoreCase(expItemName) && actTotalQuantityInHeader.equalsIgnoreCase(expTotalQuantityInHeader)
				&& actAdjustQuantity.equalsIgnoreCase(expAdjustQuantity) && actBalance.equalsIgnoreCase(expBalance) 
				&& actRow1Data.equalsIgnoreCase(expRow1Data) /*&& actRow2Data.equalsIgnoreCase(expRow2Data)
				&& actRow3Data.equalsIgnoreCase(expRow3Data)*/
				&& actTotalQuantity.equalsIgnoreCase(expTotalQuantity) 
				&& actTotalQuantityAdjusted.equalsIgnoreCase(expTotalQuantityAdjusted)) 
		{
			
			//excelReader.setCellData(xlfile, xlSheetName, 666, 8, resPass);
			return true;
		}
		else
		{
			//excelReader.setCellData(xlfile, xlSheetName, 666, 8, resFail);
			return false;
		}
	}
	
	public boolean checkSavingShortageInStockVoucher2Saving9TabletsInRow6() throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException
	{
		
		Thread.sleep(2500);
		
		/*int actBatchCount = batchPopupBatchNoList.size();
		int expBatchCount = 3;
		

		for (int i = 0; i < actBatchCount; i++) 
		{
			String data = batchPopupBatchNoList.get(i).getText();
			System.out.println(i+1+" : "+data);

			if (data.equalsIgnoreCase("B1")) 
			{
				getAction().doubleClick(batchPopupRowNosList.get(i)).build().perform();
				break;
			}
		}

		Thread.sleep(3500);*/
		
		
		ClickUsingJs(pickOnFifoBtn);
		
		Thread.sleep(4000);
		
		DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
		Calendar exp=Calendar.getInstance();
		exp.add(Calendar.DATE, 5); 
		String expiryDate = df.format(exp.getTime());
		
		Calendar pre=Calendar.getInstance();
		String presentDate = df.format(pre.getTime());

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchItemName));
		String actItemName = batchItemName.getText();
		String expItemName = "DOLO650";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalQtyAmt));
		String actTotalQuantityInHeader=batchTotalQtyAmt.getText();
		String expTotalQuantityInHeader="9.00";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchAdjustQtyAmt));
		String actAdjustQuantity=batchAdjustQtyAmt.getText();
		String expAdjustQuantity="9.00";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchBalanceAmt));
		String actBalance=batchBalanceAmt.getText();
		String expBalance="0.00";
		
		
		int RowCount1 =batchPopupRow1Data.size();
		ArrayList<String> arrayList1=new ArrayList<String>();
		for(int i=0 ; i<RowCount1; i++)
		{
			String data =batchPopupRow1Data.get(i).getText();
			if(!data.isEmpty())
				arrayList1.add(data);
		}
		
		String actRow1Data=arrayList1.toString();
		String expRow1Data="[1, B3, 0.09, 9, "+expiryDate+", 100.00, 9.00, "+presentDate+"]";
		
		System.out.println("actRow1Data   :"+actRow1Data);
		System.out.println("expRow1Data   :"+expRow1Data);
		
		
		/*int RowCount2 =batchPopupRow2Data.size();
		ArrayList<String> arrayList2=new ArrayList<String>();
		for(int i=0 ; i<RowCount2; i++)
		{
			String data =batchPopupRow2Data.get(i).getText();
			if(!data.isEmpty())
				arrayList2.add(data);
		}
		
		String actRow2Data=arrayList2.toString();
		String expRow2Data="[2, B2, 2.00, "+expiryDate+", 100.00, 0.00, "+presentDate+"]";
		
		System.out.println("actRow2Data   :"+actRow2Data);
		System.out.println("expRow2Data   :"+expRow2Data);
		
		
		int RowCount3 =batchPopupRow3Data.size();
		ArrayList<String> arrayList3=new ArrayList<String>();
		for(int i=0 ; i<RowCount3; i++)
		{
			String data =batchPopupRow3Data.get(i).getText();
			if(!data.isEmpty())
				arrayList3.add(data);
		}
		
		String actRow3Data=arrayList3.toString();
		String expRow3Data="[3, B3, 2.00, "+expiryDate+", 100.00, 0.00, "+presentDate+"]";
		
		System.out.println("actRow3Data   :"+actRow3Data);
		System.out.println("expRow3Data   :"+expRow3Data);	*/	

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalQuantity));
		String actTotalQuantity = batchTotalQuantity.getText();
		String expTotalQuantity = "0.09";
		

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(batchTotalAdjustedQty));
		String actTotalQuantityAdjusted = batchTotalAdjustedQty.getText();
		String expTotalQuantityAdjusted = "9.00";
		

		
		System.out.println("Item Name               : "+actItemName               +"  value expected  "+expItemName);
		System.out.println("Total Quantity          : "+actTotalQuantityInHeader  +"  value expected  "+expTotalQuantityInHeader);
		System.out.println("Adjust Quantity         : "+actAdjustQuantity         +"  value expected  "+expAdjustQuantity);
		System.out.println("Balance                 : "+actBalance                +"  value expected  "+expBalance);
		System.out.println("Total Quantity          : "+actTotalQuantity          +"  value expected  "+expTotalQuantity);
		System.out.println("Total Quantity Adjusted : "+actTotalQuantityAdjusted  +"  value expected  "+expTotalQuantityAdjusted);
		
		
	
		
		ClickUsingJs(batchOkIcon);
		

		Thread.sleep(3500);
		
		click(vouchersaveBtn);
	

		Thread.sleep(1000);	
		
		String expMessage1= "Voucher saved successfully";
		String expMessage2= ": 2";
		
		String actMessage = checkValidationMessage(expMessage1);	
		
	   
	   
	   System.out.println("SavingMessage  :  "+actMessage +" Value Expected : "+expMessage1+" "+expMessage2);
	   
	   

		Thread.sleep(2000);

		if(actMessage.startsWith(expMessage1) && actMessage.endsWith(expMessage2)
				&& actItemName.equalsIgnoreCase(expItemName) && actTotalQuantityInHeader.equalsIgnoreCase(expTotalQuantityInHeader)
				&& actAdjustQuantity.equalsIgnoreCase(expAdjustQuantity) && actBalance.equalsIgnoreCase(expBalance) 
				&& actRow1Data.equalsIgnoreCase(expRow1Data) /*&& actRow2Data.equalsIgnoreCase(expRow2Data)
				&& actRow3Data.equalsIgnoreCase(expRow3Data)*/
				&& actTotalQuantity.equalsIgnoreCase(expTotalQuantity) 
				&& actTotalQuantityAdjusted.equalsIgnoreCase(expTotalQuantityAdjusted)) 
		{
			click(new_CloseBtn);
			Thread.sleep(1500);
			click(voucherhomeCloseBtn);
			
			return true;
		}
		else
		{
			click(new_CloseBtn);
			Thread.sleep(1500);
			click(voucherhomeCloseBtn);
			
			return false;
		}
	}
	
	public boolean checkLogout()throws EncryptedDocumentException, InvalidFormatException, IOException, InterruptedException 
	{
		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(userNameDisplayLogo));
		userNameDisplayLogo.click();
		Thread.sleep(300);
		ClickUsingJs(logoutOption);		
	
		Thread.sleep(2000);

		System.out.println("Logout  Successfully");

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(username));
		boolean actUserName = username.isDisplayed();
		boolean expUserName = true;

		getFluentWebDriverWait().until(ExpectedConditions.elementToBeClickable(password));
		boolean actPassword = password.isDisplayed();
		boolean expPassword = true;

		System.out.println("*************************CheckLogout***************************");

		System.out.println("UserName is Displaying : " + actUserName + "  Value Expected  " + expUserName);
		System.out.println("Password is Displaying : " + actPassword + "  Value Expected  " + expPassword);

		if (actUserName == expUserName && actPassword == expPassword) {
			return true;
		} else {
			return false;
		}
	}

}
