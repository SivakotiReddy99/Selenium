package HandlingPopUps;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingHiddenDivisionPopUp {

	public static void main(String[] args) throws InterruptedException {
         //Launch The Browser
		WebDriver driver=new ChromeDriver();
		//Maximize The Window
		driver.manage().window().maximize();
		//Implicit Wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//Navigate To An Application
		driver.get("https://www.makemytrip.com/");
		//Identify The Cross Mark And Click On It
		driver.findElement(By.xpath("//span[@class='commonModal__close']")).click();
		Thread.sleep(3000);
		//Identify From Address and Click On It
		driver.findElement(By.xpath("//span[text()='From']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//p[text()='New Delhi, India']")).click();
		Thread.sleep(3000);
		//Identify The To Address  And Click On It
		driver.findElement(By.xpath("//span[text()='To']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//p[text()='Bengaluru, India']")).click();
		//Select The Date Of Journey
		driver.findElement(By.xpath("//div[text()='September 2025']"));
		driver.findElement(By.xpath("//p[text()='20']")).click();
		Thread.sleep(3000);
		//Identify The Search Button And Click On It
         driver.findElement(By.xpath("//a[text()='Search']")).click();
        Thread.sleep(3000);
         //Close The Browser
		driver.quit();
	}

}
