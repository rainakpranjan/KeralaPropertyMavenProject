package base_pkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import page_pkg.AddPropertyPage;
import page_pkg.HomePage;
import page_pkg.LoginPage;

public class BaseClass   //like a Parent class
{
//	public static is given so that it can be accessed from any class
	public static WebDriver driver;  
	public static LoginPage lg_obj;
	public static HomePage hm_obj;
	public static AddPropertyPage ap_obj;
	
	public static ExtentSparkReporter reporter;
	public static ExtentReports extent;
	public static ExtentTest test;
	
	@BeforeTest
	public void setUp()
	{
		reporter = new ExtentSparkReporter("./Reports/KeralaPropTestReport.html");
		reporter.config().setDocumentTitle("Kerala Property Automation Report");
		reporter.config().setReportName("Functional Test");
		reporter.config().setTheme(Theme.DARK);
		
		extent = new ExtentReports();
		extent.attachReporter(reporter);
		
		extent.setSystemInfo("Host Name", "Local host");
		extent.setSystemInfo("OS", "Windows 11");
		extent.setSystemInfo("Tester name", "Raina Ranjan");
		extent.setSystemInfo("Browser name", "Chrome");
		
		driver = new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
	}
	
	@BeforeMethod
	public void obj_method()
	{
		 lg_obj = new LoginPage(driver);
		 hm_obj = new HomePage(driver);
		 ap_obj = new AddPropertyPage(driver);
	}
	
	@AfterMethod
	public void aftmthd(ITestResult result)
	{
		if(result.getStatus() == ITestResult.FAILURE)
		{
			test.log(Status.FAIL, "Test Case Failed is " + result.getName());
			test.log(Status.FAIL, "Test Case Failed is " + result.getThrowable());
		}
		else if(result.getStatus() == ITestResult.SUCCESS)
		{
			test.pass("Test Passed: " + result.getName());
		}
		else if(result.getStatus() == ITestResult.SKIP)
		{
			test.skip("Test Skipped: " + result.getName());
		}
	}
	
	@AfterTest
	public void teardown()
	{
	  extent.flush(); 	
	  driver.quit();
	}

}
