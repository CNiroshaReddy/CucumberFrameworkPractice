package utils;

import java.io.IOException;

import org.openqa.selenium.WebDriver;

import PageObjects.PageObjectManager;


public class TestContextSetup {

public WebDriver driver;

public TestBase testbase;
	
	public String LandingPageproductName;
	public PageObjectManager pageObjectManager;
	
	public GenericUtils genericUtils;
	
	public TestContextSetup() throws IOException
	{
		testbase = new TestBase();
		
		pageObjectManager = new PageObjectManager(testbase.WebDriverManager());
		
		genericUtils = new GenericUtils(testbase.WebDriverManager());
	}
	
	
}
