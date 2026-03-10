package com.OrganisationPage;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.crm.advanceProjectGenericLibrary.BaseClass;
import com.crm.advanceProjectGenericLibrary.FileUtility;
import com.crm.advanceProjectGenericLibrary.ListenerImplementation;
import com.crm.advanceProjectGenericLibrary.SeleniumUtility;

import ObjectRepositoryPOM.HomePage;
import ObjectRepositoryPOM.OrganisationPage;


@Listeners(ListenerImplementation.class)
public class CreateOrganisation extends BaseClass{
	
	@Test
	
	public void creatingOrganisation() throws EncryptedDocumentException, IOException, InterruptedException {
	HomePage hp = new HomePage(driver);
	hp.getOrganizationsLink().click();
	OrganisationPage op = new OrganisationPage(driver);
	op.getPlusicon().click();
	FileUtility f = new FileUtility();
	String Expected = "Creating New Organization";
	String Actual = driver.findElement(By.xpath("//span[text()='Creating New Organization']")).getText();
	
	SoftAssert S1 = new SoftAssert();
	S1.assertEquals(Actual, Expected);
	Reporter.log("validation successfull", true);
	
	String name = f.readDataFromExcelFile("OrganisationData", 1, 1);
	op.getOrgname().sendKeys(name);
	String email = f.readDataFromExcelFile("OrganisationData", 1, 2);
	op.getEmailtbx().sendKeys(email);
	WebElement industry = op.getIndustrydropdown();
	SeleniumUtility s = new SeleniumUtility();
	s.selectOptionFromDropdown(industry, "Engineering");
	String billingaddress1 = f.readDataFromExcelFile("OrganisationData", 1, 3);
			op.getBillingaddress().sendKeys(billingaddress1);
	String billingCity = f.readDataFromExcelFile("OrganisationData", 1, 5);
			op.getBillingcity().sendKeys(billingCity);
	String billingstate = f.readDataFromExcelFile("OrganisationData", 1, 7);
			op.getBillingstate().sendKeys(billingstate);
	String billingCountry = f.readDataFromExcelFile("OrganisationData", 1, 6);
			op.getBillingCountry().sendKeys(billingCountry);
	String shippingcity = f.readDataFromExcelFile("OrganisationData", 1, 8);
	Assert.fail();  //used to fail script
			op.getShippingcity().sendKeys(shippingcity);
	String shippingstate = f.readDataFromExcelFile("OrganisationData", 1, 9);
			op.getShippingstate().sendKeys(shippingstate);
	String shippingcountry = f.readDataFromExcelFile("OrganisationData", 1, 10);
			op.getShippingcountry().sendKeys(shippingcountry);
			Thread.sleep(2000);
			op.getSavebutton().click();
			
			S1.assertAll();
			
	
	
	

}
}