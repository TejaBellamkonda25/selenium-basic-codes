package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadingDataFromExcel {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		//Execlfile===>WorkBook===>Sheets===>Rows===>Cells  
		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\TestData\\Caldata.xlsx "); 
		XSSFWorkbook workbook = new XSSFWorkbook(file);
	    XSSFSheet sheet = workbook.getSheet("Sheet1");
	      int rows = sheet.getLastRowNum();
         int cells = sheet.getRow(1).getLastCellNum();
         System.out.println("number of rows:  "+rows);
         System.out.println("number of cells: "+cells);
         
         for(int r=0;r<=rows;r++)
         {
        	 XSSFRow currentrow = sheet.getRow(r);
        	 for(int c=0;c<cells;c++)
        	 {
        		 XSSFCell currentcell = currentrow.getCell(c);
        		 System.out.print(currentcell.toString()+ "\t");
        	 } 
        	 System.out.println();
        		 
         }
              
         workbook.close();
         file.close();
	}

}
