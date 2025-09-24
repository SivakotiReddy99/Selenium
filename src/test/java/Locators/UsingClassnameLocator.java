package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingClassnameLocator {

	public static void main(String[] args) throws InterruptedException {
		// Launching The Browser
		WebDriver driver=new ChromeDriver();
		//Maximize The Browser
		driver.manage().window().maximize();
		//Navigate To An Application
		driver.get("https://www.facebook.com/");
   //Identify User Name Text Field and Pass The Text	
		driver.findElement(By.className("_6luy")).sendKeys("sel@gmail.com");
		  //Identify Possward Text Field and Pass The Text
		driver.findElement(By.className("_9npi")).sendKeys("abc123");
		  //Identify Login Button Click on It
		driver.findElement(By.className("_42ft")).click();
	
		Thread.sleep(3000);
		//Close The Browser
		driver.quit();

	}

}
