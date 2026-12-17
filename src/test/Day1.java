package test;

import org.testng.annotations.Test;

public class Day1 {

	// Need to have a @test Annotation followed by method

	// Can define multiple tests from single class

	// Test Suite-> Test Folder(Shell/Module)->test cases - testng.xml file

	// Can Modularize the testcases based up on functionality and trigger them
	// accordingly

	// include and exclude option and also eg: like *

	// Annotation -
	// Before/AfterSuite,Before/AfterClass,Before/AfterTest,Before/AfterMethod

	// groups

	// dependsOnMethods

	// enabled=false -->Skip and timeOut=4000 (ms) by testng helper attribute

	// Parameterising concept in both suite level and test folder level - drive the
	// data from testng.xml file (one way)

	// DataProvider Paramterization - drive the data by paramterising using data
	// provider annotation (other way)

	// Listeners Interface - eg: if any step failure captures using this listeners
	// and also like for logs - which listens the testcase execution status

	// Parallel execution and generating reports

	@Test
	public void demo() {
		System.out.println("Hello");
	}

	@Test(groups = { "Smoke" })
	public void demo2() {
		System.out.println("HelloWorld");
	}

	public void demoTesting() {
		System.out.println("Testing");
	}

	public void developmentTeam() {
		System.out.println("Team");
	}

}
