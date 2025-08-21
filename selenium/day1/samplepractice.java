package selenium.day1;
import java.time.Duration;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


import org.openqa.selenium.WebElement;

public class samplepractice {

	public static void main(String[] args) {
		
		        // Set the path to your ChromeDriver executable
		        

	        WebDriver driver = new ChromeDriver();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.manage().window().maximize();
			driver.get(" https://demo3x.opencartreports.com/admin/");
			    driver.findElement(By.xpath(" //input[@id='input-password']")).sendKeys("demo");
				driver.findElement(By.xpath("//input[@id='input-username']")).sendKeys("demo");
				driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
				//driver.findElement(By.xpath("//a[@class='parent collapsed'][normalize-space()='Customers']")).click();
				//driver.findElement(By.xpath("//ul[@id='collapse5']//a[contains(text(),'Customers')]")).click();

		        try {
		            // Go directly to the customer page with the user_token in URL
		            driver.get("https://demo3x.opencartreports.com/admin/index.php?route=customer/customer&user_token=moZSLlTfOoNJoMdHpxUqLD6OwlwNXBFr");

		            // Optional: Wait for the pagination element to be visible
		            Thread.sleep(2000); // Use WebDriverWait in production

		            // Locate the element containing pagination text
		            WebElement paginationElement = driver.findElement(By.xpath("//div[@class='col-sm-6 text-right']"));

		            String paginationText = paginationElement.getText();
		            System.out.println("Found text: " + paginationText);

		            // Regex to extract number of pages from: "(13 Pages)"
		            Pattern pattern = Pattern.compile("\\((\\d+) Pages\\)");
		            Matcher matcher = pattern.matcher(paginationText);

		            if (matcher.find()) {
		                int totalPages = Integer.parseInt(matcher.group(1));
		                System.out.println("Total pages: " + totalPages);
		            } else {
		                System.out.println("Pagination info not found.");
		            }

		        } catch (Exception e) {
		            e.printStackTrace();
		        } finally {
		            driver.quit();
		        }
		    }
		

	}


