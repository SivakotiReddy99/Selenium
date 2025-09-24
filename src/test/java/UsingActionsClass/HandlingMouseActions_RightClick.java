package UsingActionsClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingMouseActions_RightClick {

	public static void main(String[] args) throws InterruptedException {
		//Launch The Browser
		WebDriver driver=new ChromeDriver();
		//Maximize The Window
		driver.manage().window().maximize();
		//Implicit Wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//Navigate To An Application
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
         //Identify Right Click me Element
		WebElement rightclick = driver.findElement(By.xpath("//span[text()='right click me']"));
		//create An Object Of Actions Class And Right Click On An Element
		Actions act=new Actions(driver);
		act.contextClick(rightclick).perform();
		Thread.sleep(3000);
		//Refresh
		driver.navigate().refresh();
		
		//Identify The Double Click Element
		WebElement doubleclick = driver.findElement(By.xpath("//button[text()='Double-Click Me To See Alert']"));
		act.doubleClick(doubleclick).perform();
		Thread.sleep(3000);
		//Close The Browser
		driver.quit();
	}

}
