package page_pkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;


public class AddPropertyPage 
{
	WebDriver driver;
	Select slt;
	
	//objectrepository
	@FindBy(xpath = "/html/body/div[3]/div/div/div[1]/div/ul/li[3]/a")WebElement addprop;
	
	@FindBy(id = "proptype")WebElement prop_for;
	@FindBy(id = "listtype")WebElement list_pln;
	
	@FindBy(id = "proplabel")WebElement prop_lab;
	@FindBy(xpath = "//*[@id=\"propcategory\"]")WebElement cat;
	@FindBy(id = "propcost")WebElement exp_prc;
	@FindBy(id = "propbeds")WebElement bed;
	@FindBy(id = "propbaths")WebElement bath;
	@FindBy(id = "district")WebElement dis;
	@FindBy(id = "proplocation")WebElement loc;
	@FindBy(id = "propaddress")WebElement add;
	
	@FindBy(id = "introlabel")WebElement titl;
	@FindBy(xpath = "//*[@id=\"frm_property\"]/div[9]/div/div/iframe")WebElement iframeelement;
	@FindBy(xpath = "/html/body")WebElement summary;
	@FindBy(id = "userfile")WebElement prop_photo;
	
	//methods
	public void prop_list() throws Exception
	{
		addprop.click();
		
		Thread.sleep(3000);
		
		slt = new Select(prop_for);
		slt.selectByVisibleText("Rental");
		slt = new Select(list_pln);
		slt.selectByVisibleText("Featured Listing");
	}
	
	public void prop_info() throws Exception
	{
		prop_lab.sendKeys("ABC");
		slt = new Select(cat);
		slt.selectByValue("7");
		exp_prc.sendKeys("15000");
		bed.sendKeys("2");
		bath.sendKeys("3");
		slt = new Select(dis);
		slt.selectByVisibleText("Ernakulam");
		
		Thread.sleep(3000);
		
		slt = new Select(loc);
		slt.selectByVisibleText("Kakkanad");
		add.sendKeys("Abc House, Hariharnagar 123");
	}
	
	public void prop_summ() throws Exception
	{
		titl.sendKeys("Rental Flat");
		
		driver.switchTo().frame(iframeelement);
		Thread.sleep(2000);
		summary.click();
		summary.sendKeys("Qwerttyuui");
		driver.switchTo().defaultContent();
		
		prop_photo.sendKeys("C:\\Users\\RAINA\\Desktop\\Selenium Config\\Screenshots\\Rediff.png");
	}
	
	//constructor
	public AddPropertyPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
}
