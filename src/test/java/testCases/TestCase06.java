package testCases;

import java.util.List;
import org.testng.Assert;
import org.testng.annotations.Test;

import configuration.ConfigReader;
import pages.HomePage;

public class TestCase06 extends BaseTest {

	@Test
	public void searchBarSuggestions(){

		HomePage homePage = new HomePage(driver);
		String searchTerm = ConfigReader.getProperty("productName3");
		homePage.navigateToSearchBox(searchTerm);
		// 1. Store the returned list
	    List<String> suggestions = homePage.getSearchSuggestionsText();

	    // 2. Print the total size of the list
	    System.out.println("Total suggestions count: " + suggestions.size());

	    // 3. Loop through and print each item
	    for (String suggestion : suggestions) {
	        System.out.println(suggestion);
	        Assert.assertTrue(
	                suggestion.toLowerCase().contains(searchTerm.toLowerCase()), 
	                "Validation failed! Text does not contain '" + searchTerm + "': " + suggestion
	            );
	    }	

	}
}
