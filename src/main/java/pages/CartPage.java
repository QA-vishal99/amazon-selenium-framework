package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;



public class CartPage extends BasePage{
	
	private By deleteBtn = By.xpath("(//input[@value='Delete'])[1]");
	private By emptyCartHeader = By.xpath("//h3[contains(text(), 'Your Amazon Cart is empty')]");
	private By cartLogo = By.xpath("//span[@id='nav-cart-count']");
	private By productText = By.xpath("(//span[contains(text(), 'Sony WH-1000XM5')])[2]");
	

	public CartPage(WebDriver driver) {
		super(driver);
	}
	
	
	public void deleteBttn() {
		click(deleteBtn);
		}
	
	
	public void deleteBtn() {
		waitForVisibility(deleteBtn);
        waitForClickable(deleteBtn).click();
        waitForVisibility(cartLogo);
        String text =waitForClickable(cartLogo).getText();
        if(text.contains("0")) {
        	click(cartLogo);
        }
	}
	
	public void refreshPage() {
		driver.navigate().refresh();
	}
	
	public String getEmptyCartMessage() {
		waitForVisibility(emptyCartHeader);
		String text = waitForClickable(emptyCartHeader).getText().trim();
		return text;
    }

    // Checks if the empty cart header is visible
    public boolean isEmptyCartMessageDisplayed() {
        return waitForVisibility(emptyCartHeader).isDisplayed();
    }
    
    
    public String productText() {
		waitForVisibility(productText);
		String text = waitForClickable(productText).getText().trim();
		return text;
    }
    
    public String cartText(String expectedText) {
        // Wait until the text in cartLogo becomes the expected count (e.g., "1")
        waitForTextToBePresent(cartLogo, expectedText);
        return waitForClickable(cartLogo).getText().trim();
    }

    
	

}
