package StepDefinition;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {
	
	  private static WebDriver driver;

	    public static WebDriver initDriver() {
	        if (driver == null) {
	        	WebDriverManager.chromedriver().setup(); 
	            driver = new ChromeDriver();
	            driver.manage().window().maximize();
	            }
	        return driver;
	    }
	    
	    public static WebDriver getDriver() {
	        return driver;
	    }

	    public static WebDriver quitDriver() {
	        if (driver != null) {
	            driver.quit();
	            driver = null;
	        }
	        return driver;
	   
	    }
	}
