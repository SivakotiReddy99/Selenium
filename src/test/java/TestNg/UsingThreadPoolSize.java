package TestNg;

import org.testng.annotations.Test;

public class UsingThreadPoolSize {
	@Test(dependsOnMethods = "Reg",threadPoolSize = 3)
	//(enabled = true)
	public void login() {
		System.out.println("login");
		
	}
	@Test(enabled = true,threadPoolSize = 3)
	//(enabled = true)
	public void Reg() {
		System.out.println("Reg");
	}
	@Test(enabled = true,dependsOnMethods = "login",threadPoolSize = 3)
	//(enabled = true)
	public void create() {
		System.out.println("Create");

    }
}
