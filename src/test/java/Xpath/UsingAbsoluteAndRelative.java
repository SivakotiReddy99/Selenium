package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingAbsoluteAndRelative {

	public static void main(String[] args) throws InterruptedException {
		//Launch Chrome Browser
		WebDriver driver=new ChromeDriver();
		//Maximize The Browser
		driver.manage().window().maximize();
		//Navigate To An URL
		driver.get("file:///C:/Users/SIVAKOTIREDDY/OneDrive/Desktop/SampleLoginWebPage.html");
		Thread.sleep(3000);
		//Identify The User Text Field
		WebElement un=driver.findElement(By.xpath("./html/body/input[1]"));
		un.sendKeys("Koti");
		Thread.sleep(3000);
		//Identify Possward
		WebElement pswd=driver.findElement(By.xpath("./html/body/input[2]"));
		pswd.sendKeys("koti@123");
		Thread.sleep(3000);
		//Identify The Forgot Possward
		WebElement fp=driver.findElement(By.xpath("./html/body/a"));
		fp.click();
		//Close The Browser
		driver.quit();
		
		
	}

}
