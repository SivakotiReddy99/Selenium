package HandlingPopUps;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingAuthenticationPopUp {

	public static void main(String[] args) throws InterruptedException {
		//Launch The Browser
		WebDriver driver=new ChromeDriver();
		//Maximize The Window
		driver.manage().window().maximize();
		//Implicit Wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//Navigate To An Application With Credentials
		driver.get("https://admin:admin@basic-auth-git-main-shashis-projects-4fa03ca5.vercel.app/");
		Thread.sleep(3000);
		//Close The Browser
		driver.quit();
	}
}
