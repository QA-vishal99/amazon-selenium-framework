package pages;

import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

	private By continueBtn = By.xpath("//button[@type='submit']");
	private By accountList = By.cssSelector("a[aria-controls='nav-flyout-accountList']");
	private By signInBtn = By.xpath("//a[@class='nav-action-signin-button']/span");
	private By userGreeting = By.xpath("//div[@class='nav-line-1-container']/span");
	
	private By searchBox = By.id("twotabsearchtextbox");
	private By searchIcon = By.id("nav-search-submit-button");
	
	private By languageFooterLink = By.id("icp-touch-link-language");
	private By hindiRadioButton = By.xpath("//span[contains(text(),'हिन्दी - ')]");
	private By saveChangesBtn = By.xpath("//span[contains(text(),'परिवर्तन सहेजें')]");
	private By accountNavLine1 = By.id("nav-link-accountList-nav-line-1");
	
	private By navLinksLocator = By.xpath("//div[@id='nav-xshop']//a[contains(@class, 'nav-a')]");
	
	private By searchSuggestionsLocator = By.xpath("//div[@class='left-pane-results-container']/div");
	private By cartLogo = By.xpath("//span[@id='nav-cart-count']");
	
	private By allCatBtn = By.xpath("//a[@id='nav-hamburger-menu']");
	private By electronic = By.xpath("//a[@data-menu-id='9']/i");
	private By televison = By.xpath("//a[contains(text(),'Televisions')]");

	public HomePage(WebDriver driver) {
		super(driver);
	}

	public void handleContinueModal() {
		try {
			if (driver.findElement(continueBtn).isDisplayed()) {
				driver.findElement(continueBtn).click();
			}
		} catch (Exception e) {
			// Modal not present
		}
	}

	public void navigateToSignIn() {
		hover(accountList);
		click(signInBtn);
	}

	public String getGreetingText() {
		return getText(userGreeting);
	}
	
	public void navigateToSearchBox(String productName) {
		click(searchBox);
		type(searchBox,productName);	
	}
	
	public void navigateToSearchIcon() {
		click(searchIcon);
	}
	// Action: Open language selection from footer
	public void openLanguageSettings() {
	    scrollByPixels(0, 6000);
	    click(languageFooterLink);
	}

	// Action: Select Hindi and save preferences
	public void selectHindiLanguage() {
	    click(hindiRadioButton);
	    click(saveChangesBtn);
	}

	// Action: Fetch header navigation text for validation
	public String getAccountNavText() {
	    return getText(accountNavLine1);
	}
	
	public int getNavLinksCount() {
		waitForVisibility(navLinksLocator);
        return findElements(navLinksLocator).size();
    }

    public void clickNavLinkAtIndex(int index) {
        // Re-find elements on each loop to prevent StaleElementReferenceException
        List<WebElement> navLinks = findElements(navLinksLocator);
        WebElement link = (WebElement) navLinks.get(index);

        String text = link.getAttribute("innerText").trim();
        if (text.isEmpty()) {
            return;
        }

        System.out.println("Clicking link [" + (index + 1) + "]: " + text);

        scrollIntoView(link);
        clickViaJS(link);
        navigateBack();
    }
    
    public ArrayList<String> getSearchSuggestionsText() {
        	waitForVisibility(searchSuggestionsLocator);
        List<WebElement> suggestionElements = findElements(searchSuggestionsLocator);
        ArrayList<String> list = new ArrayList<>();
        
        for (WebElement element : suggestionElements) {
            String text = element.getText().trim();
            list.add(text);
        }
        
        return list;
    }
    
   public void clearSearch() {
	   clear(searchBox);
   }
   
   public void navigateToSignIn1() {
		click(accountList);
	}
   
   public String getEmptyCartMessage() {
		waitForVisibility(cartLogo);
		String text = waitForClickable(cartLogo).getText();
		return text;
   }
    
   public void categoryBtn() {
	   click(allCatBtn);
	   click(electronic);
	   clickViaJS1(televison);
   }
	
	
}


