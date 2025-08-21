package DataDrivenTesting;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DataDrivenTestcase {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		// TODO Auto-generated method stub
				WebDriver driver = new ChromeDriver();
				driver.get("https://www.moneycontrol.com/fixed-income/calculator/state-bank-of-india-sbi/fixed-deposit-calculator-SBI-BSB001.html");
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				driver.manage().window().maximize();
				String file =System.getProperty("user.dir")+"\\TestData\\MyData.xlsx";
				int rows = UtilityFileExcel.getRowCount(file,"sheet1");
				
				for(int r=1;r<=rows;r++)
				{
					//read data from the Excel:
					String pr = UtilityFileExcel.getCellData(file, "sheet1", r, 0);
					String rateofintrest= UtilityFileExcel.getCellData(file, "sheet1", r, 1);
					String per1= UtilityFileExcel.getCellData(file, "sheet1", r, 2);
					String per2= UtilityFileExcel.getCellData(file, "sheet1", r, 3);
					String fre= UtilityFileExcel.getCellData(file, "sheet1", r, 4);
					String expvalue= UtilityFileExcel.getCellData(file, "sheet1", r, 5);
					
					
					//passing data into the application:
					driver.findElement(By.xpath("//input[@id='principal']")).sendKeys(pr);
					driver.findElement(By.xpath("//input[@id='interest']")).sendKeys(rateofintrest);
					driver.findElement(By.xpath("//input[@id='tenure']")).sendKeys(per1);
		 			Select drp = new Select(driver.findElement(By.xpath("//select[@id='tenurePeriod']")));
					drp.selectByVisibleText(per2);
					Select drp2 = new Select(driver.findElement(By.xpath("//select[@id='frequency']")));
					drp2.selectByVisibleText(fre);
					driver.findElement(By.xpath("//div[@class='cal_div']//a[1]")).click();
					
					//validation 
					
				String Actvalue =	driver.findElement(By.xpath("//span[@id='resp_matval']//strong")).getText();
				if(Double.parseDouble(expvalue)==Double.parseDouble(Actvalue))
				{
					System.out.println("passed");
					UtilityFileExcel.setCellData(file, "sheet1", r, 7, "pass");
					UtilityFileExcel.fillGreenColor(file, "sheet1", r, 7);
				}
				else
				{
					System.out.println("failed");
					UtilityFileExcel.setCellData(file, "sheet1", r, 7, "fail");  
					UtilityFileExcel.fillRedColor(file, "sheet1", r, 7);
					
				}    
				
				Thread.sleep(3000);
				driver.findElement(By.xpath("//img[@class='PL5']")).click();                                                                                                      
 
				}
				
				
				driver.quit();	
				
		   }
	
 }