package testCases;

import org.testng.annotations.Test;

import configuration.ConfigReader;

import org.testng.Assert;


import pages.HomePage;
import pages.LoginPage;

public class TestCase01 extends BaseTest {
	

	@Test
	public void testAmazonLogin() {
		
		// 1. Initialize Page Objects & Navigate
        HomePage homePage = new HomePage(driver);
        homePage.handleContinueModal();
        homePage.navigateToSignIn();

        // 2. Read test data dynamically from config
        String email = ConfigReader.getProperty("userEmail");
        String password = ConfigReader.getProperty("userPassword");
        String expectedGreeting = ConfigReader.getProperty("expectedGreeting");

        // 3. Perform Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);

        // 4. Assertion
        Assert.assertEquals(
            homePage.getGreetingText(),
            expectedGreeting, 
            "Greeting text does not match"
        );

	}
}
