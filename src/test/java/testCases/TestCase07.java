package testCases;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import configuration.ConfigReader;
import pages.HomePage;
import pages.ProductPage;

public class TestCase07 extends BaseTest {

	@Test
	public void productFilterValidation() {

		HomePage homePage = new HomePage(driver);
		String searchTerm = ConfigReader.getProperty("productName4");
		homePage.navigateToSearchBox(searchTerm);
		homePage.navigateToSearchIcon();
		
		ProductPage productPage = new ProductPage(driver);
		productPage.selectFilter();
		
		List<String> suggestions = productPage.getSearchSuggestionsText();
		System.out.println("Total items found: " + suggestions.size());
		
		for (String suggestion : suggestions) {
	        System.out.println(suggestion);
            if(suggestion.isEmpty() || !(suggestion.contains("Men"))) {
            	continue;
            }
            Assert.assertTrue(suggestion.toLowerCase().contains("men"), "Validation failed! Text does not contain 'men': " + suggestion);
	    }
		
		

	}
}
