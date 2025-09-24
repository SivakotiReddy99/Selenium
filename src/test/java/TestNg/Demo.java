package TestNg;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Demo {
	@Test
	public void sel()
	{
		System.out.println("message");
		Reporter.log("hii");
		Reporter.log("hello",true);

    }
}
