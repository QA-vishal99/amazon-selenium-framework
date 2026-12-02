package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import configuration.ConfigReader;
import pages.HomePage;
import pages.ProductPage;

public class TestCase02 extends BaseTest {

	@Test
	public void cartCount() {

		HomePage homePage = new HomePage(driver);
		String searchTerm = ConfigReader.getProperty("productName1");
		homePage.navigateToSearchBox(searchTerm);
		homePage.navigateToSearchIcon();

		ProductPage productPage = new ProductPage(driver);
		productPage.clickOnProduct();
		productPage.switchToProductWindow();

		int initialCount = productPage.getCartCount();
		productPage.clickAddToCart();
		int updatedCount = productPage.getCartCount();

		Assert.assertEquals(updatedCount, initialCount + 1, "Cart count failed to increment by 1!");
		
	}

}
