package test_pkg;

import org.testng.annotations.Test;

import base_pkg.BaseClass;

public class AddPropertyTest extends BaseClass
{
	@Test(priority = 1)
	public void addprop() throws Exception
	{
		test = extent.createTest("Add Property");
		ap_obj.prop_list();
		ap_obj.prop_info();
		ap_obj.prop_summ();
	}
	
}
