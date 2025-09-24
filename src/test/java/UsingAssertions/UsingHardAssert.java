package UsingAssertions;

	import java.time.Duration;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.Assert;
	import org.testng.annotations.Test;

	public class UsingHardAssert {
	       
		@Test
		public void hardassert() {
			//launch the browser
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get("https://www.flipkart.com/");
			//validate the browser
//			if(driver.getTitle().contains("Online Shopping Site for Mobiles, Electronics, Furniture")) {
//				System.out.println("test pass");
//			}
//			else {
//				System.out.println("test fail");
//			}
			//using hard assert
			//Assert.assertEquals(driver.getTitle(), "Online Shopping Site for Mobiles, Electronics, Furniture, Grocery, Lifestyle, Books & More. Best Offers!");
			//Assert.assertNotEquals(driver.getTitle(), "Online Shopping Site for Mobiles, Electronics, Furniture, Grocery, Lifestyle, Books & More. Best Offers!");
//			Assert.assertNull(driver);
//			Assert.assertNotNull(driver);
			Assert.assertTrue(driver.getTitle().contains("Online Shopping Site for Mobiles"));
//			Assert.assertFalse(driver.getTitle().contains(" Grocery, Lifestyle, Books & More. Best Offers!"));
//			Assert.fail();
			driver.quit();
			
		}
	}

