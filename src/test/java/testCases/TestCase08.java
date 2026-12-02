package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import configuration.ConfigReader;
import pages.HomePage;
import pages.LoginPage;
import pages.ProductPage;
import pages.WishListPage;

public class TestCase08 extends BaseTest {

	@Test
	public void wishListValidation() {

		// 1. Initialize Page Objects & Navigate
		HomePage homePage = new HomePage(driver);
		homePage.handleContinueModal();
		homePage.navigateToSignIn();

		// 2. Read test data dynamically from config
		String email = ConfigReader.getProperty("userEmail");
		String password = ConfigReader.getProperty("userPassword");

		// 3. Perform Login
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login(email, password);

		String searchTerm = ConfigReader.getProperty("productName5");
		homePage.navigateToSearchBox(searchTerm);
		homePage.navigateToSearchIcon();
		
		ProductPage productPage = new ProductPage(driver);
		productPage.productName5();
		productPage.switchToProductWindow();
		productPage.wishLishtAction();
		
		// Initialize WishListPage
		WishListPage wishListPage = new WishListPage(driver);

		// 1. Assert product is present in wishlist
		Assert.assertTrue(wishListPage.isProductDisplayed(), "Product was not found in the wishlist!");

		// 2. Click delete button
		wishListPage.clickDelete();

		// 3. Assert deletion badge is visible
		Assert.assertTrue(wishListPage.isDeletedBadgeDisplayed(), "Deletion confirmation message not visible.");
		
		
		

	}
}
