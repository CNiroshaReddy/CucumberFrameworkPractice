package stepDefinitions;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import PageObjects.LandingPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.TestContextSetup;

public class LandingPageStepDefinition 
{
	

	public WebDriver driver;
	
	
	public String offerPageProductName;
	TestContextSetup textContextSetup;
	LandingPage landingPage; 
	
	
	public LandingPageStepDefinition(TestContextSetup textContextSetup)
	{
		this.textContextSetup = textContextSetup;
		this.landingPage	=textContextSetup.pageObjectManager.getLandingPage();
		
		
	}
	
	
	
	@Given("User is on GreenCart Landing Page")
	public void user_is_on_green_cart_landing_page() {
		
		Assert.assertTrue(landingPage.getTitleLandingPage().contains("GreenKart"));
	}
	@When("^User searched with shortname (.+) and extracted actual name of product$")
	public void user_searched_with_shortname_and_extracted_actual_name_of_product(String shortName) throws InterruptedException {		
		
		
		landingPage.searchItem(shortName);
		 Thread.sleep(2000);
		textContextSetup.LandingPageproductName= landingPage.getProductName().split("-")[0].trim();	
	System.out.println(textContextSetup.LandingPageproductName +"is extracted from homepage");	
		
	}
	
	@When("Added {string} items of the selected product to cart")
	public void And_Added__items_of_the_selected_product_to_cart(String Quantity)
	{
		landingPage.incrementQuantity(Integer.parseInt(Quantity));
		landingPage.addToCart();
		
	}

	
	
	
}
