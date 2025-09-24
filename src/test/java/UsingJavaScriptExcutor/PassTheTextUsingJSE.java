package UsingJavaScriptExcutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PassTheTextUsingJSE {

	public static void main(String[] args) throws InterruptedException {
		// Launch The Browser
				WebDriver driver=new ChromeDriver();
				//Maximize The Window
				driver.manage().window().maximize();
				//Implicit Wait
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				//Navigate To An Application 
				driver.get("https://www.flipkart.com/");
				WebElement userTF=driver.findElement(By.name("q"));
				JavascriptExecutor js=(JavascriptExecutor)driver;
				js.executeScript("arguments[0].value=arguments[1]",userTF,"selenium");
				Thread.sleep(3000);
				//Close The Browser
				driver.quit();

	}

}
