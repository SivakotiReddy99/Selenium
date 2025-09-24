package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathByGroupIndexing {

	public static void main(String[] args) throws InterruptedException {
		//Launch The chrome browser
		WebDriver driver=new ChromeDriver();
		//Maximize The Window
		driver.manage().window().maximize();
		//Navigate To An Application
		driver.get("https://www.facebook.com/");
		//Identify The User Name Text Field Using Group Indexing
		driver.findElement(By.xpath("(//input)[3]")).sendKeys("selenium");
		//Identify Pswd Text Field Using Group Indexing
		driver.findElement(By.xpath("//button")).click();
	      Thread.sleep(3000);
		//Close The Browser
		driver.quit();
		

	}

}