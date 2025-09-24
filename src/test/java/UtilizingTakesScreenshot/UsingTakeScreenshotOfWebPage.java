package UtilizingTakesScreenshot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class UsingTakeScreenshotOfWebPage {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		//Launch The Browser
		WebDriver driver = new ChromeDriver();
		//Maximize The Window
		driver.manage().window().maximize();
		//Implicit Wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//Navigate To An Application
		driver.get("https://www.swiggy.com/restaurants");
		Thread.sleep(3000);
		//Takes The ScreenShot Of The Web Page
		//Step-1:DownCast TakesScreenshot<<i>> With The WebDriver<<i>> ref Variable
		TakesScreenshot ts= (TakesScreenshot)driver;
		//Step-2: Take The ScreenShot And Store It In Temporary File
		File src = ts.getScreenshotAs(OutputType.FILE);
		//Step-3: Create a New Empty File
		File dest = new File("./Swiggy/swiggyhomepage.png");
		//Step-4: Copy The Screenshot From Source(src) To Destinaton(dest)
		FileUtils.copyFile(src, dest);
		//Close The Browser
		driver.quit();
		

	}

}
