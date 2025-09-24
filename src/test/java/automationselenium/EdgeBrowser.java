package automationselenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class EdgeBrowser {
	public static void main(String[] args) {
		//has A - Create an Object - new Keyword - Default Constructor
		//Instantiate The Browser Specific Class
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.jiomart.com/");
	
	}
}


