package selenium.day1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScroolDown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/register");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
	    JavascriptExecutor js =(JavascriptExecutor)driver;
	    Thread.sleep(2000);
	    //Scrolling the page
	    //js.executeScript("window.scrollBy(0,800)","");
	   // System.out.println(js.executeScript("return window.pageYOffset;"));
	    //scrolling the page till end:
	   /* js.executeScript("window.scrollBy(0,1200)", "");
	    System.out.println(js.executeScript("return window.pageYoffset;"));*/
	    
	    //Scroll the page till the Element is Visible:
	    WebElement ele = driver.findElement(By.xpath("//strong[normalize-space()='Company Details']"));
	    js.executeScript("arguments[0].scrollIntoView();", ele);
	    System.out.println(js.executeScript("return window.pageYoffset;")); 
	    
	    Thread.sleep(3000);
	    
	    
	    //Scrolling the page to the intial position:
	    
	    js.executeScript("window.scrollBy(0,document.body.scrollHeight");  //to scroll the application in x axis put("window.scrollBy(0,-document.body.scrollwidth");
	    System.out.println(js.executeScript("return window.pageYoffset;"));
	    
	    
	    
	    
	    
	    
	}

}
 