package Synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UsingExplicitWait {

	public static void main(String[] args) throws InterruptedException {
		   //Launch The Browser
		WebDriver driver=new ChromeDriver();
		//Maximize The Wimndow
		driver.manage().window().maximize();
		//Implicit Wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		//Navigate To An Application
		driver.get("https://shoppersstack.com/");
		WebElement login = driver.findElement(By.id("loginBtn"));
		//Explicit Wait Using Visibility Of Element
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOf(login));
		//Click On Login 
		login.click();
		//Explicit Wait Using Title
		wait.until(ExpectedConditions.titleContains("ShoppersStack | Login"));
		System.out.println("Got The Title");
		driver.findElement(By.id("Email")).sendKeys("selenium@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("Selenium@123");
		WebElement loginbtn=driver.findElement(By.id("Login"));
		loginbtn.click();
		wait.until(ExpectedConditions.elementToBeClickable(loginbtn));
		Thread.sleep(3000);
		//Close The Browser
		 driver.quit();
	}

}
