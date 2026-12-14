package api.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class XLUtility {

	// Streams to read from and write to the Excel file
	public FileInputStream fi;
	public FileOutputStream fo;

	// Apache POI objects representing the workbook, sheet, row, cell, and formatting
	public XSSFWorkbook workbook;
	public XSSFSheet sheet;
	public XSSFRow row;
	public XSSFCell cell;
	public CellStyle style;

	// Stores the file path of the Excel workbook
	String path;

	// Constructor: receives the Excel file path when creating an XLUtility object
	public XLUtility(String path) {
		this.path = path;
	}

	// Returns the total number of rows (excluding the header row at index 0)
	public int getRowCount(String sheetName) throws IOException {
		fi = new FileInputStream(path);           // Open the Excel file in read mode
		workbook = new XSSFWorkbook(fi);          // Load the workbook from the input stream
		sheet = workbook.getSheet(sheetName);     // Access the specified worksheet by name
		int rowcount = sheet.getLastRowNum();     // Get the index of the last non-empty row
		workbook.close();                         // Close the workbook to free memory
		fi.close();                               // Close the input stream
		return rowcount;
	}

	// Returns the total number of cells (columns) in a specific row
	public int getCellCount(String sheetName, int rownum) throws IOException {
		fi = new FileInputStream(path);
		workbook = new XSSFWorkbook(fi);
		sheet = workbook.getSheet(sheetName);
		row = sheet.getRow(rownum);               // Access the specified row
		int cellcount = row.getLastCellNum();     // Get total number of cells in that row
		workbook.close();
		fi.close();
		return cellcount;
	}

	// Reads the value from a specific cell and returns it as a String
	public String getCellData(String sheetName, int rownum, int colnum) throws IOException {
		fi = new FileInputStream(path);
		workbook = new XSSFWorkbook(fi);
		sheet = workbook.getSheet(sheetName);
		row = sheet.getRow(rownum);
		cell = row.getCell(colnum);               // Access the target cell

		// DataFormatter safely converts any cell type (numeric, string, boolean) into a String
		DataFormatter formatter = new DataFormatter();
		String data;
		try {
			data = formatter.formatCellValue(cell); // Extract formatted cell text
		} catch (Exception e) {
			data = "";                              // Return empty string if the cell is null/blank
		}
		workbook.close();
		fi.close();
		return data;
	}

	// Writes a String value into a specific cell (creates file, sheet, or row if missing)
	public void setCellData(String sheetName, int rownum, int colnum, String data) throws IOException {
		File xlfile = new File(path);
		if (!xlfile.exists()) {                     // Create a new workbook if the file doesn't exist yet
			workbook = new XSSFWorkbook();
			fo = new FileOutputStream(path);
			workbook.write(fo);
		}

		fi = new FileInputStream(path);
		workbook = new XSSFWorkbook(fi);

		if (workbook.getSheetIndex(sheetName) == -1) // Create the sheet if it doesn't exist
			workbook.createSheet(sheetName);
		sheet = workbook.getSheet(sheetName);

		if (sheet.getRow(rownum) == null)            // Create the row if it doesn't exist
			sheet.createRow(rownum);
		row = sheet.getRow(rownum);

		cell = row.createCell(colnum);               // Create or overwrite the target cell
		cell.setCellValue(data);                     // Write the new value into the cell
		fo = new FileOutputStream(path);             // Open the file in write mode
		workbook.write(fo);                          // Save changes to the Excel file
		workbook.close();
		fi.close();
		fo.close();
	}

	// Fills a cell's background with green (useful for marking PASSED test cases)
	public void fillGreenColor(String sheetName, int rownum, int colnum) throws IOException {
		fi = new FileInputStream(path);
		workbook = new XSSFWorkbook(fi);
		sheet = workbook.getSheet(sheetName);

		row = sheet.getRow(rownum);
		cell = row.getCell(colnum);

		style = workbook.createCellStyle();
		style.setFillForegroundColor(IndexedColors.GREEN.getIndex());
		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

		cell.setCellStyle(style);                    // Apply green fill style to the cell
		fo = new FileOutputStream(path);
		workbook.write(fo);
		workbook.close();
		fi.close();
		fo.close();
	}

	// Fills a cell's background with red (useful for marking FAILED test cases)
	public void fillRedColor(String sheetName, int rownum, int colnum) throws IOException {
		fi = new FileInputStream(path);
		workbook = new XSSFWorkbook(fi);
		sheet = workbook.getSheet(sheetName);
		row = sheet.getRow(rownum);
		cell = row.getCell(colnum);

		style = workbook.createCellStyle();
		style.setFillForegroundColor(IndexedColors.RED.getIndex());
		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

		cell.setCellStyle(style);                    // Apply red fill style to the cell
		fo = new FileOutputStream(path);
		workbook.write(fo);
		workbook.close();
		fi.close();
		fo.close();
	}
}
