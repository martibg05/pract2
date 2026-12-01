package steps;

import org.openqa.selenium.*;
import io.cucumber.java.en.*;
import org.openqa.selenium.chrome.*;


public class WomenDressSteps {
	WebDriver driver;
	ChromeOptions options = new ChromeOptions();
	
	
	@Given("the user is in the index page")
	public void theUserIsInTheIndexPage()
	{
		System.setProperty("webdriver.chrome.driver","drivers/chromedriver.exe");
		options.setBinary("C:\\Program Files\\chrome-win64\\chrome.exe");
		driver = new ChromeDriver(options);
		driver.navigate().to("https://automationexercise.com");
	}
	
	@When("the user clicks the products option")
	public void theUserClicksTheProductsOption()
	{
		
	}
	
	@When("the user enters dress in the search bar")
	public void theUserEntersDressInTheSearchBar()
	{
		
	}
	
	@When("the user clicks the search button")
	public void theUserClicksTheSearchButton()
	{
		
	}
	
	@Then("the dress list appears")
	public void theDressListAppears()
	{
		
	}
}
