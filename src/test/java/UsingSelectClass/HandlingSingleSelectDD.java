package UsingSelectClass;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlingSingleSelectDD {

	public static void main(String[] args) throws InterruptedException {
		//Launch The Browser
		WebDriver driver=new ChromeDriver();
		//Maximize The Window
		driver.manage().window().maximize();
		//Implicit Wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//Navigate To An Application
		driver.get("https://www.amazon.in/");
		//Identify The Dropdown
		WebElement dd=driver.findElement(By.id("searchDropdownBox"));
		//Create An Object Of Select Class
		Select s=new Select(dd);
		//Select The Option With Index
		s.selectByIndex(7);
		Thread.sleep(3000);
		//Select Option By Value
		s.selectByValue("search-alias=aps");
		Thread.sleep(3000);
		//Select Option By Using Visible Text
		s.selectByVisibleText("Video Games");
		Thread.sleep(3000);
		//Fetch All Options
		List<WebElement> options=s.getOptions();
              for (WebElement c:options) {
            	  System.out.println(c.getText());
              }
         //Fetch getAllSelectedOptions
              List<WebElement> list=s.getAllSelectedOptions();
              for (WebElement c:list) {
            	  System.out.println("Options :"+c.getText());
              }
         //Fetch The First Selected Option
              System.out.println("First selected Option:"+s.getFirstSelectedOption().getText());
           // Check Whether The DD Is Multi Select DD
              System.out.println("Multi Select DD:"+s.isMultiple());
		//Close The Browser
		driver.quit();
	}

}
