package selenium.day1;

import java.io.File; 
import org.openqa.selenium.WebDriver;
import org.openqa.selenium. chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Extensions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeOptions options = new ChromeOptions();
		
		File file = new File("C:\\Users\\EDIFY\\Documents\\CRX file extension\\SelectorsHub-Web-Store.crx");
		File file1 = new File("C:\\Users\\EDIFY\\Documents\\CRX file extension\\uBlock-Web-Store.crx");
		
		options.addExtensions(file);//selectorhub
		options.addExtensions(file1);//ublock

		WebDriver driver = new ChromeDriver(options);
		
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		}
}
