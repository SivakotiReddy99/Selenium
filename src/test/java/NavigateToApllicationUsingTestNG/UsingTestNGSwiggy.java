package NavigateToApllicationUsingTestNG;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import BaseClassUtility.BaseClass;

public class UsingTestNGSwiggy extends BaseClass{
	@Parameters("browser")
	@Test(groups = "reg")
    public void swiggy(String BROWSER) throws InterruptedException {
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
    	//Navigate To Application
    	driver.get("https://www.swiggy.com/restaurants");
    	//System.out.println("Swiggy");
    	Reporter.log("Swiggy",true);
    	Thread.sleep(3000);
    	//Close The Browser
    	driver.quit();
    }


}
