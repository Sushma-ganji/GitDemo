package test;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class PS {

	@BeforeMethod
	public void BeforeRun() {
		System.out.println("Parent Before Run");
	}

	@BeforeClass
	public void testMethod() {
		System.out.println("Parent Method class");
	}

	public void testMethod2() {
		System.out.println("Parent Method2");
	}

	@AfterMethod
	public void AfterRun() {
		System.out.println("Parent After Run");
	}

}
