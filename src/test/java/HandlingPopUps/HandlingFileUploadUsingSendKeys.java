package HandlingPopUps;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFileUploadUsingSendKeys {

	public static void main(String[] args) throws InterruptedException {
		// Launch The Browser
		WebDriver driver=new ChromeDriver();
		//Maximize The Window
		driver.manage().window().maximize();
		//Implicit Wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//Navigate To An Application
		driver.get("https://the-internet.herokuapp.com/upload");
		//File Uploading
		driver.findElement(By.id("file-upload")).sendKeys("C:\\Users\\SIVAKOTIREDDY\\OneDrive\\Desktop\\Nagireddy Sivakoti Reddy.pdf");
		Thread.sleep(3000);
        //Close The Browser
		driver.quit();
	}

}
