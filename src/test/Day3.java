package test;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.beust.jcommander.Parameter;

public class Day3 {

	@Parameters({ "URL", "ApiKey" })
	@Test
	public void WebLoginHomeLoan(String url, String key) {
		// Selenium
		System.out.println("Web" + url + key);
	}

	@BeforeTest
	public void firstExecution() {
		System.out.println("First Execute");
	}

	@Test(groups = { "Smoke" })
	public void MobileLoginHomeLoan() {
		// Appium
		System.out.println("Mobile");
	}

	@BeforeMethod
	public void bfMethod() {
		System.out.println("Before everytest method in day 3");
	}

	@AfterSuite
	public void bfSuite() {
		System.out.println("Last Suite");
	}

	@Test(dependsOnMethods = { "WebLoginHomeLoan" })
	public void LoginAPIHomeLoan() {
		// Rest Api Automation
		System.out.println("Rest API");
	}

	@Test(enabled = true, dataProvider = "getData")
	public void TestLoginHomeLoan(String username, String Password) {
		// Selenium
		System.out.println("Test" + username + " " + Password);
	}

	@Test(timeOut = 4000)
	public void timeLoginHomeLoan() {
		// Selenium
		System.out.println("time");
	}

	@DataProvider
	public Object[][] getData() {

		// 1st combination - username and Password -> Good Credit History
		// 2nd combination - username and Password -> No Credit History
		// 3rd combination - username and Password -> Fradulent Credit History

		Object[][] data = new Object[3][2]; // repeating 3 times using 2 parameter fields
		data[0][0] = "firstsetusername";
		data[0][1] = "password";
		//
		data[1][0] = "secondsetusername";
		data[1][1] = "secondpassord";
		//
		data[2][0] = "thirdsetusername";
		data[2][1] = "thirdpassword";

		return data;
	}

}
