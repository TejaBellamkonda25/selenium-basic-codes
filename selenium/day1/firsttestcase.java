package selenium.day1;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium. chrome.ChromeDriver;

public class firsttestcase {

	public static void main(String[] args) {
	
	WebDriver driver = new ChromeDriver();
	driver.get("https://demo.opencart.com.gr");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.manage().window().maximize(); 
	  
	
	System.out.println(driver.getTitle());
	
	 String act_title = driver.getTitle();
	  
	 if(act_title.equals("Your Store"))
	 {   
		 System.out.println("passed");	
		 }
	 else
	 {
		 System.out.println("failed");
	 }
	 driver.findElement(By.xpath("//input[@placeholder='Search']")).sendKeys("phone");
	 driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
     String windowid = driver.getWindowHandle();
	 System.out.println(windowid);
	 
 }

    }




