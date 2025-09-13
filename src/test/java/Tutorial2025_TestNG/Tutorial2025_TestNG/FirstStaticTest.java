package Tutorial2025_TestNG.Tutorial2025_TestNG;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstStaticTest {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/client/");

		LoginPage loginPage = new LoginPage(driver);

		driver.findElement(By.id("userEmail")).sendKeys("TestDemo@yopmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Digya09@");
		driver.findElement(By.id("login")).click();

		Thread.sleep(5000);
		List<WebElement> productList = driver.findElements(By.cssSelector(".mb-3"));

		WebElement prodList = productList.stream()
				.filter(products -> products.findElement(By.cssSelector("b")).getText().equals("ADIDAS ORIGINAL"))
				.findFirst().orElse(null);
		prodList.findElement(By.cssSelector(".card-body button:last-of-type")).click();

	}

}
