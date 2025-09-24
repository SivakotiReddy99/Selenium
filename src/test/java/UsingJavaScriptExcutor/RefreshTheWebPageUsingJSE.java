package UsingJavaScriptExcutor;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RefreshTheWebPageUsingJSE {

	public static void main(String[] args) throws InterruptedException {
		//Launch The Browser
				WebDriver driver=new ChromeDriver();
				//Maximize The Browser
				driver.manage().window().maximize();
				//Implicit Wait
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				//Navigate To An Application
				driver.get("https://www.flipkart.com/");
				//Fetch The Title
				JavascriptExecutor js=(JavascriptExecutor)driver;
				System.out.println(js.executeScript("return document.title"));
				//Fetch The URL
				System.out.println(js.executeScript("return document.URL"));
				//Refresh The Web Page
				js.executeScript("history.go(0)");
				Thread.sleep(3000);
				//Close The Browser
				driver.quit();
			}
	}
