package selenium.day1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicpaginationPractice {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//div[@id='HTML8']"));
		//Reading all the data from the Table":
		
		int column = driver.findElements(By.xpath("//table[@id='productTable']//th")).size();
		System.out.println("size of the column is :"+column);
		
		int Rows = driver.findElements(By.xpath("//table[@id='productTable']//tr")).size();
		System.out.println("size of the rows is:"+Rows);
		
		
		//Printing all the Rows and Column:
		
		for (int r = 1; r <= Rows; r++) {
		    for (int c = 1; c <= column; c++) {
		   
		       WebElement cell= driver.findElement(By.xpath("//table[@id='productTable']//tr[" + r + "]//td[" + c + "]"));
		        String value = cell.getText();
		        System.out.print(value + "\t");
		    }
		    System.out.println(); // Move to next line after each row
		
		 
	            //driver.findElement(By.xpath("//tbody/tr[\"+r+\"]/td[4]/input[1]")).click(); 
		        //driver.findElement(By.xpath("//a[normalize-space()='2']")).click();
		    }
		
	}
	}
	
    		
		    		
		    		
		    		
		    		
		    		
		    		
		    		
		    		
		    		
		    		
		    		
		    		
		    		
		    		
		    		
		    		
		    		
		    		
		    		
		    		
		    		