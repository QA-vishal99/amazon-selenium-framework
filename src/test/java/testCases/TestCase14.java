package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import configuration.ConfigReader;
import pages.BasePage;
import pages.CartPage;
import pages.HomePage;
import pages.LoginPage;
import pages.ProductPage;

public class TestCase14 extends BaseTest {
	
	
  @Test
  public void cartProductValidationAfterLogin() {
	  
	    HomePage homePage = new HomePage(driver);
		String searchTerm = ConfigReader.getProperty("productName5");
		homePage.navigateToSearchBox(searchTerm);
		homePage.navigateToSearchIcon();
		
		ProductPage productPage = new ProductPage(driver);
		productPage.prdtCartBtn1();
		productPage.goToCart();
		
		homePage.navigateToSignIn();

        String email = ConfigReader.getProperty("userEmail");
        String password = ConfigReader.getProperty("userPassword");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);
        
        BasePage basePage = new BasePage(driver);
        basePage.refreshPage();
        
        CartPage cartPage = new CartPage(driver);
        //String actual =cartPage.productText();
        
       // System.out.println(actual);
		//String expected = "Sony WH-1000XM5";
		
		//Assert.assertTrue(actual.contains(expected),"Validation Failed");
        
        //String cartCount = cartPage.cartText();
		//System.out.println(cartCount);
        String expected = "1";
        String cartCount = cartPage.cartText(expected);
		Assert.assertEquals(cartCount, expected, "Cart header text mismatch!");

	  
	  
	  
	  
  }
}
