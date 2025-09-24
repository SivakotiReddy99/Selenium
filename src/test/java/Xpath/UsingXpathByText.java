package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathByText {

	public static void main(String[] args) throws InterruptedException {
		//Launch The Chrome
		WebDriver driver=new ChromeDriver();
		//Maximize The Window
		driver.manage().window().maximize();
		//Navigate To An Application
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		//Identify The Header And Print The Text
		WebElement header=driver.findElement(By.xpath("//h2"));
		System.out.println(header.getText());
		//Identify The User Name  Text Field Using Xpath By Attribute And Pass The Text
		WebElement un=driver.findElement(By.xpath("//input[@data-testid=\"royal-email\"]"));
		un.sendKeys("Selenium");
		//Identify The Possward  Text Field Using Xpath By Attribute And Pass The Text
		driver.findElement(By.xpath("//input[@type=\"password\"]")).sendKeys("royal@123");
		//Identify The Login Button Using Xpath By Text And Click On It  
		driver.findElement(By.xpath("//button[.='Log in']")).click();
		Thread.sleep(3000);
		//Close The Browser
		driver.quit();
		
		
		

	}

}
