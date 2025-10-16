package org.java;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Mthds {
public static WebDriver driver;
public static Workbook book;
public static FileInputStream fi;
	
	public static void test1() {
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.amazon.in/");}
public static void passkey(WebElement element, String value) {
		element.sendKeys(value);
	}
public static String path(String excel, int rowval, int cellval ) {
	File f = new File ("C:\\Users\\ABI\\eclipse-workspace\\Junit\\src\\test\\resources\\ME.xlsx");
	try {
	  fi = new FileInputStream(f);
	} catch (FileNotFoundException e) {
	}
    try {
		book = new XSSFWorkbook(fi);
	} catch (IOException e) {
	}
	Sheet sheet = book.getSheet(excel);
	Row row = sheet.getRow(rowval);
	Cell cell = row.getCell(cellval);
	return excel;
	}
	
}
