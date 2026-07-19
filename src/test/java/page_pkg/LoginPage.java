package page_pkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage 
{
	WebDriver driver;
	
	//object repository
	@FindBy(xpath = "//*[@id=\"ulogin\"]") WebElement username;
	@FindBy(xpath = "//*[@id=\"upass\"]") WebElement password;
	@FindBy(xpath = "//*[@id=\"sub_logbtn\"]") WebElement loginbtn;
	
	//method1
	public void login(String user, String pass)
	{
		username.sendKeys(user);
		password.sendKeys(pass);
		loginbtn.click();
	}
	
	//method2
	public String login_val()
	{
		String act_url = driver.getCurrentUrl();
		return act_url;
	}
	
	//constructor(not mandatory that it should be given at last, can also be given after object repository)
	//special type of method
	//same classname
	public LoginPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);  //initialize elements located when object is called
	}
}
