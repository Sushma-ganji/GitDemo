package test;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Day4 {

	@Test
	public void WebLoginCarLoan() {
		// Selenium
		System.out.println("WebCar");
	}

	@BeforeSuite
	public void bfSuite() {
		System.out.println("First Suite");
	}

	@AfterMethod
	public void afMethod() {
		System.out.println("After every test in day4");
	}

	@Test(groups = { "Smoke" })
	public void MobileLoginCarLoan() {
		// Appium
		System.out.println("MobileCar");
	}

	@AfterTest
	public void lastExecution() {
		System.out.println("Last Execution");
	}

	@Test
	public void LoginAPICarLoan() {
		// Rest Api Automation
		System.out.println("Rest API Car");
	}

	@Test
	public void MobileLoginCarLoan1() {
		// Appium
		System.out.println("MobileCar1");
	}

	@Test
	public void MobileLoginCarLoan2() {
		// Appium
		System.out.println("MobileCar2");
	}

	@Test
	public void MobileLoginCarLoan3() {
		// Appium
		System.out.println("MobileCar3");
	}

	@Test
	public void MobileLoginCarLoan4() {
		// Appium
		System.out.println("MobileCar4");
	}

}
