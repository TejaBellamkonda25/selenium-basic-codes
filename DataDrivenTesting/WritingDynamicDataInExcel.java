package DataDrivenTesting;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WritingDynamicDataInExcel {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		FileOutputStream file = new FileOutputStream(System.getProperty("user.dir")+"\\TestData\\Dynamicfile.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number of Rows:");
		int rows = sc.nextInt();
		                                                                                                                                       
		System.out.println("Enter number of cells:");
        int cells = sc.nextInt();
        
        for(int r=0; r<=rows; r++)
        {
        	XSSFRow currentrow=sheet.createRow(r);
        	for(int c=0;c<cells;c++)
        	{
        	XSSFCell currentcells = currentrow.createCell(c);  
        	 currentcells.setCellValue(sc.next ());
        }
        	
     }
        
        workbook.write(file);
        workbook.close();
        file.close();
        
        System.out.println("file is created sucessfully.......");  
        
        
        
        
        
	}

}

