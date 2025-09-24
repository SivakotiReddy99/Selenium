package PomUtilization;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class POMFBPage {

	//Declare
			@FindBy(id="name")
			private WebElement Name;
			
			@FindBy(id="email")
			private WebElement Email;
			
			@FindBy(id="password")
			private WebElement Password;
			
			@FindBy(xpath="//button[text()='Register']")
			private WebElement Button;
			public POMFBPage(WebDriver driver) {
				// TODO Auto-generated constructor stub
			}

			//Initialization
			public void PomFbPage(WebDriver driver) {
				PageFactory.initElements(driver, this);
			}
			
		//Utilization
//			public WebElement getName() {
//				return Name;
//			}
			public void getName(String user) {
				Name.sendKeys(user);
			}

//			public WebElement getEmail() {
//				return Email;
//			}
			public void getEmail(String email) {
				Email.sendKeys(email);
			}
//			public WebElement getPassword() {
//			return Password;
//		}
		public void getPassword(String password) {
			Password.sendKeys(password);
		}
		
//		public WebElement getButton() {
//			return Button;
//		}
		public void getButton() {
			Button.click();
		
	}

}
