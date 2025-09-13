package Tutorial2025_TestNG_Project_Abstract_Classes;

import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtendReportsBase {

	public static ExtentReports exReport() {

		String path = System.getProperty("user.dir") + "\\ExtentReports\\index.html";

		ExtentSparkReporter extentSparkReporter = new ExtentSparkReporter(path);

		extentSparkReporter.config().setDocumentTitle("Extent Reports");

		ExtentReports extentReports = new ExtentReports();
		extentReports.attachReporter(extentSparkReporter);
		extentReports.setSystemInfo("Tester Name", "Digvijay");
		return extentReports;
	}

}
