package testCases;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import configuration.ConfigReader;

public class BaseTest {
	
	protected static WebDriver driver;

    
	@BeforeMethod
    public void setUp() {
		String browser = ConfigReader.getProperty("browser");
        String url = ConfigReader.getProperty("url");

        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        }

        driver.manage().window().maximize();
        driver.get(url);
    }

    
	@AfterMethod
    public void tearDown() {
            driver.quit();
    }
	
	
	// Utility method to capture screenshots for failed test cases
     
public static String captureScreenshot(String testName) {
    String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss")
            .format(new Date());
    // Screenshot directory inside test-output
    String screenshotDirectory = System.getProperty("user.dir")
            + File.separator + "test-output"
            + File.separator + "screenshots";
    File directory = new File(screenshotDirectory);
    // Create directory if it does not exist
    if (!directory.exists()) {
        directory.mkdirs();
    }
    String fileName = testName + "_" + timeStamp + ".png";
    File destination = new File(directory, fileName);
    TakesScreenshot ts = (TakesScreenshot) driver;
    File source = ts.getScreenshotAs(OutputType.FILE);
    try {
        FileUtils.copyFile(source, destination);
        // Return relative path from ExtentReport.html
        return "screenshots/" + fileName;
    } catch (IOException e) {
        e.printStackTrace();
        return null;
    }
}
 
 
	

}
