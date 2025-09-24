package UsingJavaScriptExcutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingDisableElements {

	public static void main(String[] args) throws InterruptedException {
		// Launch The Browser
		WebDriver driver=new ChromeDriver();
		//Maximize The Window
		driver.manage().window().maximize();
		//Implicit Wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//Navigate To An Application 
		driver.get("file:///C:/Users/SIVAKOTIREDDY/OneDrive/Desktop/webpage.html");
		//Iedntify The Disable UserName TF And Pass The Text
		WebElement untf=driver.findElement(By.id("User"));
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].value=arguments[1]",untf,"selenium");
		Thread.sleep(3000);
		//Identify Diable login Button And Click On It
		WebElement login=driver.findElement(By.id("login"));
		//Enabling The Button
		js.executeScript("arguments[0].checked=true",login);
		Thread.sleep(3000);
		login.click();
		Thread.sleep(3000);
		
		//Close The Browser
		
		driver.quit();

	}

}
