package StepDefinition;


import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import PageObjectParity.AddProduct;
import PageObjectParity.LoginParityCube;
import io.cucumber.java.en.*;

public class StepDefinition {

	WebDriver driver;
	
	LoginParityCube pom;
	AddProduct addproductPOM;
	
	@Given("Login page is appearing of Inventory Management System")
	public void login_page_is_appearing_of_inventory_management_system() {
		driver = DriverFactory.getDriver();  
		driver.manage().deleteAllCookies();
		driver.get("https://qatest.paritycube.com/login");
		pom = new LoginParityCube(driver);
	  
	}

	@When("user enter {string} and {string}")
	public void user_enter_and(String Email, String password) {
		 
		pom.EnterEmail(Email);
		pom.Enterpassword(password);
	 
	}

	@When("click on Sign in button")
	public void click_on_sign_in_button() {
	   pom.ClickSignIn();
	}

	@Then("Dashboard page should be appeared with products")
	public void dashboard_page_should_be_appeared_with_products() throws InterruptedException {
		String Expected ="https://qatest.paritycube.com/products";
		Thread.sleep(2000);
		String Actual=driver.getCurrentUrl();
		System.out.println("Actual Result " +Actual);
		Assert.assertEquals(Actual, Expected);
	 }
	
	@Then("error message {string} should be displayed")
	public void error_message_should_be_displayed(String ValidationMessage) {
		pom.errorMessageElement();
		String actualErrorMessage = pom.errormsg();
        Assert.assertEquals(ValidationMessage, actualErrorMessage);

	}
	
	@Then("Validate message should be appeared")
	public void validate_message_should_be_appeared() {
	  String Actual=  pom.getEmailValidationMessage();
	   Assert.assertEquals(Actual, "Please fill out this field.");
	}
															//Add a new product
	
	@Given("User is on loggedIn page of web")
	public void user_is_on_logged_in_page_of_web() {
		driver = DriverFactory.getDriver();
	    driver.get("https://qatest.paritycube.com/login");

	    pom = new LoginParityCube(driver);
	    pom.EnterEmail("admin@example.com");
	    pom.Enterpassword("password123");
	    pom.ClickSignIn();

	    addproductPOM = new AddProduct(driver);
	    
	}

	@When("user click on  AddProduct button")
	public void user_click_on_add_product_button() {
		
		addproductPOM.addProductBtn();
	   
	}

	@When("enter the value in Name SKU Price Quantity field")
	public void enter_the_value_in_name_sku_price_quantity_field() {
		addproductPOM.Name();
		addproductPOM.SKU();
		addproductPOM.Price();
		addproductPOM.Quantity();
	    
	}

	@When("click on create button")
	public void click_on_create_button() throws InterruptedException {
		addproductPOM.Create();
	   Thread.sleep(2000);
	}

	@Then("search the added product in the list")
	public void search_the_added_product_in_the_list() throws InterruptedException {
	addproductPOM.Searchproductname();
	 Thread.sleep(2000);
		
	}
	
	
}
