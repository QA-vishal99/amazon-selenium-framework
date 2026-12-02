package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartDrawerPage extends BasePage {
	
	private By addToCartBtn = By.xpath("//input[@name='submit.addToCart']");
    private By incrementBtn = By.xpath("//button[@data-action='a-stepper-increment']");
    private By incrementCount = By.xpath("//span[@data-a-selector='inner-value']");
    private By unitPriceLocator = By.xpath("(//a[contains(@href, 'Sony-WH-1000XM5')])[4]/span");
    private By subtotalPriceLocator = By.xpath("//span[@class='ewc-subtotal-amount']/h2");
	

	public CartDrawerPage(WebDriver driver) {
		super(driver);
	}
	
	// Clicks "Add to Cart" using BasePage's click method (waits for element to be clickable)
    public void clickQuickAddToCart() {
        click(addToCartBtn);
    }
    
    public String countText() {
    	String text = getText(incrementCount);
		return text;
    }

    // Increments item quantity using BasePage's click method
    public void incrementQuantity(int count) {
        for (int i = 0; i < count; i++) {
        	    String currentSubtotalText = getText(subtotalPriceLocator);
            click(incrementBtn);
            By updatedSubtotalLocator = By.xpath(
                    "//span[@class='ewc-subtotal-amount']/h2[not(contains(text(), '" + currentSubtotalText + "'))]"
                );
                waitForVisibility(updatedSubtotalLocator);
        }
    }

    // Extracts unit price using BasePage's getText method (waits for visibility)
    public int getUnitPrice() {
        String text = getText(unitPriceLocator).replaceAll("[^0-9]", "");
        return Integer.parseInt(text);
    }

    // Extracts subtotal price using BasePage's getText method (waits for visibility)
    public int getSubtotalPrice() {
        String text = getText(subtotalPriceLocator).split("\\.")[0].replaceAll("[^0-9]", "");
        return Integer.parseInt(text);
    }
	
	
	

}
