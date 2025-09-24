package WebElementMethod;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingValidationMethods {

	public static void main(String[] args) throws InterruptedException {
		//Launch The Chrome Browser
		WebDriver driver=new ChromeDriver();
		//Maimixe The Browser
		driver.manage().window().maximize();
		//Navigate To An Application
		driver.get("https://www.flipkart.com/");
		//Identify The Search Text Field
		WebElement searchTF=driver.findElement(By.name("q"));
		//Check Whether Search TF Is Displayed On The WebPage
		if(searchTF.isDisplayed()) {
			searchTF.sendKeys("mobile");
		}
		else {
			System.out.println("Element Is Not Displayed On The WebPage");
		}
		//Identify Search Button
		WebElement searchBttn=driver.findElement(By.xpath("//*[name()='svg'][@width='24']"));
		//Check Whether The Search Button Is Enabled If Enabled Click On It
		if(searchBttn.isEnabled()){
			searchBttn.click();
		}
		else {
			System.out.println("Search Bttn Is Disabled: Test Fail");
		}
		//Identify Apple Check Box
		WebElement apple_CB=driver.findElement(By.xpath("//div[text()='Apple']/../div[@class='XqNaEv']"));
		//Click On The Check Box   
		   apple_CB.click();
		//Check Whether The Check Box Is Selected
		 if(apple_CB.isSelected()) {
			 
		 System.out.println("Apple Check Box Is Selected");
				
		 }	     
		        else {
		        	System.out.println("Apple Check Box Is Not Selected");
		    }
		 //Close The Browser
		 driver.quit();
		       
	}

}
