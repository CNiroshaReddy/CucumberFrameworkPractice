package stepDefinitions;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import PageObjects.PageObjectManager;
import PageObjects.LandingPage;
import PageObjects.OffersPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.TestContextSetup;

public class OfferPageStepDefinition {
	
	public WebDriver driver;
	
	
	public String offerPageProductName;
	
	 TestContextSetup textContextSetup;
	 PageObjectManager pageObjectManager;
	 
	
	
	public OfferPageStepDefinition(TestContextSetup textContextSetup)
	{
		this.textContextSetup = textContextSetup;
	}
	
		
	
	@Then("^User searched for (.+) shortname in offers page to check if product exists with same name$")
	public void user_searched_for_same_shortname_in_offers_page_to_check_if_product_exists(String shortName) throws InterruptedException {
		
	  
		SwitchToOffersPage();			
		OffersPage offersPage = textContextSetup.pageObjectManager.OffersPage();
		offersPage.searchItem(shortName);				
		Thread.sleep(2000);		
		offerPageProductName =offersPage.getProductName();		   
	}
	
	public void SwitchToOffersPage()
	{	
		
		LandingPage landingPage = textContextSetup.pageObjectManager.getLandingPage();		
		landingPage.selectTopDealsPage();
		textContextSetup.genericUtils.SwitchWindowToChild();		
	}
	
	@Then("Validate product name in offers page matches with Landing page")
	public void validate_product_name_in_offers_page_matches_with_landing_page() {
	
		Assert.assertEquals(textContextSetup.LandingPageproductName, offerPageProductName);
	}
	
	
	
}
