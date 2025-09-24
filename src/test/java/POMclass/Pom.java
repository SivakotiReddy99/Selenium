package POMclass;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import PomUtilization.POMFBPage;

public class Pom {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		POMFBPage l = new POMFBPage(driver);
		l.getName("Selenium");
		Thread.sleep(1000);
		l.getEmail("Selenium@123");
		Thread.sleep(1000);
		l.getPassword("1324");
		Thread.sleep(1000);
		
		driver.navigate().refresh();
		Thread.sleep(2000);
		
		l.getName("Selenium");
		Thread.sleep(1000);
		l.getEmail("Selenium@123");
		Thread.sleep(1000);
		l.getPassword("1324");
		Thread.sleep(1000);
		
		
		driver.quit();

	}
}
