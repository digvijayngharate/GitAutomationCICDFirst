package Tutorial2025_TestNG.Tutorial2025_TestNG;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import BasePackage.BaseTest;
import BasePackage.Retry;

public class FirstDynamicTest extends BaseTest {

	@Test(dataProvider = "getData",retryAnalyzer = Retry.class)
	public void firstTest(HashMap<String, String> input) throws IOException, InterruptedException {
		ProductCatalogue productCatalogue = new ProductCatalogue(driver);

		loginPage.loginToApplication(input.get("Email"), input.get("Password"));

		productCatalogue.getProductList();
		productCatalogue.getProduct(input.get("ProductName"));
		productCatalogue.selectActualProduct();
		Thread.sleep(2000);

	}
//
//	@Test(dependsOnMethods = { "firstTest" })
//	public void secondTest() throws IOException {
//		loginPage.loginToApplication("TestDemo@yopmail.com", "Digya09@");
//		MyCart myCart = new MyCart(driver);
//		myCart.clickCart();
//		myCart.getProductList();
//		myCart.getProductFromCart("ADIDAS ORIGINAL");
//	}
//	

	// DaataProvider Logic1
//	@DataProvider
//	public Object getData()
//	{
//		return new Object[][] {{"TestDemo@yopmail.com","Digya09@","ADIDAS ORIGINAL"},{"TestDemo@yopmail.com","Digya09@","ADIDAS ORIGINAL"}};
//	}
	

	// DataProvider Logic2
	@DataProvider
	public Object getData() {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("Email", "TestDemo@yopmail.com");
		map.put("Password", "Digya09@");
		map.put("ProductName", "ADIDAS ORIGINAL");

		HashMap<String, String> map1 = new HashMap<String, String>();
		map1.put("Email", "TestDemo@yopmail.com");
		map1.put("Password", "Digya09@");
		map1.put("ProductName", "ADIDAS ORIGINAL");

		return new Object[][] { { map }, { map1 } };
	}

}
