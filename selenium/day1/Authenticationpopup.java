package selenium.day1;

import java.time.Duration;

import org.openqa.selenium.WebDriver; 
import org.openqa.selenium.chrome.ChromeDriver;

public class Authenticationpopup {

	public static void main(String[] args) {
		
		
		
		WebDriver driver = new ChromeDriver();
	    driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");//username:passward@  
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
	    String url	=driver.getCurrentUrl();
        System.out.println(url);
        String id = driver.getWindowHandle();
        System.out.println(id);
        
	}
}
