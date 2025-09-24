package TestNg;

import org.testng.annotations.Test;

public class UsingDependsOnMethod {
	@Test(dependsOnMethods = "Reg")
	//(enabled = true)
	public void login() {
		System.out.println("login");
		
	}
	@Test(enabled = true)
	//(enabled = true)
	public void Reg() {
		System.out.println("Reg");
	}
	@Test(enabled = true,dependsOnMethods = "login")
	//(enabled = true)
	public void create() {
		System.out.println("Create");

      }
}
