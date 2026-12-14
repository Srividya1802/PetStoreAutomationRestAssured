package api.utilities;

import java.io.IOException;
import org.testng.annotations.DataProvider;


public class DataProviders {

	// DataProvider 1: Reads ALL rows and columns from Userdata.xlsx (used for POST requests)
	@DataProvider(name = "Data")
	public String[][] getAllData() throws IOException {
		// Dynamic path pointing to Userdata.xlsx inside the project's testData folder
		String path = System.getProperty("user.dir") + "//testData//Userdata.xlsx";
		XLUtility xl = new XLUtility(path);

		// Get total data rows (excluding header row 0) and total columns from Sheet1
		int rownum = xl.getRowCount("Sheet1");  //sheet name
		int colcount = xl.getCellCount("Sheet1", 1); //sheet name and row number

		// Create a 2D String array matching the exact dimensions of the Excel data
		String apidata[][] = new String[rownum][colcount];

		// Outer loop iterates through data rows (starts at 1 to skip row 0 headers)
		for (int i = 1; i <= rownum; i++) {
			// Inner loop iterates through all columns (starts at index 0)
			for (int j = 0; j < colcount; j++) {
				// Store cell data into 0-based array index [i - 1][j]
				apidata[i - 1][j] = xl.getCellData("Sheet1", i, j);
			}
		}

		// Return the populated 2D array to the TestNG @Test method
		return apidata;
	}

	// DataProvider 2: Reads ONLY the UserName column (used for GET / DELETE requests)
	@DataProvider(name = "UserNames")
	public String[] getUserNames() throws IOException {
		String path = System.getProperty("user.dir") + "//testData//Userdata.xlsx";
		XLUtility xl = new XLUtility(path);

		// Get total data rows from Sheet1
		int rownum = xl.getRowCount("Sheet1");

		// Create a 1D String array to hold all usernames
		String apidata[] = new String[rownum];

		// Loop through each data row and read column index 1 (UserName)
		for (int i = 1; i <= rownum; i++) {
			apidata[i - 1] = xl.getCellData("Sheet1", i, 1);
		}

		// Return the 1D array of usernames to the TestNG @Test method
		return apidata;
	}
}
