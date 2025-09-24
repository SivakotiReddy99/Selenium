package HandlingPopUps;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingChildWindowPopUp {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.name("q")).sendKeys("mobile"+Keys.ENTER);
		Thread.sleep(3000);
		String pwid = driver.getWindowHandle();
		driver.findElement(By.xpath("//div[text()='Nokia 5310 DS Keypad Mobile, FM Radio,Camera with Flash (8MB RAM)']")).click();
		Thread.sleep(3000);
	       Set<String> wids = driver.getWindowHandles();
	       for (String s : wids) {
	    	   driver.switchTo().window(s);
	    	   if (driver.getTitle().contains("Nokia 5310 DS Keypad Mobile, FM Radio,Camera with Flash (8MB RAM)")) {
	    		   driver.findElement(By.xpath("//button[text()='Add to cart']")).click();
	    			Thread.sleep(3000);
			}
		}
		driver.switchTo().window(pwid);
		Thread.sleep(3000);
		System.out.println("parent window title :" + driver.getTitle());
		//driver.quit();

	}

}
