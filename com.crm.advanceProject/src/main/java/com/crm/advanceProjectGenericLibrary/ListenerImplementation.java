package com.crm.advanceProjectGenericLibrary;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.google.common.io.Files;

public class ListenerImplementation extends BaseClass implements ITestListener{
	public ExtentTest test;
	public ExtentReports report;
	JavaUtility j = new JavaUtility();

	@Override
	public void onTestStart(ITestResult result) {
		 String methodname = result.getName(); //gets method name
				 test=report.createTest(methodname);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		     String name = result.getName();
		     test.log(Status.PASS, name+ "Passed");
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String name = result.getName();
		test.log(Status.FAIL, name+ "Failed"); 
		
		String datStamp = j.getDateAndTime("dd-MM-yyyy dd-mm-ss");
		TakesScreenshot t = (TakesScreenshot)driver;
		File src = t.getScreenshotAs(OutputType.FILE);
		File dest = new File("./Screenshots/"+name+datStamp+".png");
		  try {
			Files.copy(src, dest);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String name = result.getName();
		test.log(Status.SKIP, name+ "Skipped"); 
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
         String dateAndTime = j.getDateAndTime("dd-MM-yyyy hh-mm-ss");
		ExtentSparkReporter reporter = new ExtentSparkReporter("./ExtentReports/report "+dateAndTime+".html");
		reporter.config().setDocumentTitle("Automation Title");
		reporter.config().setReportName("Vtiger application report");
		reporter.config().setTheme(Theme.DARK);
		
		report = new ExtentReports();
		report.attachReporter(reporter);  //attaches report
		
		report.setSystemInfo("url", "http://localhost:8888");
		report.setSystemInfo("OS", "Windows");
		report.setSystemInfo("Browser", "chrome");
		report.setSystemInfo("TestEngineer", "Pankaja");
	}

	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
	    report.flush(); //used to get the data 
	}

}
