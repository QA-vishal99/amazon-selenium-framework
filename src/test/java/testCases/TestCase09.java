package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import configuration.ConfigReader;
import pages.CartDrawerPage;
import pages.HomePage;

public class TestCase09 extends BaseTest {

	@Test
	public void productCountIncrement() {

		HomePage homePage = new HomePage(driver);
		String searchTerm = ConfigReader.getProperty("productName5");
		homePage.navigateToSearchBox(searchTerm);
		homePage.navigateToSearchIcon();
		
		// 2. Add product to cart drawer & increment quantity twice (1 -> 3)
        CartDrawerPage cartDrawer = new CartDrawerPage(driver);
        cartDrawer.clickQuickAddToCart();
        cartDrawer.incrementQuantity(2);
        
        String countText = cartDrawer.countText();
        System.out.println(countText);
        
        Assert.assertTrue(
        		countText.contains("3"), 
                "Assertion Failed: Expected count to be 3, but found: " + countText
                );
            
	}
	
}

