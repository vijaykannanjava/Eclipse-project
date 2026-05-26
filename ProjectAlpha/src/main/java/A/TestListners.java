package A;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListners implements ITestListener{

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("Test Passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
	System.out.println("Test Failed");
	}
	}
