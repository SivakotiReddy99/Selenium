package HTML;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingRelavitePath {

	public static void main(String[] args) throws InterruptedException {
		//Launching Chrome Browser
				WebDriver driver=new ChromeDriver();
				//Maximize The Browser
				driver.manage().window().maximize();
				//Navigate To URL
				driver.get("file:///C:/Users/SIVAKOTIREDDY/OneDrive/Desktop/SampleLoginWebPage.html");
				Thread.sleep(3000);
				//Identify User Name Text Field
				WebElement un=driver.findElement(By.xpath(".//input[1]"));
				un.sendKeys("Koti");
				Thread.sleep(3000);
				//Identify Password
				WebElement pswd=driver.findElement(By.xpath(".//input[2]"));
				pswd.sendKeys("Koti123");
				Thread.sleep(3000);
				//Identify The Forgot Possward
				WebElement fp=driver.findElement(By.xpath(".//a"));
				fp.click();
				//close The Browser
				//driver.quit();



	}

}
