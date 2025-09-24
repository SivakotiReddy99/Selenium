package TestNg;

import java.security.PublicKey;

import org.testng.annotations.Test;

public class UsingPriorityFlag {
	@Test(priority=2)
	public void login() {
		System.out.println("login");
		
	}
	@Test(priority = 1)
	public void Reg() {
		System.out.println("Reg");
	}
	@Test(priority = 3)
	public void create() {
		System.out.println("Create");
		
	}
}
