package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingCssSelectorLocator {

	public static void main(String[] args) throws InterruptedException {
		      //Launch The Browser
				WebDriver driver=new ChromeDriver();
				//Maxoimize The Browser
				driver.manage().window().maximize();
				//Navigate To An Application
				driver.get("https://demowebshop.tricentis.com/");
				//Identify Search Text Field And The Text
				driver.findElement(By.cssSelector("input[value=\"Search store\"]")).sendKeys("mobiles");
               //Identify Search Button And Click On It
				driver.findElement(By.cssSelector("input[type=\"submit\"]")).click();
				Thread.sleep(3000);
				//Close The Browser
				driver.quit();
		}

}
