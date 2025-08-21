package selenium.day1;
import org.openqa.selenium.chrome.*;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class Windowhandles {
	public static void main(String[] args) throws InterruptedException {
		  WebDriver driver = new ChromeDriver();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		  driver.manage().window().maximize();
		  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		  driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
		   Set<String> WindowIDS = driver.getWindowHandles(); 
		   System.out.println("WindowsIds:"+WindowIDS);
	 	   //To convert set into list:
		  List<String> arrayList = new ArrayList(WindowIDS);
		  String parentID = arrayList.get(0);
		  String childID = arrayList.get(1);
		  //switch to child window
		  driver.switchTo().window(childID);
		  System.out.println(driver.getTitle());
		  System.out.println(childID);
		  //switch to parent window  
		  driver.switchTo().window(parentID);   
		  System.out.println(driver.getTitle()); 
		  System.out.println(parentID );
		  driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("bellamkonda teja");
		  //driver.findElement(By.xpath(""));
		 
		  
		  //using for loop 
	}
}