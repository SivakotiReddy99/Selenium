package NavigateToApllicationUsingTestNG;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.beust.jcommander.Parameter;

import BaseClassUtility.BaseClass;

public class UsingTestNGAmazon extends BaseClass {
      @Parameters("browser")
	  @Test(groups = "Smoke")
	    public void amazon(String BROWSER) throws InterruptedException {
		  //Launch The Browser
	    	WebDriver driver=null;
	    	if(BROWSER.equals("Chrome")) {
	    		driver=new ChromeDriver();
	    	}
	    	else if(BROWSER.equals("edge")) {
	    		driver=new EdgeDriver();
	    	}
	    	else if(BROWSER.equals("firefox")) {
	    		driver=new FirefoxDriver();
	    	}
	    	else {
	    		driver=new ChromeDriver();
	    	}
	    	//Maximize The Window
	    	driver.manage().window().maximize();
	    	//Implicit Wait
	    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    	//Navigate To An Application
	    	driver.get("https://www.amazon.in/");
	    	//System.out.println("Amazon");
	    	Reporter.log("Amazon",true);
	    	Thread.sleep(3000);
	    	//Close The Browser
	    	driver.quit();

	}

}
