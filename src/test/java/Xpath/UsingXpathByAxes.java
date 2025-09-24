package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathByAxes {

	public static void main(String[] args) throws InterruptedException {
		//Launch Chjrome Browser
		WebDriver driver=new ChromeDriver();
		//Maximize The Window
		driver.manage().window().maximize();
		//Navigate To An Application
		driver.get("https://www.flipkart.com/");
		//Identify Search Text Field And Pass The Text
		driver.findElement(By.name("q")).sendKeys("mobile" + Keys.ENTER);
		
		//Identify The Dynamic Element Using Ancentor And descentor Axes
		WebElement price=driver.findElement(By.xpath("//div[contains(text(),'REDMI A3X (Olive Green, 128 GB)')]/../../div/div/div/div[@class='Nx9bqj _4b5DiR']"));
		//Using Parent And Child Axes
         //div[text()='REDMI A3X (Olive Green, 128 GB)']/parent::div/parent::div/child::div[@class="col col-5-12 BfVC2z"/::div/child::div/child::div[@class="Nx9bqj _4b5DiR"]
		
        //Using Following And Preceding Siblibg
		//html/head/link/following-sibling::meta/following-sibling::script/preceding-sibling::link
		
		System.out.println(price.getText());
		//Close The Browser
		driver.quit();
		
	}

}
