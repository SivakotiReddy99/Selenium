package automationselenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchChromeBrowser {

	public static void main(String[] args) {
		//has A - Create an Object - new Keyword - Default Constructor
		//Instantiate The Browser Specific Class
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.jiomart.com/");
	
	}
}
