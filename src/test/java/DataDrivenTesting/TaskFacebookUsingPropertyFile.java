package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TaskFacebookUsingPropertyFile {

	public static void main(String[] args) throws IOException, InterruptedException {
		        //Step-01:Convert Physical File To Java Object
				FileInputStream fis=new FileInputStream("./src/test/resources/Data.PropertiesFacebook");
				//Step-02: Create An Object Of Properties
				Properties prop= new Properties();
				//Step-03: Load The Data From Java Object To Property Object
				prop.load(fis);
				//Step-4:Fetch The Data From Property Object Using Key
				String data=prop.getProperty("url");
				String data1=prop.getProperty("browser");
				String data2=prop.getProperty("username");
				String data3=prop.getProperty("password");
				String data4=prop.getProperty("timeouts");
				//Launch The Browser
				WebDriver driver=new ChromeDriver();
				//Maximize The Window
				driver.manage().window().maximize();
				//Implicit Wait
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				//Navigate To An Application
				driver.get(data);
				Thread.sleep(3000);
				//Identify The Email Id Text Field Enter The Text
				driver.findElement(By.id("email")).sendKeys(data2);
				Thread.sleep(3000);
				//Identify The Password Text Field and Enter The Text
				driver.findElement(By.id("pass")).sendKeys(data3);
				Thread.sleep(3000);
				//Identify The Log In Button And Click On It
				driver.findElement(By.xpath("//button[text()='Log in']")).click();
				Thread.sleep(3000);
				System.out.println(data);
				System.out.println(data1);
				System.out.println(data2);
				System.out.println(data3);
				System.out.println(data4);
				//close The Browser
				driver.quit();
	}

}
