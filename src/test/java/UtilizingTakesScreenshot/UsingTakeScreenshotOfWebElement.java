package UtilizingTakesScreenshot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.logging.FileHandler;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingTakeScreenshotOfWebElement {

	public static void main(String[] args) throws InterruptedException, IOException {
		//Launch The Browser
		WebDriver driver=new ChromeDriver();
		//Maximize The Window
		driver.manage().window().maximize();
		//Implicit Wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//Navigate To An Application
		driver.get("https://www.flipkart.com/");
		Thread.sleep(3000);
		WebElement flipkart= driver.findElement(By.xpath("//img[@title='Flipkart']"));
		File src=flipkart.getScreenshotAs(OutputType.FILE);
		File dest=new File("./Swiggy/FlipkartWebElement.png");
		FileUtils.copyFile(src, dest);
		//Close The Browser
		driver.quit();

	}

}
