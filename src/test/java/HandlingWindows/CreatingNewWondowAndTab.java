package HandlingWindows;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class CreatingNewWondowAndTab {

	public static void main(String[] args) throws InterruptedException {
		// Launch The Browser
		WebDriver driver=new ChromeDriver();
		// Maximize The Window
		driver.manage().window().maximize();
		//Implicit Wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//Navigate To An Application
		driver.get("https://www.swiggy.com/restaurants");
		Thread.sleep(3000);
		//Create a New Window
		driver.switchTo().newWindow(WindowType.WINDOW);
		Thread.sleep(3000);
		//Create a New Tab
		driver.switchTo().newWindow(WindowType.TAB);
		Thread.sleep(3000);
		//Close The Browser
		driver.quit();
	}

}
