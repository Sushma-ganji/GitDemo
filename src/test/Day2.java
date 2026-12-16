package test;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Day2 {

	@BeforeClass
	public void bfClass() {
		System.out.println("Before Class");
	}

	@AfterClass
	public void afClass() {
		System.out.println("After Class");
	}

	@Test
	public void test() {
		System.out.println("2nd class");
		Assert.assertTrue(false);
	}

}
