package selenium.day1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Slider {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 WebDriver driver = new ChromeDriver();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.manage().window().maximize();
			driver.get("https://www.jqueryscript.net/demo/Price-Range-Slider-jQuery-UI/");
			
			Actions act = new Actions(driver);
			WebElement slider1=driver.findElement(By.xpath("//div[@id='slider-range']//span[1]"));
			 // before changeing the location:
			
			System.out.println("location of the slider1 before moving :"+slider1.getLocation());
			//min slider
			
			act.dragAndDropBy(slider1, 100, 249).perform();
			System.out.println("location of the slider1 after moving"+(slider1.getLocation()));
			
			//max slider
			WebElement slider2 = driver.findElement(By.xpath("//span[2]"));
			System.out.println("location of the slider2 before changing"+slider2.getLocation());
			act.dragAndDropBy(slider2, -90,197).perform();
			System.out.println("location of the slider2 after changing:"+slider2.getLocation());
			
			

	}

}
