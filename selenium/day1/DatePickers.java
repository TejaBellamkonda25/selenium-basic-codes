package selenium.day1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePickers {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://jqueryui.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
        //driver.get("https://jqueryui.com/datepicker/");
		driver.findElement(By.xpath("//a[normalize-space()='Datepicker']")).click();
        driver.switchTo().frame(0);
        Thread.sleep(3000);
        driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("05/01/2025"+Keys.ENTER);
        }

}
                                                                                                                                                          