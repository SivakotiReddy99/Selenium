package UsingActionsClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingKeyBoardActions {

	public static void main(String[] args) throws InterruptedException {
		//Launch The Browser
		WebDriver driver= new ChromeDriver();
		//Maximize The Window
		driver.manage().window().maximize();
		//Implicit Wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//Navigate To An Application
		driver.get("https://www.facebook.com/");
		//Identify The Email Text Field
		WebElement untf=driver.findElement(By.id("email"));
		Actions act=new Actions(driver);
		act.moveToElement(untf).click(untf).sendKeys("selenium").perform();
		Thread.sleep(3000);
		act.keyDown(Keys.ENTER).keyUp(Keys.ENTER).perform();
		Thread.sleep(3000);
		//Close The Driver
		//driver.quit();
		

	}

}
