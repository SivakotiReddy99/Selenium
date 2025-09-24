package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingLinkTextLocator {

	public static void main(String[] args) throws InterruptedException {
		// Launching The Browser
		WebDriver driver=new ChromeDriver();
		//Maximize The Browser
		driver.manage().window().maximize();
		//Navigate To An Application
		driver.get("https://www.facebook.com/");
		//Identify Forgotten Link And We Have To Click On it
		driver.findElement(By.linkText("Forgotten password?")).click();
		Thread.sleep(3000);
		driver.quit();

	}

}
