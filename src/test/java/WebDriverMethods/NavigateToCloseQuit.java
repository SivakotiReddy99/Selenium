package WebDriverMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigateToCloseQuit {

	public static void main(String[] args) throws InterruptedException {
		         //launch Chrome Browser
				WebDriver driver=new ChromeDriver();
				//Maximize The Browser
				driver.manage().window().maximize();
				//Navigate to An Application
				driver.get("https://shoppersstack.com/products_page/25");//Fully Qualified URL
				Thread.sleep(20000);
				//Identify Compare Element And Click On It
				driver.findElement(By.id("compare")).click();
				//Close The Browser
				driver.close();
				//Close The All The Windows
				driver.quit();

	}

}
