package BasePackage;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import Tutorial2025_TestNG_Project_Abstract_Classes.ExtendReportsBase;

public class Listeners extends BaseTest implements ITestListener {
	ExtentReports extentReports = ExtendReportsBase.exReport();
	ExtentTest test;
	ThreadLocal<ExtentTest> theLocal = new ThreadLocal<ExtentTest>(); // Thread-Safe

	@Override
	public void onTestStart(ITestResult result) {
		test = extentReports.createTest(result.getMethod().getMethodName());
		theLocal.set(test); // unique thread id
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		theLocal.get().log(Status.PASS, "Test Passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		try {
			driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
//		test.fail(result.getThrowable());
		theLocal.get().fail(result.getThrowable());
		String PathURL = null;
		try {
			PathURL = getScreenshot(result.getMethod().getMethodName(), driver);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		theLocal.get().addScreenCaptureFromPath(PathURL, result.getMethod().getMethodName());
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("Test Skipped: " + result.getName());
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		System.out.println("Test failed but within success %: " + result.getName());
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("Test Started: " + context.getName());
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("Test Finished: " + context.getName());
		extentReports.flush();
	}

}
