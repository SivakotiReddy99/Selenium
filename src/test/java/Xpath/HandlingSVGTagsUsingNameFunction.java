package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingSVGTagsUsingNameFunction {

	public static void main(String[] args) throws InterruptedException {
		//Launch The Chrome Browser
				WebDriver driver=new ChromeDriver();
				//Maximize The Window
				driver.manage().window().maximize();
				//Navigate To An Application
				driver.get("https://www.flipkart.com/");
				//Identify The Elements
				driver.findElement(By.name("q")).sendKeys("mobile");
				driver.findElement(By.xpath("//*[name()='svg'][@width='24']")).click();
				Thread.sleep(3000);
				//Close The Browser
				driver.quit();
	}
}
