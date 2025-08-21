 package selenium.day1;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdowns {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); 
		driver.manage().window().maximize();
        WebElement drpctry = driver.findElement(By.xpath("//select[@id='country']"));
        Select ctry = new Select(drpctry);
        Thread.sleep(2000);
        ctry.selectByVisibleText("India");
        
        // To count number of options present in the Dropdown:
        List<WebElement>options = ctry.getOptions();
       System.out.println("Total no. of options:"+ options.size());
        //Printing the options that we are captured using enhances for loop  
       for(WebElement op:options)
       { 
    	   System.out.println(op.getText());
       }
    }

} 


