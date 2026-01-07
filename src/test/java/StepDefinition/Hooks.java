package StepDefinition;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;

	public class Hooks {
		
		private WebDriver driver;

	    @Before
	    public void setUp() {
	        driver = DriverFactory.initDriver(); 
	        driver.manage().deleteAllCookies();
	    }

	    @After
	    public void quit() {
            driver = DriverFactory.quitDriver();

	    }
	}


