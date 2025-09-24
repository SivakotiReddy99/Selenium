package UsingJavaScriptExcutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickOnAnElementUsingKJSE {

	public static void main(String[] args) throws InterruptedException {
		// Launch The Browser
		WebDriver driver=new ChromeDriver();
		//Maximize The Window
		driver.manage().window().maximize();
		//Implicit Wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//Navigate To An Application 
		driver.get("https://www.facebook.com/");
		WebElement userTF=driver.findElement(By.id("email"));
		WebElement loginBtn = driver.findElement(By.name("login"));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].value=arguments[1]",userTF,"mobiles");
		js.executeScript("arguments[0].click()",loginBtn);
		Thread.sleep(3000);
		//Close The Browser
		driver.quit();


	}

}
