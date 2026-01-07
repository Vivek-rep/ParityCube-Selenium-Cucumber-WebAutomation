package PageObjectParity;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginParityCube {
	
	WebDriver driver;
	
	By email= By.id("email"); 
	By pswd= By.id("password");
			By SignIn = By.xpath("//button[@type=\"submit\"]");
			By Validation = By.xpath("//div[@role='status' and contains(text(), 'User exists but password is wrong')]");
		 
			By EmailField;
			
			public LoginParityCube(WebDriver driver) {
		        this.driver = driver;
		    }
			
			
			public void EnterEmail(String Email)
			{
				driver.findElement(email).sendKeys(Email);
			}
			
			public void Enterpassword(String password)
			{
				driver.findElement(pswd).sendKeys(password);
			}
			
			public void ClickSignIn()
			{
				driver.findElement(SignIn).click();
			}
			

			public WebElement errorMessageElement() {
			    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
			    return wait.until(ExpectedConditions.visibilityOfElementLocated(Validation));
			}
			
			public String errormsg()
			{
				 return driver.findElement(Validation).getText();
			}
			
			public String getEmailValidationMessage() {
			    return driver.findElement(By.id("email")).getAttribute("validationMessage");
			}
		
}
