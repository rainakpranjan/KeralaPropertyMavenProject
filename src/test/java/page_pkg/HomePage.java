package page_pkg;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage 
{
	WebDriver driver;
	
	//objectrepository
	@FindBy(xpath = "/html/body/header/div[2]/div/a[1]/img")WebElement logo;
	@FindBy(tagName = "a")List <WebElement> links;
	
	//method1
	public String tit_ver()
	{
		String title = driver.getTitle();
		return title;
	}
	
	//method2
	public boolean logo_val()
	{
		boolean logodis = logo.isDisplayed();
		return logodis;
	}
	
	//method3
	public int link_cnt()
	{
//		int no_links = links.size();
//		return no_links;
		return links.size();
	}
	
	//constructor
	public HomePage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
}
