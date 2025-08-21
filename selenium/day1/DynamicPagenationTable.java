package selenium.day1;

import java.time.Duration;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicPagenationTable {

	public static void main(String[] args, WebElement paginationElement) throws InterruptedException{
		// TODO Auto-generated method 
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo3x.opencartreports.com/admin/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.findElement(By.xpath(" //input[@id='input-password']")).sendKeys("demo");
		driver.findElement(By.xpath("//input[@id='input-username']")).sendKeys("demo");
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//a[@class='parent collapsed'][normalize-space()='Customers']")).click();
		driver.findElement(By.xpath("//ul[@id='collapse5']//a[contains(text(),'Customers')]")).click();
		
		// finding the index (Showing 1 to 7 of 7 (1 Pages)

		String Text=driver.findElement(By.xpath("//div[@class='col-sm-6 text-right']")).getText();
		 int total = Integer.parseInt(Text.substring(Text.indexOf("("+1)),(Text.indexOf("p")-1));
		 
		 
		 //Repeating the pages
		 
		 for(int p= 1; p<=total;p++)
		 { 
			 if(p>1)
		   {
			WebElement Actualpage = driver.findElement(By.xpath("//a[normalize-space()="+p+"]"));
			Actualpage.click();
		 }	
			 
		  }
	}
}