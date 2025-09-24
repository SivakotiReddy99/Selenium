package WebElementMethod;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingIsSelected {

	public static void main(String[] args) throws InterruptedException {
		//Launch The Browser
		WebDriver driver=new ChromeDriver();
		//Maximize The Browser
		driver.manage().window().maximize();
		//Navigate To An Application
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		//Identify The Radio Button
		WebElement radiobtn=driver.findElement(By.id("pollanswers-2"));
		//Click On Radio Button
		radiobtn.click();
		Thread.sleep(3000);
		if (radiobtn.isSelected()) {
			System.out.println("Good Radiobtn Is Selected");
		}
		else {
			System.out.println("Good Radiobtn Is Not Displayed");
		}
		driver.quit();
	}

}
