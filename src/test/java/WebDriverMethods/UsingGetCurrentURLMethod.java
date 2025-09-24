package WebDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingGetCurrentURLMethod {

	public static void main(String[] args) {
		// Launching The Browser
		WebDriver driver=new ChromeDriver();
		//Navigate To An Application
		driver.get("https://www.jiomart.com/");
      driver.getTitle();
      //naviagting to an Application and Fetch The URL
      String Currenturl=driver.getCurrentUrl();
      System.out.println(Currenturl);
	}

}
