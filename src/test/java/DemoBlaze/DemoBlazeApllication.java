package DemoBlaze;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoBlazeApllication {

	public static void main(String[] args) throws InterruptedException {
		//Launch The Browser
		WebDriver driver = new ChromeDriver();
		//Maximize The window
		driver.manage().window().maximize();
		//Implicitrly Wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        //Navigate To An Application
		driver.get("https://demoblaze.com/");
		//Identify Categeries
		driver.findElement(By.id("cat"));
		//Click On Laptops
		driver.findElement(By.xpath("//a[text()='Laptops']")).click();
		
		//Click On Third Product
		driver.findElement(By.xpath("//a[text()='MacBook air']")).click();
		Thread.sleep(3000);
		WebElement mac=driver.findElement(By.id("tbodyid"));
		System.out.println(mac.getText());
		//Identify The Add To Cart Button Click On It
		driver.findElement(By.xpath("//a[text()='Add to cart']")).click();
		//Identify The Cart Page And Click On It
		driver.findElement(By.xpath("//a[text()='Cart']")).click();
		//Remove The Product In Cart Page
		driver.findElement(By.xpath("//a[text()='Delete']")).click();
		WebElement empCart=driver.findElement(By.id("page-wrapper"));
	  if (empCart.isDisplayed()) {
	  System.out.println("Cart Is Empty");
	  }
	  else {
		  System.out.println("Cart Is Not Empty");
	  }
	  //Close The Browser
	  driver.quit();
	
	}

}
