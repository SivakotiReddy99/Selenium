package HandlingFrames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFrameUsingIdValue {

	public static void main(String[] args) throws InterruptedException {
	   //Launch The Browser
		WebDriver driver=new ChromeDriver();
		//Maximize The Window
		driver.manage().window().maximize();
		//Implicit Wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//Navigate To An Application
		driver.get("https://www.zomato.com/Restaurents/reviews");
        Thread.sleep(3000);
        //Identify The Login Link
        driver.findElement(By.linkText("Log in")).click();
        Thread.sleep(3000);
        //Switch The Driver Control To The Frame
        driver.switchTo().frame("auth-login-ui");
        Thread.sleep(3000);
    
        //Identify The Phone Number TF
        driver.findElement(By.xpath("//input[@type='number']")).sendKeys("9876541230");
        Thread.sleep(3000);
        //Identify The Quit Icon
        driver.findElement(By.xpath("//h2[text()='Login']/following-sibling::i")).click();
        Thread.sleep(3000);
        //Switch The Driver Control To The Main WebPage
        driver.switchTo().defaultContent();
        Thread.sleep(3000);
        //Print Reviews Text
        WebElement reviews = driver.findElement(By.xpath("//h1"));
        System.out.println(reviews.getText());
        //Close The Browser
        driver.quit();
        
	}

}
