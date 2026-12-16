package test;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listeners implements ITestListener {

	// ITestListener interface which implements TestNg listeners

	@Override
	public void onTestStart(ITestResult result) {

	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("Successfully executed listeners pass code");
	}

	@Override
	public void onTestFailure(ITestResult result) {

		// screenshot Code
		// response if API is Failed
		System.out.println("Failed script:" + result.getName());
	}

	@Override
	public void onTestSkipped(ITestResult result) {

	}

	@Override
	public void onStart(ITestContext context) {

	}

	@Override
	public void onFinish(ITestContext context) {

	}
}
