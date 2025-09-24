package UsingAssertions;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class UsingSoftAssert {
	@Test
	public void hardassert() {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.flipkart.com/");
		//validate the browser
		
//		if(driver.getTitle().contains("Online Shopping Site for Mobiles, Electronics, Furniture")) {
//			System.out.println("test pass");
//		}
//		else {
//			System.out.println("test fail");
//		}
		//using soft assert
		SoftAssert sa = new SoftAssert(); 
//		sa.assertEquals(driver.getTitle(), "Online Shopping Site for Mobiles, Electronics, Furniture, Grocery, Lifestyle, Books & More. Best Offers!");
//		sa.assertNotEquals(driver.getTitle(), "Online Shopping Site for Mobiles, Electronics, Furniture, Grocery, Lifestyle, Books & More. Best Offers!");
//		sa.assertNull(driver);
//		sa.assertNotNull(driver);
//		sa.assertTrue(driver.getTitle().contains("Online Shopping Site for Mobiles"));
//		sa.assertFalse(driver.getTitle().contains(" Grocery, Lifestyle, Books & More. Best Offers!"));
		
		sa.assertAll();
		driver.quit();
		
	}


}
