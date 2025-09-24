package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingNameLocator {

	public static void main(String[] args) throws InterruptedException {
		// Launching The Browser
		WebDriver driver=new ChromeDriver();
		//Maximize The Browser
		driver.manage().window().maximize();
		//Navigate To An Application
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(20000);
//Identify User Name Text Field and Pass The Text	
      driver.findElement(By.name("name")).sendKeys("selenium");
    //Identify Email Id Text Field and Pass The Text	
      driver.findElement(By.name("email")).sendKeys("sel@gmail.com");
    //Identify Possward Text Field and Pass The Text	
      driver.findElement(By.name("password")).sendKeys("sel123");
      
      Thread.sleep(3000);
      
      driver.close();

	}

}
