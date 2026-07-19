package test_pkg;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base_pkg.BaseClass;
import utilities_pkg.Kp_Excelutils;

public class LoginTest extends BaseClass
{
	@DataProvider(name = "loginData")
	public Object[][] getData() throws Exception
	{
		String path = "C:\\Users\\RAINA\\Desktop\\Selenium Config\\TestData.xlsx";
		String sheet = "KeralaProp";
		return Kp_Excelutils.getTestData(path, sheet);    //calling getTestData of Kp_Excelutils class
	}
	
	@Test(dataProvider = "loginData", priority = 1)
	public void login_methd(String un, String pswd) throws Exception
	{ 
		test = extent.createTest("Login");
		driver.get("https://keralaproperty.in/member/login/");
		lg_obj.login(un, pswd);
		Thread.sleep(2000);
		
		String actualurl = lg_obj.login_val();
		String expectedurl = "https://keralaproperty.in/member/myhome/";
		Assert.assertEquals(actualurl,expectedurl);
		//or	Assert.assertEquals(actualurl,"https://keralaproperty.in/member/myhome/");
	}
	
}
