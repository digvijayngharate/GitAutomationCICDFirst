package Tutorial2025_TestNG.Tutorial2025_TestNG;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Tutorial2025_TestNG_Project_Abstract_Classes.AbstractComponents;

public class ProductCatalogue extends AbstractComponents {
	WebDriver driver;

	public ProductCatalogue(WebDriver driver) {
		// TODO Auto-generated constructor stub
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(css = ".mb-3")
	List<WebElement> productList;

	By productsBy = By.cssSelector(".mb-3");
	By productCardHeader = By.cssSelector("b");
	By actualProduct = By.cssSelector(".card-body button:last-of-type");

	WebElement prodList;

	public List<WebElement> getProductList() {
		visibilityOfElementLocated(productsBy);
		return productList;
	}

	public WebElement getProduct(String ProductName) {
		prodList = productList.stream()
				.filter(products -> products.findElement(productCardHeader).getText().equals(ProductName)).findFirst()
				.orElse(null);
		return prodList;
	}

	public void selectActualProduct() {
		prodList.findElement(actualProduct).click();
	}
}
