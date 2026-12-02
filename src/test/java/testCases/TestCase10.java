package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import configuration.ConfigReader;
import pages.CartPage;
import pages.HomePage;
import pages.ProductPage;

public class TestCase10 extends BaseTest {
	
	
  @Test
  public void emptyCartValidation() throws InterruptedException {
	  
	    HomePage homePage = new HomePage(driver);
		String searchTerm = ConfigReader.getProperty("productName1");
		homePage.navigateToSearchBox(searchTerm);
		homePage.navigateToSearchIcon();
		
		ProductPage productPage = new ProductPage(driver);
		productPage.cartBtn();
		productPage.goToCart();
		
		CartPage cartPage = new CartPage(driver);
		cartPage.deleteBtn();
		
		
		String actualMessage = cartPage.getEmptyCartMessage();
        String expectedMessage = "Your Amazon Cart is empty";
        System.out.println(actualMessage);
        
        Assert.assertEquals(actualMessage, expectedMessage, "Empty cart header text mismatch!");
        Assert.assertTrue(cartPage.isEmptyCartMessageDisplayed(), "Empty cart message is not visible.");
		
	  
  }
}
