package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {

	protected WebDriver driver;
	protected WebDriverWait wait;

	// Constructor initializes WebDriver and explicit wait
	public BasePage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	// Centralized Wait Methods
	public WebElement waitForVisibility(By locator) {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	public WebElement waitForClickable(By locator) {
		return wait.until(ExpectedConditions.elementToBeClickable(locator));
	}

	// Reusable Element Action Wrappers
	public void click(By locator) {
		waitForClickable(locator).click();
	}
	
	public void type(By locator, String text) {
        WebElement element = waitForVisibility(locator);
        element.clear();
        element.sendKeys(text);
    }

	public void hover(By locator) {
		WebElement element = waitForVisibility(locator);
		Actions actions = new Actions(driver);
		actions.moveToElement(element).build().perform();
	}

	public String getText(By locator) {
		return waitForVisibility(locator).getText();
	}
	
	public void switchToFrame(By frameLocator) {
		WebElement frameElement = waitForVisibility(frameLocator);
	    driver.switchTo().frame(frameElement);
	}

	// Switches context back out of the frame to the main document
	public void switchToDefaultContent() {
	    driver.switchTo().defaultContent();
	}
	
	// Switches to the newly opened tab (useful when clicking a link opens a single new window)
	public void switchToNewWindow() {
	    String currentHandle = driver.getWindowHandle();
	    for (String handle : driver.getWindowHandles()) {
	        if (!handle.equals(currentHandle)) {
	            driver.switchTo().window(handle);
	            break;
	        }
	    }
	}

	// Closes the current active window/tab and switches back to the main handle
	public void closeCurrentAndSwitchBack(String mainHandle) {
	    driver.close();
	    driver.switchTo().window(mainHandle);
	}
	
	
	// Centralized JavaScript Scroll Helper
	public void scrollByPixels(int x, int y) {
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("window.scrollBy(" + x + "," + y + ");");
	}

	// Explicit Wait for URL Condition
	public boolean waitForUrlToContain(String fraction) {
	    return wait.until(ExpectedConditions.urlContains(fraction));
	}

	// Wrapper for Page URL Retrieval
	public String getCurrentUrl() {
	    return driver.getCurrentUrl();
	}
	
	// Generic element list retrieval
	public List<WebElement> findElements(By locator) {
	    return driver.findElements(locator);
	}

	// Low-level JavaScript element utilities
	public void scrollIntoView(WebElement element) {
	    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
	}

	public void clickViaJS(WebElement element) {
	    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
	}

	// Browser navigation helper
	public void navigateBack() {
	    driver.navigate().back();
	}
	
	public void refreshPage() {
	    driver.navigate().refresh();
	}
	
	public void clear(By locator) {
		waitForClickable(locator).clear();
	}
	
	public boolean waitForTextToBePresent(By locator, String expectedText) {
	    return wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, expectedText));
	}
	
	public void clickViaJS1(By locator) {
	    WebElement element = waitForVisibility(locator);
	    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
	}
	
	public void scrollToAndClick(By locator) {
	    WebElement element = driver.findElement(locator);
	    new Actions(driver)
	        .scrollToElement(element)
	        .perform();
	    element.click();
	}
	
	// Scroll element into view using Selenium 4 Actions API
	public void scrollIntoView1(By locator) {
	    WebElement element = waitForVisibility(locator);
	    new Actions(driver)
	        .scrollToElement(element)
	        .perform();
	}

	// Scroll element into view centered in the viewport via JS (Recommended for sticky headers/footers)
	public void scrollIntoViewJS(By locator) {
	    WebElement element = waitForVisibility(locator);
	    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
	}
	
	
	public String waitForCleanedTextToMatch(By locator, String expectedDigits) {
		return wait.until(d -> {
	        String currentText = getText(locator).replaceAll("\\D", "");
	        
	        if (currentText.equals(expectedDigits)) {
	            return currentText; // Match found! Stops waiting and returns the cleaned text
	        } else {
	            return null;        // Not matched yet! Tells wait.until to pause and retry
	        }
	    });
	}
	
	public void waitForInvisibility(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }
	
	

}
