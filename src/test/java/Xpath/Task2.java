package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task2 {

	public static void main(String[] args) throws InterruptedException {
		
		//Launch The Chrome Browser
		WebDriver driver=new ChromeDriver();
		//Maximize The Window
		driver.manage().window().maximize();
		//Navigate An Application
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(3000);
		//Identify The Check Box And Click On It
		driver.findElement(By.xpath("//section[text()='Check Box']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='domain_b']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='domain_d']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='mode_b']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='mode_e']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='mode_g']")).click();
		driver.quit();
		
	}

}
