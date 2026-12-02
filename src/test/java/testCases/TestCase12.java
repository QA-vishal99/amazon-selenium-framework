package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import configuration.ConfigReader;
import pages.HomePage;
import pages.ProductPage;

public class TestCase12 extends BaseTest {

	@Test
	public void locationChange() {

		HomePage homePage = new HomePage(driver);
		String searchTerm = ConfigReader.getProperty("productName5");
		homePage.navigateToSearchBox(searchTerm);
		homePage.navigateToSearchIcon();

		ProductPage productPage = new ProductPage(driver);
		productPage.prdtCartBtn2();
		productPage.switchToProductWindow();
		
		String pincode = ConfigReader.getProperty("pincode");
		productPage.pincodeChange(pincode);
		String locationText = productPage.locationText();
		System.out.println(locationText);
		Assert.assertTrue(locationText.contains(pincode), 
			    "Expected pincode " + pincode + " was not found in: " + locationText);
		
		
		

	}
}
