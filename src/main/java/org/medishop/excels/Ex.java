package org.medishop.excels;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.PublicKey;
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

	private static String getValue(Row row, int cellIndex, DataFormatter dataFormatter) {

		return dataFormatter.formatCellValue(row.getCell(cellIndex, Row.MissingCellPolicy.RETURN_BLANK_AS_NULL));
	}

	private static String formatText(String text) {
		if (text == null || text.isBlank()) {
			return "Not Provided";
		}
		StringBuilder stringBuilder = new StringBuilder();
		String[] lines = text.replace("\r\n", "\n").replace("\r", "\n").split("\n");
		for (String line : lines) {
			String trimmedLineString = line.trim();
			if (!trimmedLineString.isEmpty()) {
				stringBuilder.append(trimmedLineString).append(System.lineSeparator());
			}
		}
		return stringBuilder.toString().trim();
	}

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
		if (headedRow == null || dataRow == null) {
			System.out.println("Required row not found!");
			return;
		}
		DataFormatter dataFormatter = new DataFormatter();
		for (int i = 1; i <= sheet.getLastRowNum(); i++) {
			XSSFRow row = sheet.getRow(i);
			if (row == null) {
				continue;
			}
			String testcaseId = dataFormatter.formatCellValue(row.getCell(0));
			if (testcaseId.startsWith("TC_")) {
				dataRow = row;
				break;

			}
		}
		if (dataRow == null) {
			System.out.println("Test case row not found!");
			return;
		}
		TestCases testCases = new TestCases();
		testCases.setTestcaseId(getValue(dataRow, 0, dataFormatter));
		testCases.setTestScenario(getValue(dataRow, 1, dataFormatter));
		testCases.setTestCaseTitle(getValue(dataRow, 2, dataFormatter));
		testCases.setTestSteps(getValue(dataRow, 4, dataFormatter));
		testCases.setTestData(getValue(dataRow, 5, dataFormatter));
		System.out.println("=============TEST CASE DETAILS==========");
		System.out.println("Test Case ID:" + formatText(testCases.getTestcaseId()));
		System.out.println("Test Case Scenario:" + formatText(testCases.getTestScenario()));
		System.out.println("Test Case Title:" + formatText(testCases.getTestCaseTitle()));
		System.out.println("Test Case Steps:" + formatText(testCases.getTestSteps()));
		System.out.println("Test Case Data:" + formatText(testCases.getTestData()));
//		Map<String, String>testCaseData = new LinkedHashMap<>();
//		for(int i=0;i<headedRow.getLastCellNum();i++) {
//			Cell headerCell = headedRow.getCell(i);
//			Cell dataCell = dataRow.getCell(i);
//			String header = dataFormatter.formatCellValue(headerCell);
//			String value = dataFormatter.formatCellValue(dataCell);
//			testCaseData.put(header, value);
//		}
//		testCaseData.forEach((key,value)->{
//			System.out.println(key+":"+value);
//		});
//		
//		try {
//			workbook.close();
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
	}
}
