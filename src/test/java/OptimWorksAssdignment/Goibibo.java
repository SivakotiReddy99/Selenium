package OptimWorksAssdignment;

import java.sql.Date;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Goibibo {

	public static void main(String[] args) {
	     
     ChromeOptions opt=new ChromeOptions();
     opt.addArguments("--Disable-Notifications");
     //Launch The Browser
     WebDriver driver= new ChromeDriver();
     driver.manage().window().maximize();
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
     driver.get("https://www.goibibo.com/");
     driver.findElement(By.xpath("//span[@class='logSprite icClose']")).click();
     //driver.findElement(By.xpath("//p[@class='sc-jlwmr-1 ewETUe']"));
     
     driver.findElement(By.xpath("//span[text()='From']/../p")).click();
     driver.findElement(By.xpath("//span[text()='From']/../input[@type='text']")).sendKeys("Delhi");
     driver.findElement(By.xpath("//span[text()='New Delhi, India']")).click();
     driver.findElement(By.xpath("//span[text()='To']/../input[@type='text']")).sendKeys("Hyderabad");
     driver.findElement(By.xpath("//span[text()='Hyderabad, India']")).click();
      Date d=new Date(0);
      SimpleDateFormat sim=new SimpleDateFormat("dd");
      String currentdate=sim.format(d);
      System.out.println(currentdate);
      
     
     
     
	}

}
