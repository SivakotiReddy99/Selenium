package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingPartialLinkText {

	public static void main(String[] args) throws InterruptedException {
		//Launch The Browser
		WebDriver driver=new ChromeDriver();
		//Maxoimize The Browser
		driver.manage().window().maximize();
		//Navigate To An Application
		driver.get("https://demowebshop.tricentis.com/");
           //Identify Login Link And Click On It
		driver.findElement(By.partialLinkText("Log"));
		Thread.sleep(3000);
		//Close The Browser
		driver.quit();
	}

}
