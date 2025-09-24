package Synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingImplicitWait {

	public static void main(String[] args) throws InterruptedException {
		        //Launch The Browser
				WebDriver driver=new ChromeDriver();
				//Maximize The Wimndow
				driver.manage().window().maximize();
				//Implicit Wait
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(120));
				//Navigate To An Application
				driver.get("https://shoppersstack.com/");
			
				//Identify Login Button And Click On It
                 driver.findElement(By.id("loginBtn")).click();
                 Thread.sleep(3000);
                 //Close The Browser
                 driver.quit();
	}

}
