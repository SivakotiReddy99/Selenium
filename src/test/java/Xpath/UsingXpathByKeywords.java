package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathByKeywords {

	public static void main(String[] args) throws InterruptedException {
		
		//Launch The Chrome Browser
		WebDriver driver=new ChromeDriver();
		//Maximize The Window
		driver.manage().window().maximize();
		//Navigate To An Application
		driver.get("https://www.facebook.com/");
		//Identify User Name Text Field And Pass The Text
		driver.findElement(By.xpath("//input[@name='email' or @aria-label='Email address or phone number']")).sendKeys("Selenium");
		//Identify The Possward Text Field Pass The Text
		driver.findElement(By.xpath("//input[@name='pass' and @type='password']")).sendKeys("abc123");
		//Identify Login Button And Click On It
		driver.findElement(By.xpath("//button[contains(text(),'Log') and @name='login']")).click();
		Thread.sleep(3000);
		//Close The Browser
		driver.quit();
	}

}
