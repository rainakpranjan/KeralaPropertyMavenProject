package test_pkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import base_pkg.BaseClass;

public class HomeTest extends BaseClass
{
	
	@Test(priority = 1)
	public void title_verf() 
	{
		test = extent.createTest("Title Verification");
//		HomePage hm_obj = new HomePage(driver);  this object creation is common so it is declared in baseclass inside @beforemethod to access it before each test method 
		//object created in baseclass so it can accessed as baseclass is extended to this test class
		String act_title = hm_obj.tit_ver();
		String exp_title = "Kerala Real Estate Website | Kerala Property";
		Assert.assertEquals(act_title, exp_title);
	}
	
	@Test(priority = 2)
	public void logo_valid()
	{
		test = extent.createTest("Logo Validation");
		boolean val = hm_obj.logo_val();
		Assert.assertTrue(val);
	}
	
	@Test(priority = 3)
	public void linkcount()
	{
		test = extent.createTest("Link Count");
		int num_links = hm_obj.link_cnt();
		System.out.println("Num of links in Home Page: " + num_links);
	}
}
