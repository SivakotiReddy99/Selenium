package BaseClassUtility;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class BaseClass {
	@BeforeSuite
	public void bs()
	{
		System.out.println("BS-Connect With The Data Base");
	}
	
	@AfterSuite
	public void as()
	{
		System.out.println("AS-Discon With The Data Base");
	}
	@BeforeTest
	public void bt() {
		System.out.println("BT-Configuring Parallel Exe");
	}
	@AfterTest
	public void at() {
		System.out.println("AT-Configuring Parallel Exe");
	}
	@BeforeClass
	public void bc() {
		System.out.println("BC-Launch The Browser");
		
	}
	@AfterClass
	public void ac() {
		System.out.println("AC- Quit The Browser");
	}
	@BeforeMethod
	public void bm() {
		System.out.println("BM-Log in");
	}
	@AfterMethod
	public void am() {
		System.out.println("AM-Log Out");
	}

}
