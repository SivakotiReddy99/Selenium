package RelativeLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class UsingAboveandBelowMethods {

	public static void main(String[] args) throws InterruptedException {
		//Launch The Chrome Browser
		WebDriver driver=new ChromeDriver();
		//Maximize The Window
		driver.manage().window().maximize();
		//Navigate To An Application
		driver.get("https://www.facebook.com/");
		//Identify Password Text Field
		WebElement pswd=driver.findElement(By.id("pass"));
		//Identify The User Name Text Field
		WebElement un=driver.findElement(RelativeLocator.with(By.tagName("input")).above(pswd));
		//Identify The Login Button
		WebElement login=driver.findElement(RelativeLocator.with(By.tagName("button")).below(pswd));
		un.sendKeys("Selenium");
		pswd.sendKeys("abc123");
		login.click();
		Thread.sleep(3000);
		//Close The Browser
		driver.quit();

	}

}
