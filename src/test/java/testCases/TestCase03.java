package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.HomePage;

public class TestCase03 extends BaseTest{
	
	
  @Test
  public void testLanguageChangeToHindi() {
	  
	  HomePage homePage = new HomePage(driver);

      // Navigate to footer and update language
      homePage.openLanguageSettings();
      homePage.selectHindiLanguage();
      
   // 4. Assert URL parameter updates dynamically
      boolean isUrlUpdated = homePage.waitForUrlToContain("language=hi_IN");
      Assert.assertTrue(isUrlUpdated, "URL did not update with the expected 'language=hi_IN' parameter!");

      // 5. Assert header navigation text updates to Hindi
      String actualNavText = homePage.getAccountNavText();
      Assert.assertEquals(actualNavText, "नमस्ते. साइन इन", "Header navigation text did not update to Hindi!");

      // 6. Final URL check assertion
      Assert.assertTrue(homePage.getCurrentUrl().contains("language=hi_IN"), "Current URL verification failed!");
	  
	  
	  
	  
  }
}
