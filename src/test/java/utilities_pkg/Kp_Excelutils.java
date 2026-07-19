package utilities_pkg;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Kp_Excelutils 
{
	public static Object[][] getTestData(String filePath, String sheetName) throws Exception
	{
		FileInputStream fis = new FileInputStream(filePath); //reads excel path
		XSSFWorkbook workbook = new XSSFWorkbook(fis); //gets excel workbook
		XSSFSheet sheet = workbook.getSheet(sheetName);   //to get the sheet
		
		int rows = sheet.getLastRowNum(); //automatically excludes the header only the rows with values get counted    (row number counted from 1)
		int cols = sheet.getRow(0).getLastCellNum();
		
		System.out.println("Rows: " + rows);
		System.out.println("Columns: "+ cols);
		
		Object[][] data = new Object[rows][cols];   //data is an object array user defined
		//create 2D object array, it can store multiple rows and columns
		DataFormatter formatter = new DataFormatter();  //converts all cell values to String format
		
		for(int i = 1; i <= rows; i++)   //1 to rows
		{
			for(int j = 0; j < cols; j++)
			{
				data[i-1][j] = formatter.formatCellValue(sheet.getRow(i).getCell(j));
				
			}
		}
		
		workbook.close();
		fis.close();
		
		return data;
		
	}
}
