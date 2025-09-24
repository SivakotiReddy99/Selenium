package UsingActionsClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class UsingClickAndHoldMethod {

	public static void main(String[] args) throws InterruptedException {
		//Launch Chrome Browser
		WebDriver driver= new ChromeDriver();
		//Maximize The Window
		driver.manage().window().maximize();
		//Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//Navigate To An Application
		driver.get("https://demoapps.qspiders.com/ui/clickHold?sublist=0");
		//Identify The Element
		WebElement circle= driver.findElement(By.id("circle"));
		Actions act= new Actions(driver);
		act.clickAndHold(circle).perform();
		Thread.sleep(3000);
		act.release(circle).perform();
		Thread.sleep(3000);
		//Close The Browser
		driver.quit();
		
	}

}
