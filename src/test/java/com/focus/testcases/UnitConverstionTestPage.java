package com.focus.testcases;

import java.awt.AWTException;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.focus.Pages.UnitConversionPage;
import com.focus.base.BaseEngine;

public class UnitConverstionTestPage extends BaseEngine
{
	
	UnitConversionPage up;
	
	@Test(priority= 100)
	public void checkLogin() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		up=new UnitConversionPage(getDriver());
		Assert.assertEquals(up.checkLogin(),true);
	}
	
	@Test(priority= 101)
	public void checkExcessesInStocksVoucherForUnitConvertionScenario() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		up=new UnitConversionPage(getDriver());
		Assert.assertEquals(up.checkExcessesInStocksVoucherForUnitConvertionScenario(),true);
	}
	
	@Test(priority= 102)
	public void checkBatchPopupRow1InShortageInStocksVoucher1() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		up=new UnitConversionPage(getDriver());
		Assert.assertEquals(up.checkBatchPopupRow1InShortageInStocksVoucher1(),true);
	}
	
	@Test(priority= 103)
	public void checkSavingShortageInStockVoucher1ConsumingRow1() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		up=new UnitConversionPage(getDriver());
		Assert.assertEquals(up.checkSavingShortageInStockVoucher1ConsumingRow1(),true);
	}
	
	@Test(priority= 104)
	public void checkBatchPopupRow2InShortageInStocksVoucher1() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		up=new UnitConversionPage(getDriver());
		Assert.assertEquals(up.checkBatchPopupRow2InShortageInStocksVoucher1(),true);
	}
	
	@Test(priority= 105)
	public void checkSavingShortageInStockVoucher1ConsumingRow2() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		up=new UnitConversionPage(getDriver());
		Assert.assertEquals(up.checkSavingShortageInStockVoucher1ConsumingRow2(),true);
	}
	
	@Test(priority= 106)
	public void checkBatchPopupRow3InShortageInStocksVoucher1() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		up=new UnitConversionPage(getDriver());
		Assert.assertEquals(up.checkBatchPopupRow3InShortageInStocksVoucher1(),true);
	}
	
	@Test(priority= 107)
	public void checkSavingShortageInStockVoucher1ConsumingRow3() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		up=new UnitConversionPage(getDriver());
		Assert.assertEquals(up.checkSavingShortageInStockVoucher1ConsumingRow3(),true);
	}
	
	@Test(priority= 108)
	public void checkBatchPopupRow1InShortageInStocksVoucher2Save10Strips() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		up=new UnitConversionPage(getDriver());
		Assert.assertEquals(up.checkBatchPopupRow1InShortageInStocksVoucher2Save10Strips(),true);
	}
	
	@Test(priority= 109)
	public void checkSavingShortageInStockVoucher2Saving10Strips() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		up=new UnitConversionPage(getDriver());
		Assert.assertEquals(up.checkSavingShortageInStockVoucher2Saving10Strips(),true);
	}
	
	@Test(priority= 110)
	public void checkBatchPopupRow3InShortageInStocksVoucher2Saving75Tablets() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		up=new UnitConversionPage(getDriver());
		Assert.assertEquals(up.checkBatchPopupRow3InShortageInStocksVoucher2Saving75Tablets(),true);
	}
	
	@Test(priority= 111)
	public void checkSavingShortageInStockVoucher2Saving75TabletsInRow3() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		up=new UnitConversionPage(getDriver());
		Assert.assertEquals(up.checkSavingShortageInStockVoucher2Saving75TabletsInRow3(),true);
	}
	
	@Test(priority= 112)
	public void checkBatchPopupRow5InShortageInStocksVoucher2Saving7Strips() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		up=new UnitConversionPage(getDriver());
		Assert.assertEquals(up.checkBatchPopupRow5InShortageInStocksVoucher2Saving7Strips(),true);
	}
	
	@Test(priority= 113)
	public void checkSavingShortageInStockVoucher2Saving7StripsInRow5() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		up=new UnitConversionPage(getDriver());
		Assert.assertEquals(up.checkSavingShortageInStockVoucher2Saving7StripsInRow5(),true);
	}
	
	@Test(priority= 114)
	public void checkBatchPopupRow6InShortageInStocksVoucher2Saving9TabletsInRow6() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		up=new UnitConversionPage(getDriver());
		Assert.assertEquals(up.checkBatchPopupRow6InShortageInStocksVoucher2Saving9TabletsInRow6(),true);
	}
	
	@Test(priority= 115)
	public void checkSavingShortageInStockVoucher2Saving9TabletsInRow6() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		up=new UnitConversionPage(getDriver());
		Assert.assertEquals(up.checkSavingShortageInStockVoucher2Saving9TabletsInRow6(),true);
	}
	
	@Test(priority=201)
	public void checkLogout() throws NullPointerException, IOException, InterruptedException, EncryptedDocumentException, InvalidFormatException, AWTException 
	{
		up=new UnitConversionPage(getDriver());
		Assert.assertEquals(up.checkLogout(),true);
	} 

}
