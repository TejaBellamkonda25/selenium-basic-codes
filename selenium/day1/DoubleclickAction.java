package selenium.day1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleclickAction {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_ev_ondblclick3");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		

		//input[@id='field1']
		//input[@id='field2']
		//button[normalize-space()='Copy Text']
		driver.switchTo().frame("iframeResult");
	    Thread.sleep(3000);
		WebElement box1= driver.findElement(By.xpath("//input[@id='field1']"));
		WebElement box2 = driver.findElement(By.xpath("//input[@id='field2']"));
		WebElement button = driver.findElement(By.xpath("//button[normalize-space()='Copy Text']"));
		
		box1.clear();
		box1.sendKeys("WELCOME");
		
		Actions act = new Actions(driver);
	    act.doubleClick(button).perform();
	    
	    //validation:Box2 contains "WELCOME"  
	                                              // get text = To get the value of the visible text. 
	    String text = box2.getAttribute("value"); //To get the value of the attribute.  
	    System.out.println(text);
	    
	    if(text.equals("WELCOME"))
	    {
	    	System.out.println("true");
	    }
	    else
	    {
	    	System.out.println("flase ");
	    }
		
	}
	

}
