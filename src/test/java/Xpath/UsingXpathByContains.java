package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathByContains {

	public static void main(String[] args) throws InterruptedException {
		         //Launch The Chrome
				WebDriver driver=new ChromeDriver();
				//Maximize The Window
				driver.manage().window().maximize();
				//Navigate To An Application
				driver.get("https://www.facebook.com/");
				Thread.sleep(3000);
				//Identify The Forgotten Link And Click On It
				//Using Xpath By Contains-->Using Text
				driver.findElement(By.xpath("//a[contains(text(),'Fo')]")).click();
				//Identify the gmail id text and click on it
				driver.findElement(By.xpath("//input[contains(@placeholder,'Email a')]")).sendKeys("abc@gmail.com");
				//Identify the submit link and click on it
				driver.findElement(By.xpath("//button[contains(@id,'did_submit')]")).click();
				Thread.sleep(5000);
				//Close The Browser
				driver.quit();
				

	}

}
