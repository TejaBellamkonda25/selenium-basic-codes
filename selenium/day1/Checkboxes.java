 package selenium.day1;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Checkboxes {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("://thttpsestautomationpractice.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
	    List <WebElement> boxes= driver.findElements(By.xpath("//input[@ class = 'form-check-input'and @type='checkbox']"));
		for( WebElement checkboxes:boxes) {
	    checkboxes.click(); 
		 
        }
	}

}
 