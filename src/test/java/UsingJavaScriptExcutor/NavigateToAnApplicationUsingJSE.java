package UsingJavaScriptExcutor;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigateToAnApplicationUsingJSE {

	public static void main(String[] args) throws InterruptedException {
		//Launch The Browser
		WebDriver driver=new ChromeDriver();
		//Maximize The Window
		driver.manage().window().maximize();
		//Implicit Wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		JavascriptExecutor js= (JavascriptExecutor)driver;
		js.executeScript("window.location=arguments[0]","https://www.flipkart.com/");
		Thread.sleep(3000);
		//Close The Browser
		driver.quit();
		
	}

}
