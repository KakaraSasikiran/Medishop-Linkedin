package org.medishop.excels;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Ex {
	public FileInputStream fileInputStream;
	String pathString = System.getProperty("user.dir") + "/src/main/java/org/medishop/excels/_MediShop_.xlsx";

	void main() {
		try {
			fileInputStream = new FileInputStream(pathString);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		XSSFWorkbook workbook = null;
		try {
			workbook = new XSSFWorkbook(fileInputStream);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		XSSFSheet sheet = workbook.getSheet("Product Details");
		System.out.println(sheet.getSheetName());
		XSSFRow headedRow = sheet.getRow(0);
		XSSFRow dataRow = sheet.getRow(1);
		if (headedRow==null||dataRow==null) {
			System.out.println("Required row not found!");
			return ;
		}
		DataFormatter dataFormatter = new DataFormatter();
		for(int i=1;i<=sheet.getLastRowNum();i++) {
			XSSFRow row = sheet.getRow(i);
			if (row==null) {
				continue;
			}
			String testcaseId = dataFormatter.formatCellValue(row.getCell(0));
			if (testcaseId.startsWith("TC_")) {
				dataRow = row;
				break;
				
			}
		}
		if (dataRow==null) {
			System.out.println("Test case row not found!");
			return ;
		}
		Map<String, String>testCaseData = new LinkedHashMap<>();
		for(int i=0;i<headedRow.getLastCellNum();i++) {
			Cell headerCell = headedRow.getCell(i);
			Cell dataCell = dataRow.getCell(i);
			String header = dataFormatter.formatCellValue(headerCell);
			String value = dataFormatter.formatCellValue(dataCell);
			testCaseData.put(header, value);
		}
		testCaseData.forEach((key,value)->{
			System.out.println(key+":"+value);
		});
		
		try {
			workbook.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
