package TestNg;

import org.testng.annotations.Test;

public class UsingEnabled {
	@Test(enabled = true)
	public void login() {
		System.out.println("login");
		
	}
	@Test(enabled = true)
	public void Reg() {
		System.out.println("Reg");
	}
	@Test(enabled = true)
	public void create() {
		System.out.println("Create");

}
}
