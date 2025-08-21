 package selenium.day1;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Brokenlinks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  WebDriver driver = new ChromeDriver();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		  driver.manage().window().maximize();
		  driver.get("http://www.deadlinkcity.com/");
		  //capturing all the links from the website:
		 List<WebElement> links =  driver.findElements(By.tagName("a"));
		 
		 System.out.println("number of links present in the application: "+links.size()); 
		 int noOfBrokenLinks = 0;
		 
		 //capturing the href attribute value
		 
		 for(WebElement linkelement:links)
		 {
		   String hreflinks=linkelement.getAttribute("href");//links are in the string form:
		   if(hreflinks==null ||hreflinks.isEmpty()) 
		   {
			   System.out.println("not possible to check");
		   continue;
			}
		  
		   
		//Hit the URLto the server
		 //converting string to URL
		   try {
		 URL linkurl = new URL(hreflinks);
		 HttpURLConnection conn =(HttpURLConnection) linkurl.openConnection();
		 conn.connect();   
		if (conn.getResponseCode()>=400)
		{
			System.out.println( hreflinks+ "=====>it is a brokenlink");
			 noOfBrokenLinks++;
			}
		else
		{
			System.out.println(hreflinks+ "=====>it is not a brokenlink");
		}
		   }
		   catch(Exception e) 
		   { 
			   
		   }

	}
		 System.out.println("no.of brokenlinks are: "+noOfBrokenLinks);

	}
	}
  