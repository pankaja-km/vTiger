package com.crm.advanceProjectGenericLibrary;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import ObjectRepositoryPOM.HomePage;
import ObjectRepositoryPOM.LoginPage;

public class BaseClass {
	
	public static WebDriver driver;
	FileUtility f = new FileUtility();
	SeleniumUtility s = new SeleniumUtility();
	
	
	//preconditions
	
	
	@BeforeSuite
	public void connectToDB() {
		Reporter.log("DB is connected", true);
	}
	
	@BeforeTest
	public void launchTheBrowser() throws IOException {
		driver = new ChromeDriver();
		s.maximizeBrowser(driver);
		s.implicitlyWait(driver);
		String URL = f.readDataFromPropertyFile("url");
		s.navigateToApplication(driver, URL);
		Reporter.log("Browser is launched", true);
	}
	
	@BeforeMethod
	public void loginToApplication() throws IOException {
		String un = f.readDataFromPropertyFile("username");
		LoginPage lp = new LoginPage(driver);
		lp.getUntbx().sendKeys(un);
		String ps = f.readDataFromPropertyFile("password");
		lp.getPstbx().sendKeys(ps);
		lp.getLgbtn().click();
		
		Reporter.log("Logged in successfull", true);
	}
	
	
	//postconditions
	@AfterMethod
	public void LogoutFromApplication() {
		HomePage hp = new HomePage(driver);
		WebElement element = hp.getProfileElement();
        s.mouseHover(driver, element);
	    hp.getSignoutlink().click();
		Reporter.log("Logged out successfully", true);
		
		
	}
	
	@AfterTest
	public void closeTheBrowser() {
		s.closeBroswer(driver);
		Reporter.log("closed the browser", true);
	}

}
