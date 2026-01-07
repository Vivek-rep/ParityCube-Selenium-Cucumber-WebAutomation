package PageObjectParity;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;


public class AddProduct {
	
	
	
	WebDriver driver;
	public AddProduct(WebDriver driver) {
        this.driver = driver;
    }
	
	By addProductBtn = By.xpath("//button[contains(text(),'Add Product')]");
	By Name = By.xpath("(//input[@required])[1]");
	By SKU = By.xpath("(//input[@required])[2]");
	By Price = By.xpath("(//input[@required])[3]");
	By Quantity = By.xpath("(//input[@required])[4]");
    By Create = By.xpath("//button[@type=\"submit\"]");
    
    By Searchproductname= By.xpath("//input[@placeholder=\"Search by name or SKU...\"]");
    By SearchSKU= By.xpath("//td[text()=\"Memory\"]");
	
    
    
    
    
    public void addProductBtn()
	{
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    	wait.until(ExpectedConditions.urlContains("/products"));

		driver.findElement(addProductBtn).click();
	}
    
    public void Name()
	{
		driver.findElement(Name).sendKeys("Memory");
	}
    
    public void SKU()
	{
		driver.findElement(SKU).sendKeys("RAM");
	}
    
    public void Price()
   	{
   		driver.findElement(Price).sendKeys("51");
   	}
    
    public void Quantity()
   	{
   		driver.findElement(Quantity).sendKeys("101");
   	}
    
    public void Create()
   	{
   		driver.findElement(Create).click();
   	}
    
    public void Searchproductname()
   	{
   		driver.findElement(Searchproductname).sendKeys("Memory");
   		
   	}
    
    public void SearchSKU()
   	{
   		driver.findElement(SearchSKU).sendKeys("RAM");
   		
   	}
    
 
}
