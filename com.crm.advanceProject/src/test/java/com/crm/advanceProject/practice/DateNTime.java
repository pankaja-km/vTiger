package com.crm.advanceProject.practice;

import org.testng.Reporter;
import org.testng.annotations.Test;

import com.crm.advanceProjectGenericLibrary.JavaUtility;

public class DateNTime {
	
	@Test
	public void testDateAndTime() {
		JavaUtility j = new JavaUtility();
		String date = j.getDateAndTime("dd-MM-yyyy");
		Reporter.log(date, true);
		String time = j.getDateAndTime("hh-mm-ss");
		Reporter.log(time, true);
	
	
	
	}

}
