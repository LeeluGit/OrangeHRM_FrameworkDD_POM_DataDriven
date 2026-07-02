package DataGenerrator;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;

public class DataGenerator {
	
	@DataProvider(name="Excel")
	public static Object[][] testDataGenrator() throws Exception
	{
		FileInputStream file = new FileInputStream("D:\\Eclipse_Java\\OrangeHRM_FrameworkDD_POM_DataDriven\\TestData\\Orange_HRM_TestData.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(file);
	    XSSFSheet sheet = workbook.getSheet("Login");
	    
	    int totalRows = sheet.getPhysicalNumberOfRows();
	     
	    Object[][] data = new Object[2][2];

	    for (int i = 1; i < totalRows-1; i++) {
	    	
	    	
	        data[i - 1][0] = sheet.getRow(i).getCell(0).getStringCellValue();
	        data[i - 1][1] = sheet.getRow(i).getCell(1).getStringCellValue();
		        
		        System.out.println(data[i - 1][0] + " | " + data[i - 1][1]);
		    }

		 //   workbook.close();
		 //   file.close();

		return data;
	}

}
