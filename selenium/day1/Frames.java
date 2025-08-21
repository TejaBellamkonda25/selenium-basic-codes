package selenium.day1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://ui.vision/demo/webtest/frames/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		WebElement frame1 = driver.findElement(By.xpath("/html[1]/frameset[1]/frame[1]"));
		driver.switchTo().frame(frame1);
		driver.findElement(By.xpath("//input[@name='mytext1']")).sendKeys("welcome");
		driver.switchTo().defaultContent();
		Thread.sleep(5000);
		//frame 2
		WebElement frame2 = driver.findElement(By.xpath("//frameset//frameset//frame[1]"));
		driver.switchTo().frame(frame2);
		driver.findElement(By.xpath("//input[@name='mytext2']")).sendKeys("hello");
		driver.switchTo().defaultContent();
		Thread.sleep(3000); 
		//frame 3
		 WebElement frame3 = driver.findElement(By.xpath("//frameset//frameset//frame[2]"));
		 driver.switchTo().frame(frame3);
		 driver.findElement(By.xpath("//input[@name='mytext3']")).sendKeys("hey hello");
		 driver.switchTo().frame(0);
		 Thread.sleep(1000);
		 driver.findElement(By.xpath("//div[@id='i6']//div[@class='AB7Lab Id5V1']")).click();
		 driver.switchTo().defaultContent();
		 
		 
		
	}

}
