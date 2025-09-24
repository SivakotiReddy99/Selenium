package UsingJavaScriptExcutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DisableButtonTask {

	public static void main(String[] args) throws InterruptedException {
		 //launching the browser
		WebDriver driver=new  ChromeDriver();
		
		//maximize the browser
		driver.manage().window().maximize();
		
		//implict wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//navigate to an application
		driver.get("https://demoapps.qspiders.com/ui/button/buttonDisabled?sublist=4");
		//element for yes option
		WebElement stf =driver.findElement(By.id("btn_abc"));
		//element for check box
		WebElement checkbox =driver.findElement(By.id("submit"));
		//element for submit button
		WebElement subutt =driver.findElement(By.id("submitButton"));
		
		JavascriptExecutor js=(JavascriptExecutor) driver;
		//clicking the yes option
		js.executeScript("arguments[0].click()", stf);
		Thread.sleep(2000);
		//clicking the check box
		js.executeScript("arguments[0].checked=true",checkbox);
		Thread.sleep(3000);
		//clicking the submit button
		js.executeScript("arguments[0].click()", subutt);
		Thread.sleep(2000);
		//Close The Browser
		driver.quit();
		
		


	}

}
