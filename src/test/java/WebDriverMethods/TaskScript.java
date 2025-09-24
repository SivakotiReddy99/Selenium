package WebDriverMethods;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TaskScript {
	public static void main(String[] args) {
		//Launching The Browser
		WebDriver driver=new ChromeDriver();
		//Navigate To An Application
		driver.get("https://www.facebook.com/");
		//maximize The Window
		 driver.manage().window().maximize();
		 //fetch the title of the web page And URL
		 String title=driver.getTitle();
	      String curl=driver.getCurrentUrl();
	      
	      if(title.contains("Facebook – log in or sign up"))
	      {
	      System.out.println("Title Test case is pass");
	}
	      else{
			
	    	  System.out.println("Title Test case is fail" );
	      
	      }
	      if(curl.contains("https://www.facebook.com/"))
	      {
	    	  System.out.println("Current URL Test case is pass");
	      }
	      else{
			
	    	  System.out.println("Current URL Test case is fail" );
	      }
	}
}
