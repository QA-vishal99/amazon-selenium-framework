package testCases;

import org.testng.annotations.Test;

import pages.HomePage;

public class TestCase05 extends BaseTest {
	
	
  @Test
  public void testAmazonNavLinks() {
	  
	  HomePage homePage = new HomePage(driver);
	    
	    int totalLinks = homePage.getNavLinksCount();
	    System.out.println("Total no. of Links: " + totalLinks);

	    for (int i = 0; i < totalLinks; i++) {
	        homePage.clickNavLinkAtIndex(i);
	    }
	  
	  
  }
}
