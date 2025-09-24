package WebDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingGetTitleMethod {

	public static void main(String[] args) {
		//Launching The Browser
		WebDriver driver=new ChromeDriver();
		//Navigate To An Application
		driver.get("https://www.jiomart.com/");
		//Fetch The Title Of The Web Page
		String title =driver.getTitle();
		System.out.println(title);
		//System.out.println(driver getTitle());

	}

}
