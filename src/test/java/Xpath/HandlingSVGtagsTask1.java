package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingSVGtagsTask1 {
	public static void main(String[] args) throws InterruptedException {
	//Launch The Chrome Browser
	WebDriver driver=new ChromeDriver();
	//Maximize The Window
	driver.manage().window().maximize();
	//Navigate To An Application
	driver.get("https://demoapps.qspiders.com/");
	//Identify The Elements
	driver.findElement(By.xpath("//button[@data-aos='fade-up']")).click();
	Thread.sleep(3000);
	driver.findElement(By.xpath("//section[text()='Link']")).click();
	Thread.sleep(3000);
	driver.findElement(By.xpath("//a[@id='men']")).click();
	WebElement price=driver.findElement(By.xpath("//h2[contains(text(),'T-')]/.."));
	System.out.println(price.getText());
	Thread.sleep(3000);
	//Close The Browser
	driver.quit();
	}

}
