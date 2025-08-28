package com.artoftesting.test;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ree {
	public static String da1;
	public static String kk1;
	public static LinkedHashMap<String, String> mapdata = new LinkedHashMap<String, String>();

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
//String kk=loadExcelData("username");

		ExcelDataHeader("kkkk");

		// System.out.println("idsaidiadia++++++++++++++" + ExcelDataHeader("kkkk"));
	}

	public static String ExcelDataHeader(String getdata) throws Exception {
		String filePath = "D:\\ArtOfTestingAutomationFramework-master\\testData\\loginTestData.xlsx";
		FileInputStream fis = new FileInputStream(filePath);
		Workbook workbook = new XSSFWorkbook(fis);
		try {
			// Read the first sheet
			Sheet sheet = workbook.getSheetAt(0);

			int sheetrownumber = sheet.getLastRowNum();
			System.out.println("Total row is present" + sheetrownumber);
			int lastcolumn = sheet.getRow(0).getPhysicalNumberOfCells();

			for (int i = 0; i <= sheetrownumber; i++) {

				Cell cellvalu = sheet.getRow(i + 1).getCell(0);
				String cf = cellvalu.getStringCellValue();

//N
				if (cf.equalsIgnoreCase("Y"))

				{

					for (int j = 1; j < lastcolumn; j++) {

						// i=1
						Cell keyCell = sheet.getRow(0).getCell(j);

						String keycelldata = keyCell.getStringCellValue();
			//			System.out.println("Key Cell value is" + keycelldata);

						Cell valueCell = sheet.getRow(i + 1).getCell(j);
					//	System.out.println(i);
						String keyvaluedata = valueCell.getStringCellValue();
					//	System.out.println("Cell value is" + keyvaluedata);
						valueCell.getStringCellValue();

						mapdata.put(keycelldata, keyvaluedata);

					}

					da1 = mapdata.get(getdata);
					System.out.println("the key value is getting from excel is" + da1);
					if (da1 != null) {
						System.out.println("The value for key is" + da1);
					} else {
						System.out.println("The value for key is not present in excel");
					}

					// Assuming keys are in column 0 and values in column 1

					break;

				}

				else {
					System.out.println("No 'Y' value is present in Row"+i);
				}

			}
		}

		catch (Exception e) {
			e.printStackTrace();
		}
		return da1;

	}

}
