package com.artoftesting.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ex1 {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		 FileInputStream fileInputStream = new FileInputStream(new File("D:\\ArtOfTestingAutomationFramework-master\\testData\\loginTestData.xlsx"));
	        Workbook workbook = new XSSFWorkbook(fileInputStream);

	        // Get the first sheet
	        Sheet sheet = workbook.getSheetAt(0);

	        // Iterate over rows
	        for (Row row : sheet) {
	            // Iterate over cells in the current row
	            for (Cell cell : row) {
	                // Use a switch statement on cell type
	                switch (cell.getCellType()) {
	                    case STRING:
	                        // Handle string value
	                        System.out.println("String value: " + cell.getStringCellValue());
	                        break;
	                    case NUMERIC:
	                        // Handle numeric value
	                        if (DateUtil.isCellDateFormatted(cell)) {
	                            // Handle dates if the cell is formatted as date
	                            System.out.println("Date value: " + cell.getDateCellValue());
	                        } else {
	                            // Handle general numeric values
	                            System.out.println("Numeric value: " + cell.getNumericCellValue());
	                        }
	                        break;
	                    case BOOLEAN:
	                        // Handle boolean value
	                        System.out.println("Boolean value: " + cell.getBooleanCellValue());
	                        break;
	                    case FORMULA:
	                        // Handle formula cells (this gives the formula itself)
	                        System.out.println("Formula cell: " + cell.getCellFormula());
	                        break;
	                    default:
	                        // Handle unknown or empty cells (optional)
	                        System.out.println("Unknown or empty cell");
	                        break;
	                }
	            }
	        }

	        // Close the workbook and file input stream
	        workbook.close();
	        fileInputStream.close();
	    }
	}
	
	
	


