package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.Properties;
import java.util.Set;

public class ReadingPropertiesFile {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\TestData\\Config.properties");
		
		//loading the file
		Properties propObj = new Properties();
		propObj.load(file); 
		
		//Reading the data from the properties file:
		   
	    String url =	propObj.getProperty("appurl");
		String mail = propObj.getProperty("email");
		String pin = propObj.getProperty("password");
		String Oid  = propObj.getProperty("orderid");
		String cusid = propObj.getProperty("customerid");
		
		System.out.println(url+" "+mail+" "+pin+" "+Oid+" "+cusid);
		
		//Reading all the keys from the properties file:
		
	     Set<Object> keys = propObj.keySet();
	     System.out.println("keys=====>"+keys); 
	     
	     //Reading all the values from the properties:
	     
	    Collection<Object> values =  propObj.values();
	    System.out.println("values=====>"+values);     


	}

}
   