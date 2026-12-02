package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import configuration.ConfigReader;
import pages.BasePage;
import pages.CartPage;
import pages.HomePage;
import pages.ProductPage;

public class TestCase13 extends BaseTest{
	
	
  @Test
  public void deleteProductValidation() {
	  
	    HomePage homePage = new HomePage(driver);
		String searchTerm = ConfigReader.getProperty("productName5");
		homePage.navigateToSearchBox(searchTerm);
		homePage.navigateToSearchIcon();
		
		ProductPage productPage = new ProductPage(driver);
		productPage.prdtCartBtn1();
		productPage.goToCart();
		
		CartPage cartPage = new CartPage(driver);
		cartPage.deleteBttn();
		
		BasePage basePage = new BasePage(driver);
		basePage.navigateBack();
		basePage.navigateBack();
		
		String cartCount = homePage.getEmptyCartMessage();
		System.out.println(cartCount);
        String expected = "0";
		
		Assert.assertEquals(cartCount, expected, "Empty cart header text mismatch!");
	  
	  
	  
  }
}
