package HandlingPopUps;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingConfigurationPopUp {

	public static void main(String[] args) throws InterruptedException {
		        //Launch The Browser
				WebDriver driver=new ChromeDriver();
				//Maximize The Window
				driver.manage().window().maximize();
				//Implicit Wait
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				//Navigate To An Application
				driver.get("https://the-internet.herokuapp.com/javascript_alerts");
				Thread.sleep(2000);
				//Identify The Alert Button And Click On It
				driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
				Thread.sleep(3000);
				Alert al=driver.switchTo().alert();
				System.out.println(al.getText());
				al.dismiss();
				Thread.sleep(3000);
				//Identify The Result And Print The Text
				WebElement res=driver.findElement(By.id("result"));
				System.out.println(res.getText());
				//Close The Browser
				driver.quit();

	}

}
