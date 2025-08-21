package selenium.day1;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTable {

	private static final int coloumn = 0;

	public static void main(String[] args) {
		
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		//Total number of rows:
		 int  Rows = driver.findElements(By.xpath("//table[@name = 'BookTable']//tr")).size();
		 System.out.println("number of rows:"+Rows);
		 
		/*for(int RO:Rows)
		 {
			 System.out.println(RO.getText());
		 }
		 */
		 
	// number of column in the table:
		 int Column = driver.findElements(By.xpath("//table[@name = 'BookTable']//th")).size();
		 System.out.println("Number of coloumn :"+Column);
		 
		 
		 /*printing Text
		 
		 for(int col:Column)
		 {
			 System.out.println(col.getText());
		 }*/
		 
		 // Printing the specific row and column
		/* String element = driver.findElement(By.xpath("//table[@name = 'BookTable']//tr[3]//td[1]")).getText();
		 {
			 System.out.println(element);
		 }
		 
		 //Read all the data from the rows and column:
		 System.out.println("BookName"+"\t"+"Author"+"\t"+"Subject"+"\t"+"Price");
		 
		  for(int r=2;r<=Rows;r++)
		  {
			for(int c=1;c<=Column;c++)
			{
			  String value=driver.findElement(By.xpath("//table[@name = 'BookTable']//tr["+r+"]//td["+c+"]")).getText();
			  System.out.print(value + "\t");
			}
				System.out.println();  
	
			  
			  
		  }*/
		 //print the book name whose author is mukesh
		for(int r = 2; r<=Rows;r++)
		 {
			 String Authorname =driver.findElement(By.xpath("//table[@name = 'BookTable']//tr["+r+"]//td[2]")).getText();
			 if(Authorname.equals("Amit"))
			 {
				 String value=driver.findElement(By.xpath("//table[@name = 'BookTable']//tr["+r+"]//td[1]")).getText();
				 System.out.println(value+"is written by:"+Authorname);
			 }
		 }
		 
		 //Count total price of the books
		/* int Total = 0;
		 for(int r = 2; r<=Rows; r++)
		 {
			 String price=driver.findElement(By.xpath("//table[@name = 'BookTable']//tr["+r+"]//td[4]")).getText();
			 System.out.println(price);
			 Total = Total+Integer.parseInt(price);
		 }
		 System.out.println("The Total price of the:"+"\t"+Total);*/
		 
		  
		 }
	}


