package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathByAttribute {

	public static void main(String[] args) throws InterruptedException {
	       //Launch Chrome Browser
		WebDriver driver=new ChromeDriver();
		//Maximize The Browser Window
		driver.manage().window().maximize();
		//Navigate To An Application
		driver.get("https://www.facebook.com/");
		//Identify User Name Text Field Pass The Text
		driver.findElement(By.xpath("//input[@data-testid=\"royal-email\"]")).sendKeys("Koti");
		//Identify The Possward Text And Pass The Text
		driver.findElement(By.xpath("//input[@type=\"password\"]")).sendKeys("koti@123");
		//Identify The Log In Button And Click On It
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(3000);
		//Close The Browser
		driver.quit();

	}

}
