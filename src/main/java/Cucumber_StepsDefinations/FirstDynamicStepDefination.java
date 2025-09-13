package Cucumber_StepsDefinations;

import org.openqa.selenium.WebDriver;

import Tutorial2025_TestNG.Tutorial2025_TestNG.LoginPage;
import io.cucumber.java.en.Given;

public class FirstDynamicStepDefination extends LoginPage {

	LoginPage loginPage;

	public FirstDynamicStepDefination(WebDriver driver) {
		super(driver);

	}

	@Given("I landed on ecommerce page")
	public void I_landed_on_ecommerce_page() {
		openURL();

	}

	@Given("^Logged in with username (.+) and password (.+)$")
	public void Logged_in_with_username_and_password(String username, String password) {
		loginToApplication(username, password);
	}

}