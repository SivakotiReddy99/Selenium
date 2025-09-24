package Task;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;
import java.util.logging.FileHandler;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ShoppersStackApplication {

	public static void main(String[] args) throws InterruptedException, IOException {
		//Lanch The Browser
		WebDriver driver=new ChromeDriver();
		//Maximize The Window
		driver.manage().window().maximize();
		//Implicit Wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
		//Navigate To An Shoppers Stack Application
		driver.get("https://shoppersstack.com/");
		Thread.sleep(3000);
		//Mouse Over On Kids
		WebElement kids=driver.findElement(By.xpath("//a[text()='Kids']"));
		Actions act = new Actions(driver);
		act.moveToElement(kids).perform();
		Thread.sleep(3000);//a[@href='/sub-category/boys-tshirt']
		//Identify The T-Shirts And Click On It
		driver.findElement(By.xpath("//a[text()='T-Shirts']")).click();
		  //Identify  The T-Shirt And Click On It
		driver.findElement(By.xpath("//span[text()='Boys Printed Pure Cotton T Shirt']")).click();
		//Identify Compare Button Click On It
		driver.findElement(By.xpath("//*[@class='MuiSvgIcon-root MuiSvgIcon-colorPrimary MuiSvgIcon-fontSizeMedium css-2c7buj']")).click();
		Thread.sleep(3000);
		//Identify The Amazon Window and Maximize It
		Set<String> allWindows = driver.getWindowHandles();
		       for(String  string: allWindows) {
		    		   driver.switchTo().window(string);
		    		   if(driver.getTitle().contains("Amazon.in")){
		    	  Thread.sleep(3000);
		    	  }
		       }
		       //Maximize The Amazon Window
		      driver.manage().window().maximize();
		      WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
		        searchBox.sendKeys("Mobiles");
		        driver.findElement(By.id("nav-search-submit-button")).click();

		        // Take screenshot
		        TakesScreenshot ts = (TakesScreenshot) driver;
		        File src = ts.getScreenshotAs(OutputType.FILE);
		        File dest = new File("./amazon_mobiles.png");
		        FileUtils.copyFile(src, dest);

		        System.out.println("Screenshot saved as amazon_mobiles.png");
	      driver.quit();
	}

}
