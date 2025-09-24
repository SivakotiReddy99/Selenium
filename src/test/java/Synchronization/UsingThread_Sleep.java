package Synchronization;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingThread_Sleep {

	public static void main(String[] args) throws InterruptedException {
		//Launch The Browser
		WebDriver driver=new ChromeDriver();
		//Maximize The Wimndow
		driver.manage().window().maximize();
		//Navigate To An Application
		driver.get("https://shoppersstack.com/");
		Thread.sleep(10000);
		//Identify Login Button And Click On It
		driver.findElement(By.id("loginBtn")).click();
		Thread.sleep(2000);
		//Close The Browser
		driver.quit();					
	}

}
