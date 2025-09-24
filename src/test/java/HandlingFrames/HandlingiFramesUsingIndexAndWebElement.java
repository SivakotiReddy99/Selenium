package HandlingFrames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingiFramesUsingIndexAndWebElement {

	public static void main(String[] args) throws InterruptedException {
		//Launch The Browser
		WebDriver driver = new ChromeDriver();
		//Maximize The Window
		driver.manage().window().maximize();
		//Implicit Wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//Navigate To An Application
        driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		//Identify The Frames Element And Click On It
		driver.findElement(By.xpath("//section[text()='Frames']")).click();
		//Identify The iframes Element And Click On It
		driver.findElement(By.xpath("//section[text()='iframes']")).click();
		Thread.sleep(3000);
		
		driver.switchTo().frame(0);
		Thread.sleep(3000);
		//Identify The User Name TF And Pass The Input
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("Selenium");
		//Identify The Possward TF And Pass The Input
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("selenium@123");
		
		driver.switchTo().defaultContent();
		//Close The Browser
		driver.quit();
		

	}

}
