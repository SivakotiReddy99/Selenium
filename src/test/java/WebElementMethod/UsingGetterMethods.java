package WebElementMethod;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingGetterMethods {

	public static void main(String[] args) {
		//Launch The Browser
		WebDriver driver=new ChromeDriver();
		//Maximize The Window
		driver.manage().window().maximize();
		//Navigate To An Application
		driver.get("https://www.facebook.com/");
		//Identify  The Forgot Possward Link
		WebElement FP_Ele=driver.findElement(By.linkText("Forgotten password?"));
		// Fetch The Text
		System.out.println("Visible Text:"+FP_Ele.getText());
		//Fetch The TagName
		System.out.println("Tagname:"+FP_Ele.getTagName());
		//Fetch The Attribute Value
		System.out.println("Attribute Value:"+FP_Ele.getAttribute("id"));
		//Fetch The Size Of The  Element
		System.out.println("Size (Dimension class) Of The Element:"+FP_Ele.getSize());
		//Fetch The Location Of The Element
		System.out.println("Loaction (Point Class) of The Element:"+FP_Ele.getLocation());
		//Fetch The Size And Location Of The Element
		System.out.println(FP_Ele.getRect().getDimension());
		System.out.println(FP_Ele.getRect().getPoint());
		//Fetch The css Value Of The Element
		System.out.println("Css value:"+FP_Ele.getCssValue("color"));
		//Close The Browser
		driver.quit();
		
		
		
		
		

	}

}
