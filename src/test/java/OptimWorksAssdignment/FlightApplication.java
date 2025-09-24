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

public class FlightApplication {
		public static void main(String[] args) {

			ChromeOptions opt = new ChromeOptions();
			opt.addArguments("--disable-notifications");

			WebDriver driver = new ChromeDriver(opt);

			driver.manage().window().maximize();

			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

			driver.get("https://www.goibibo.com/");

			driver.findElement(By.xpath("//span[@class=\"logSprite icClose\"]")).click();

			driver.findElement(By.xpath("//p[@class=\"sc-jlwm9r-1 ewETUe\"]")).click();

			WebElement from = driver.findElement(By.xpath("//span[text()='From']/../p"));
			from.click();
			driver.findElement(By.xpath("//span[text()='From']/../input[@type=\"text\"]")).sendKeys("Delhi");
			driver.findElement(By.xpath("//span[text()='New Delhi, India']")).click();
			driver.findElement(By.xpath("//span[text()='To']/../input[@type=\"text\"]")).sendKeys("Hyderabad");
			driver.findElement(By.xpath("//span[text()='Hyderabad, India']")).click();

			// Fetch date after 7 days
			Date d= new Date(0);
			SimpleDateFormat sim = new SimpleDateFormat("dd");
			String currentdate = sim.format(d);
			System.out.println(currentdate);

			Calendar cal = sim.getCalendar();
			cal.add(Calendar.DAY_OF_MONTH, 7);
			String date = sim.format(cal.getTime()).replace("0", "");
			System.out.println(date);

			driver.findElement(By.xpath("//span[text()='Departure']")).click();
			driver.findElement(By.xpath("//div[contains(text(),'September')]/../../descendant::p[text()='" + date + "']"))
					.click();

			driver.findElement(By.xpath("//span[text()='Travellers & Class']")).click();
			driver.findElement(By.xpath("//p[text()='Adults']/../descendant::span[3]/*[name()='svg']")).click();
			driver.findElement(By.xpath("//p[text()='Children']/../descendant::span[3]/*[name()='svg']")).click();

			driver.findElement(By.xpath("//a[text()='Done']")).click();

			driver.findElement(By.xpath("//span[text()='SEARCH FLIGHTS']")).click();
			
			driver.findElement(By.xpath("//span[text()='GOT IT']")).click();
			driver.findElement(By.xpath("//p[contains(text(),'Departure F')]/../descendant::div[text()='6 am - 12 pm']")).click();
			
			driver.findElement(By.xpath("//p[text()=' IndiGo   ']/../../descendant::input[@type=\"checkbox\"]")).click();
			driver.findElement(By.xpath("//p[text()=' Air India   ']/../../descendant::input[@type=\"checkbox\"]")).click();

			driver.quit();
		}

	}