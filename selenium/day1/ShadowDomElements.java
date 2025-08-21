package selenium.day1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShadowDomElements {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		  WebDriver driver = new ChromeDriver();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		  driver.manage().window().maximize();
		  driver.get("https://books-pwakit.appspot.com/");
		 // This Element is inside single shadow DOM.
		  //String cssSelectorForHost1 = "book-app[apptitle='BOOKS']";
		  SearchContext shadow = driver.findElement(By.cssSelector("book-app[apptitle='BOOKS']")).getShadowRoot();
		  Thread.sleep(1000);
		  shadow.findElement(By.cssSelector("#input")).sendKeys("WELCOME"); 
		  
		//This Element is inside 2 nested shadow DOM.
		  String cssSelectorForHost1 = "book-app[apptitle='BOOKS']";
		  String cssSelectorForHost2 = "book-input-decorator";
		  Thread.sleep(1000);
		  SearchContext shadow0 = driver.findElement(By.cssSelector("book-app[apptitle='BOOKS']")).getShadowRoot();
		  Thread.sleep(1000);
		  SearchContext shadow1 = shadow0.findElement(By.cssSelector("book-input-decorator")).getShadowRoot();
		  Thread.sleep(1000);
		  WebElement sha = shadow1.findElement(By.cssSelector("svg[viewBox='0 0 24 24']"));
          sha.click();
          
        //This Element is inside 3 nested shadow DOM.
          //String cssSelectorForHost1 = "book-app[apptitle='BOOKS']";
          //String cssSelectorForHost2 = "book-explore[class='_page']";
          String cssSelectorForHost3 = " section:nth-child(2) > ul:nth-child(1) > li:nth-child(1) > book-item:nth-child(1)";
          //SearchContext shadow0 = driver.findElement(By.cssSelector("book-app[apptitle='BOOKS']")).getShadowRoot();
          //SearchContext shadow1 = shadow0.findElement(By.cssSelector("book-explore[class='_page']")).getShadowRoot();
          SearchContext shadow2 = shadow1.findElement(By.cssSelector(" section:nth-child(2) > ul:nth-child(1) > li:nth-child(1) > book-item:nth-child(1)")).getShadowRoot();
          Thread.sleep(1000);
          shadow2.findElement(By.cssSelector(".info")).click();
	}

}
