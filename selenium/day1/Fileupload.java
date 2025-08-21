package selenium.day1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Fileupload {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		/*driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys( "C:\\Users\\EDIFY\\Downloads\\Homepage_Test_Cases.xlsx");
		WebElement file = driver.findElement(By.xpath("//li[normalize-space()='No Files Selected']"));
		
	if(file.getText().equals("Homepage_Test_Cases.xlsx"))
	  {
		  System.out.println("file uploaded sucessfully");
	  }
	  
	   else
	  {
		  System.out.println("upload failed");
	  } */
	
	
	//uploading multiple files
	 String file1 = "C:\\\\Users\\\\EDIFY\\\\Downloads\\\\Homepage_Test_Cases.xlsx";
	 Thread.sleep(2000);
	 String file2 = "C:\\Users\\EDIFY\\Downloads\\Website_Test_Cases.xlsx";
	 driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys(file1+ "\n"+file2);
	 
	}
	

} 