package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import configuration.ConfigReader;
import pages.AccountPage;
import pages.HomePage;
import pages.LoginPage;

public class TestCase11 extends BaseTest {
	
	
  @Test
  public void primeSubscribe() throws InterruptedException {
	  
	// 1. Initialize Page Objects & Navigate
      HomePage homePage = new HomePage(driver);
      homePage.handleContinueModal();
      homePage.navigateToSignIn();

      // 2. Read test data dynamically from config
      String email = ConfigReader.getProperty("userEmail");
      String password = ConfigReader.getProperty("userPassword");
      
      LoginPage loginPage = new LoginPage(driver);
      loginPage.login(email, password);
      
      homePage.navigateToSignIn1();
      
      
      AccountPage accountPage = new AccountPage(driver);
      accountPage.primeBtn();
      
      String priceText = accountPage.actualText();
      System.out.println(priceText);
      
      boolean isPricePresent = priceText.contains("1,499") || priceText.contains("1499");

		Assert.assertTrue(isPricePresent, 
		    "Validation failed! Expected text to contain '1499', but found: '" + priceText + "'");
	  
	  
	  
  }
}
