package UsingActionsClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class UsingMousehoveringandScroll {

	public static void main(String[] args) throws InterruptedException {
		//Launch The Browser
		WebDriver driver=new ChromeDriver();
		//Maximize The Window
		driver.manage().window().maximize();
		//Implicit Wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//Navigate To An Application
		driver.get("https://www.amazon.in/");
		//Identify The Prime Element
		WebElement prime=driver.findElement(By.id("nav-link-amazonprime"));
		Actions act=new Actions(driver);
		act.moveToElement(prime).perform();
		WebElement join=driver.findElement(By.linkText("Join Prime Now"));
		act.click(join).perform();
		Thread.sleep(3000);
		//Scroll The Window
		act.scrollByAmount(0, 700).perform();
		Thread.sleep(3000);
		WebElement music=driver.findElement(By.xpath("//h3[text()='Prime Music']"));
		act.scrollToElement(music).perform();
		Thread.sleep(3000);
		//Close The Browser
		driver.quit();
		

	}

}
