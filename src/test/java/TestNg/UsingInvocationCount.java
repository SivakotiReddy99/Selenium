package TestNg;

import org.testng.annotations.Test;

public class UsingInvocationCount {
	@Test(priority=2,invocationCount = 3)
	public void login() {
		System.out.println("login");
		
	}
	@Test(priority = 1,invocationCount = 3)
	public void Reg() {
		System.out.println("Reg");
	}
	@Test(priority = 3,invocationCount = 3)
	public void create() {
		System.out.println("Create");

}
}
