package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingIndependentAndDependentXpath {

	public static void main(String[] args) throws InterruptedException {
		//Launch Chjrome Browser
		WebDriver driver=new ChromeDriver();
		//Maximize The Window
		driver.manage().window().maximize();
		//Navigate To An Application
		driver.get("https://www.flipkart.com/");
		//Identify Search Text Field And Pass The Text
		driver.findElement(By.name("q")).sendKeys("Toys" + Keys.ENTER);
		Thread.sleep(3000);
		//Identify The Price And Print
		WebElement price=driver.findElement(By.xpath("//a[contains(text(),\"KO\")]/../a[@class=\"DMMoT0\"]/div/div[@class=\"Nx9bqj\"]"));
		System.out.println(price.getText());
              Thread.sleep(3000);
              //Close The Browser
              driver.quit();
              
	}

}
