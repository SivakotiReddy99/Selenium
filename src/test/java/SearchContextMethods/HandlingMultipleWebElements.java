package SearchContextMethods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingMultipleWebElements {

	public static void main(String[] args) throws InterruptedException {
		//Launch Chrome Browser
		WebDriver driver=new ChromeDriver();
		//Maximize The Browser
		driver.manage().window().maximize();
		//Navigate To URL
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		//Identify All Links
		List<WebElement> links=driver.findElements(By.xpath("//a"));
		for(WebElement e:links) {
			System.out.println(e.getText());
		}
		//quit The App
		driver.quit();
		}

	}


