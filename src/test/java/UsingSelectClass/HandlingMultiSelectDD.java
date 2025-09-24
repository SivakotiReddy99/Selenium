package UsingSelectClass;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlingMultiSelectDD {

	public static void main(String[] args) throws InterruptedException {
		//Launch The Browser
				WebDriver driver=new ChromeDriver();
				//Maximize The Window
				driver.manage().window().maximize();
				//Implicit Wait
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				//Navigate To An Application
				driver.get("https://demoapps.qspiders.com/ui/dropdown/multiSelect?sublist=1");
				//Identify Drop Down Element
				WebElement multi_ssDD = driver.findElement(By.id("select-multiple-native"));
				Select s=new Select(multi_ssDD);
				//Select The Option Using Index,Value And Visible Text
				s.selectByIndex(2);
				Thread.sleep(3000);
				s.selectByValue("White Gold Plated Princess");
				Thread.sleep(3000);
				s.selectByValue("SanDisk SSD PLUS 1TB Internal SSD - SATA III 6 Gb/s");
				//Fetch All The Options
				List<WebElement> options = s.getOptions();
				for (WebElement ele:options) {
					System.out.println("ALL Options:"+ele.getText());
				}
				//Fetch all Selected Options
				List<WebElement> selected = s.getAllSelectedOptions();
				for (WebElement ele:selected) {
					System.out.println("Selected Options :"+ele.getText());
				}
				Thread.sleep(3000);
				//fetch first selected options
				System.out.println("First selected option:"+s.getFirstSelectedOption().getText());
				//check the drop down is multiple select or not
				System.out.println("multiselected dd:"+s.isMultiple());
				//Deselect The All The Options
				s.deselectAll();
				//Close The Browser
				driver.quit();

	}

}
