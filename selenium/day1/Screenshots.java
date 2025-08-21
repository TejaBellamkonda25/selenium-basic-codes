package selenium.day1;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Screenshots {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize(); 
		
		TakesScreenshot ts =(TakesScreenshot)driver;
		  //Taking full page Screenshot:
	  /* File sourcefile = ts.getScreenshotAs(OutputType.FILE);
	   File Targetfile = new File(System.getProperty("user.dir")+"\\screenshot\\fillpage.png");
	   sourcefile.renameTo(Targetfile);*/
	   
	   //screenshot of specific element
		WebElement specific = driver.findElement(By.xpath("//div[@class='product-grid home-page-product-grid']"));
		File sourcefile = specific.getScreenshotAs(OutputType.FILE);
	    File Targetfile = new File(System.getProperty("user.dir")+"\\screenshot\\specificElement.png");
	    sourcefile.renameTo(Targetfile);
	}

}
