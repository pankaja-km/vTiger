package com.crm.advanceProjectGenericLibrary;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FileUtility {
	
	public String readDataFromPropertyFile(String Key) throws IOException {
		FileInputStream fis = new FileInputStream(IpathConstants.propertyfile);
		Properties p = new Properties();
		p.load(fis);
		String data = p.getProperty(Key);
		return data;
	}
	
	
	public String readDataFromExcelFile(String Sheet, int row, int cell) throws EncryptedDocumentException, IOException {
		FileInputStream fis  = new FileInputStream(IpathConstants.excelpathfile);
		Workbook wb = WorkbookFactory.create(fis);
	String data = wb.getSheet(Sheet).getRow(row).getCell(cell).getStringCellValue();
	return data;
	}

}
