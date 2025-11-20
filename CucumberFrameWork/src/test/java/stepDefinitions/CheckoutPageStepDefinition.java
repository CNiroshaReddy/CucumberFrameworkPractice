package stepDefinitions;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import PageObjects.CheckoutPage;
import PageObjects.LandingPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.TestContextSetup;

public class CheckoutPageStepDefinition 
{
	

	public WebDriver driver;
	
	
	public String offerPageProductName;
	TestContextSetup textContextSetup;
	public CheckoutPage checkoutPage;
	
	
	public CheckoutPageStepDefinition(TestContextSetup textContextSetup)
	{
		this.textContextSetup = textContextSetup;
		this.checkoutPage= textContextSetup.pageObjectManager.getCheckOutPage();
		
	
		
		
		
	}
	

@Then("Verify user has ability to enter promo code and place the order")
public void Verify_user_has_ability_to_enter_promo_code_and_place_the_order()
{
	
	Assert.assertTrue(checkoutPage.VerifyPromoBtn());
	Assert.assertTrue(checkoutPage.VerifyPlaceOrder());
	
}

@Then("^User proceeds to checkout and validate the (.+) items in checkout page$")
public void User_proceeds_to_checkout_and_validate_the_Name_items_in_checkout_page(String name) throws InterruptedException
{
	checkoutPage.CheckoutItems();
	
}
	
	
	
}
