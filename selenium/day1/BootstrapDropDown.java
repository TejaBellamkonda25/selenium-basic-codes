package selenium.day1;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BootstrapDropDown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.jquery-az.com/boots/demo.php?ex=63.0_2");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//button[@class=\"multiselect dropdown-toggle btn btn-default\"]")).click();
		
		
		//select the single option:
		
	// driver.findElement(By.xpath("//input[@value='Java']")).click(); 
		
		// finding the size of the dropdown
		
		
		List<WebElement> options = driver.findElements(By.xpath("//ul//label"));
		Thread.sleep(2000);
		System.out.println("number of options in the dropbox is: "+options.size());
		
		//printing the options from the dropdown
		for(WebElement op:options)
			System.out.println(op.getText()); 
		Thread.sleep(5000);
		
		// select the multiple options from the dropdown:
	
		for(WebElement ops:options)
		
			if(ops.getText().equals("Java")|| ops.getText().equals("Python"))
				
					{
				     ops.click();
					}
		
		//driver.close();
		
		

	}

}
