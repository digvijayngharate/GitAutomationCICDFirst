package Tutorial2025_TestNG.Tutorial2025_TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Tutorial2025_TestNG_Project_Abstract_Classes.AbstractComponents;

public class LoginPage extends AbstractComponents
{
	WebDriver driver;

	public LoginPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "userEmail")
	WebElement userEmail;

	@FindBy(id = "userPassword")
	WebElement userPassword;
	
	@FindBy(id = "login")
	WebElement loginButton;
	
	
	public void openURL()
	{
		driver.get("https://rahulshettyacademy.com/client/");
	}
	
	public void loginToApplication(String Email, String Password)
	{
		userEmail.sendKeys(Email);
		userPassword.sendKeys(Password);
		loginButton.click();
	}
	
	
}
