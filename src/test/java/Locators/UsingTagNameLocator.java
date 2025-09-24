package Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingTagNameLocator {

	public static void main(String[] args) throws InterruptedException {
		   // Launching The Browser
				WebDriver driver=new ChromeDriver();
				//Maximize The Browser
				driver.manage().window().maximize();
				//Navigate To An Application
				driver.get("https://demowebshop.tricentis.com/");
		   Thread.sleep(2000);
           List<WebElement> links= driver.findElements(By.tagName("a"));
           for(WebElement ele:links)
           {
        	   System.out.println(ele.getText());
           }
           driver.quit();
	}

}
