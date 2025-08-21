package selenium.day1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MousehoverAction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
		driver.get("https://demo.opencart.com.gr/");
		WebElement Desktop = driver.findElement(By.xpath("//a[normalize-space()='Desktops']"));
		WebElement Mac = driver.findElement(By.xpath("//a[normalize-space()='Mac (1)']"));
		
		Actions Act = new Actions(driver);//Actions is the predefined class present in the selenium.
		
		//Mouse hover action:
		
		// Act.moveToElement(Desktop).moveToElement(Mac).click().build().perform(); calling the build() method is optional

		Act.moveToElement(Desktop).moveToElement(Mac).click().perform();  // perform() method itself build() an action.  
		
	}

}
