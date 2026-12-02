package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import configuration.ConfigReader;
import pages.HomePage;
import pages.ProductPage;

public class TestCase04 extends BaseTest {

	@Test
	public void testProductVariantAndPriceValidation() {

		HomePage homePage = new HomePage(driver);
		String searchTerm = ConfigReader.getProperty("productName2");
		homePage.navigateToSearchBox(searchTerm);
		homePage.navigateToSearchIcon();

		ProductPage productPage = new ProductPage(driver);
		
		//  Select product and switch tab
        productPage.selectFirstProduct();
        productPage.switchToProductWindow();

        //  Choose Size and Color variants
        productPage.selectColor();
        productPage.selectSize();

        String actualColor = productPage.colorText();
        System.out.println(actualColor);
        
        Assert.assertTrue(
        		actualColor.contains("White"), 
                "Assertion Failed: Expected color to be white, but found: " + actualColor
            );

		

	}
}
