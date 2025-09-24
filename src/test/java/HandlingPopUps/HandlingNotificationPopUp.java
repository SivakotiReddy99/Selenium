package HandlingPopUps;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HandlingNotificationPopUp {

	public static void main(String[] args) throws InterruptedException {
	    ChromeOptions opt=new ChromeOptions();
	    opt.addArguments("--disable-notifications");
	    opt.addArguments("--disable-geolocation");
	    //Launch The Browser
	    WebDriver driver = new ChromeDriver();
	    //Maximize The Window
	    driver.manage().window().maximize();
	    //Implicit Wait
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    //Navigate To An Application
	    driver.get("https://demoapps.qspiders.com/ui/browserNot?sublist=0");
	    //Identify The Button And Click On It
	    driver.findElement(By.id("browNotButton")).click();
	    Thread.sleep(3000);
	    //Close The Browser
	    driver.quit();
	}
}
