package WebElementMethod;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingActionMethods {

	public static void main(String[] args) throws InterruptedException {
		//Launch Chrome Browser
		WebDriver driver=new ChromeDriver();
		//Maximize The Browser
		driver.manage().window().maximize();
		//Navigate To An Application
		driver.get("https://demowebshop.tricentis.com/");
		//Identify The Search Bar Text Field And Search Mobiles
		WebElement search=driver.findElement(By.id("small-searchterms"));
		search.sendKeys("mobiles");
		Thread.sleep(3000);
		//Clear The Search Bar Text Field
         search.clear();
         Thread.sleep(3000);
         search.sendKeys("computer");
         Thread.sleep(3000);
         //click on Submit
         search.submit();
         WebElement c=driver.findElement(By.id("As"));
         c.click();
         WebElement c1=driver.findElement(By.id("Isc"));
         c1.click();
         WebElement c2=driver.findElement(By.id("Sid"));
         c2.click();
         driver.findElement(By.xpath("//input[@class='button-1 search-button']")).click();
         Thread.sleep(3000);
         //Close The Browser
         driver.quit();
	}

}
