package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathUsingStartsWithFunction {

	public static void main(String[] args) throws InterruptedException {
		//Launch The Chrome Browser
		WebDriver driver=new ChromeDriver();
		//Maximize The Window
		driver.manage().window().maximize();
		//Navigate To An Application
		driver.get("https://www.amazon.in/");
		driver.findElement(By.xpath("//input[starts-with(@placeholder,'Search')]")).sendKeys("Toys");
		driver.findElement(By.xpath("//input[starts-with(@id,'nav-search-submit-button')]")).click();
		Thread.sleep(3000);
		//Close The Browser
		driver.quit();

	}

}
