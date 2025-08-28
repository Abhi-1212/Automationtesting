package com.artoftesting.test;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.attribute.AclEntry;
import java.util.LinkedHashMap;
import java.util.Random;
import java.util.Scanner;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class exceptin {

	// ‪C:\Users\abhishek\Desktop\test123.xlsx

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub

		String filePath = "D:\\ArtOfTestingAutomationFramework-master\\testData\\loginTestData.xlsx";
		File f14 = new File(filePath);
		FileInputStream fis = new FileInputStream(f14);
		Workbook workbook = new XSSFWorkbook(fis);

		// Read the first sheet
		Sheet sheet = workbook.getSheetAt(0);

		int sheetrownumber = sheet.getLastRowNum();
		System.out.println("Total row is present" + sheetrownumber);

		for (int i = 0; i <= sheetrownumber; i++) {
			Row row1 = sheet.getRow(i);
			Cell cellvalu = row1.getCell(0);
			String cf = cellvalu.getStringCellValue();
			System.out.println("#######################" + cf);
			
			if(cf.equalsIgnoreCase("Y"))
			for (Row row : sheet) {
				// Assuming keys are in column 0 and values in column 1
				Cell keyCell = row.getCell(0);
				Cell valueCell = row.getCell(1);
				break;

			}
			else {
			
				System.out.println("All values are N in excell");
			}

		}
	}
}
