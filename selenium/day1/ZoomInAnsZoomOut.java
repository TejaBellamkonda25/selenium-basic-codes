package selenium.day1;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ZoomInAnsZoomOut {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/register");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
	    JavascriptExecutor js =(JavascriptExecutor)driver;
	    Thread.sleep(2000);
	    js.executeScript("document.body.style.zoom='50%'");
	    Thread.sleep(2000);
	    js.executeScript("document.body.style.zoom='80%'");


	    

	}

}
