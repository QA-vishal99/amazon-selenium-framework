package testCases;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.HomePage;
import pages.ProductPage;

public class TestCase15 extends BaseTest {
	
	
  @Test
  public void priceFilterValidation() {
	  
	  HomePage homePage = new HomePage(driver);
      homePage.categoryBtn();
      ProductPage productPage = new ProductPage(driver);
      
      List<Integer> prices = productPage.getProductPrices();

      int minPrice = 30000;
      int maxPrice = 50000;

      for (int price : prices) {
          Assert.assertTrue(price >= minPrice && price <= maxPrice, 
              "Price " + price + " is outside the expected range (" + minPrice + " - " + maxPrice + ")");
      }
	  
	  
	  
	  
  }
}
