package WebDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class getPageSource {

	public static void main(String[] args) {
		//Launch The Browser
		WebDriver driver=new ChromeDriver();
		//Navigate To An Application
         driver.get("https://www.jiomart.com/");	
         //Fetch The Source Code Of The Web Page
         String Scode=driver.getPageSource();
         System.out.println(Scode);
         //System.out.println(driver.getPageSource());
	}

}
