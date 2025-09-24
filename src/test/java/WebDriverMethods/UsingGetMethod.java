package WebDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingGetMethod {
  public static void main(String[] args) {
    //Laucnching The Browser
	  WebDriver driver=new ChromeDriver();
	  //Maximize The Browser
	  driver.manage().window().maximize();
	  
	  driver.get("https://www.jiomart.com/");
  }
}
