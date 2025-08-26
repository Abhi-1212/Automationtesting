package com.artoftesting.util;

import java.io.FileInputStream;
import java.util.LinkedHashMap;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public abstract class ExcelTestdata {
	public static String da1;
	public static String kk1;
	public static LinkedHashMap<String, String> mapdata = new LinkedHashMap<String, String>();

	public static String ExcelDataHeader(String getdata) throws Exception {
		String filePath = "D:\\ArtOfTestingAutomationFramework-master\\testData\\loginTestData.xlsx";
		FileInputStream fis = new FileInputStream(filePath);
		Workbook workbook = new XSSFWorkbook(fis);
		try {
			// Read the first sheet
			Sheet sheet = workbook.getSheet("loginSheet");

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
						// System.out.println("Key Cell value is" + keycelldata);

						Cell valueCell = sheet.getRow(i + 1).getCell(j);
						// System.out.println(i);

						// String keyvaluedata = valueCell.getStringCellValue();
						// System.out.println("Cell value is" + keyvaluedata);
						// valueCell.getStringCellValue();

						switch (valueCell.getCellType()) {
						case STRING:
							// Handle string value
							System.out.println("String value: " + valueCell.getStringCellValue());
							mapdata.put(keycelldata, valueCell.getStringCellValue());
							break;
						case NUMERIC:
							// Handle numeric value
							if (DateUtil.isCellDateFormatted(valueCell)) {
								// Handle dates if the cell is formatted as date
								System.out.println("Date value: " + valueCell.getDateCellValue());
								mapdata.put(keycelldata, valueCell.getDateCellValue().toString());
							} else {
								// Handle general numeric values
								System.out.println("Numeric value: " + valueCell.getNumericCellValue());
								mapdata.put(keycelldata, String.valueOf(valueCell.getNumericCellValue()));
							}
							break;
						case BOOLEAN:
							// Handle boolean value
							System.out.println("Boolean value: " + valueCell.getBooleanCellValue());
							mapdata.put(keycelldata, String.valueOf(valueCell.getBooleanCellValue()));
							break;
						case FORMULA:
							// Handle formula cells (this gives the formula itself)
							System.out.println("Formula cell: " + valueCell.getCellFormula());
							mapdata.put(keycelldata, String.valueOf(valueCell.getCellFormula()));
							break;
						default:
							// Handle unknown or empty cells (optional)
							System.out.println("Unknown or empty cell");
							break;
						}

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
					System.out.println("No 'Y' value is present in Row" + i);
				}

			}
		}

		catch (Exception e) {
			e.printStackTrace();
		}
		return da1;

	}
}
