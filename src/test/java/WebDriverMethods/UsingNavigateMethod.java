package WebDriverMethods;

import java.sql.Driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingNavigateMethod {

	public static void main(String[] args) throws InterruptedException {
		//launch Chrome Browser
		WebDriver driver=new ChromeDriver();
		//Maximize The Browser
		driver.manage().window().maximize();
		//Navigate to An Application
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		//Navigate To Previous WebPage
		driver.navigate().back();
		Thread.sleep(3000);
		//Navigate To Next WebPage
		driver.navigate().forward();
		//Refresh The Web page
		driver.navigate().refresh();
		Thread.sleep(3000);
		//Navigate To New WebPage
		driver.navigate().to("https://www.swiggy.com/");
		Thread.sleep(3000);
		
		driver.navigate().to(new String("https://www.flipkart.com/"));

	}

}
