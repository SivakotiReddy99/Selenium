package automationselenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsageOfGet {

		public static void main(String[] args) {
			//Instantiate The Browser Specific Class
			WebDriver d = new ChromeDriver();
			//Trigger The Main URL
			d.get("https://www.whatsapp.com/");
			String f = d.getTitle();
			System.out.println(f);
	
		}
	}