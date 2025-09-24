package UsingJavaScriptExcutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.decorators.WebDriverDecorator;

public class HandlingScrollBar {

	public static void main(String[] args) throws InterruptedException {
		//Launch the browser 
				WebDriver driver=new ChromeDriver();
				
				//Maximize the window 
				driver.manage().window().maximize();
				
				//Implicitly wait 
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
				
				//Navigate to an application 
				driver.get("https://www.amazon.in/");
				Thread.sleep(3000);
				
				//scroll the webpage using hardcoded coordinates 
				//step1 : downcast the JSE with webdriver ref variable 
				JavascriptExecutor js = (JavascriptExecutor) driver ;
				
				//Step 2 : Execute the jvascript code 
				js.executeScript("window.scrollBy(0,800)");
				Thread.sleep(3000);
				
				//Scroll the webpage using element coordinates 
				WebElement amazon = driver.findElement(By.xpath("//a[@aria-label='Amazon India Home']"));
				int xaxis = amazon.getLocation().getX();
				int yaxis = amazon.getLocation().getY();
				
				//js.executeScript("window.scrollBy("+xaxis+","+yaxis+")");
				// Thread.sleep(3000);
				
				//Scroll the webpage using element ref variable 
			//	js.executeScript("arguments[0].scrollIntoView(true)", amazon);
				
				//Scroll till bottom of the webpage 
				js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
				Thread.sleep(3000);
				
				//scroll till the top of the webpage
				js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
				Thread.sleep(3000);
				
				//Close the browser 
				driver.quit();

	}

}
