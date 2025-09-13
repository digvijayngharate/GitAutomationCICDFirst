package Tutorial2025_TestNG.Tutorial2025_TestNG;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import com.github.dockerjava.api.model.Driver;

import Tutorial2025_TestNG_Project_Abstract_Classes.AbstractComponents;

public class MyCart extends AbstractComponents {
	WebDriver driver;

	public MyCart(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(css = ".cartWrap ")
	List<WebElement> CartWrap;

	@FindBy(css = ".fa.fa-shopping-cart")
	WebElement CartButton;

	By productsBy = By.cssSelector(".cartWrap");

	WebElement cartList;

	public List<WebElement> getProductList() {
		visibilityOfElementLocated(productsBy);
		return CartWrap;
	}

	public void clickCart() {
		CartButton.click();
	}

	public WebElement getProductFromCart(String ProductName) {
		cartList = CartWrap.stream().filter(
				cartproduct -> cartproduct.findElement(By.cssSelector("h3")).getText().equalsIgnoreCase(ProductName))
				.findFirst().orElse(null);
		Assert.assertTrue(true);
		return cartList;
	}

}
