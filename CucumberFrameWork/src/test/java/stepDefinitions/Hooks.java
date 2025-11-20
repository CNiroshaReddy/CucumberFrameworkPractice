package stepDefinitions;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.gherkin.model.Scenario;
import org.openqa.selenium.OutputType;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import utils.TestContextSetup;

public class Hooks {
	
	TestContextSetup textContextSetup;
	public Hooks(TestContextSetup textContextSetup)
	{
		this.textContextSetup =textContextSetup;
	}
	
	
	@After
	public void AfterScenario() throws IOException
	{
		textContextSetup.testbase.WebDriverManager().quit();
		
	}
	
	@AfterStep
	public void addScreenshot(io.cucumber.java.Scenario scenario) throws IOException {
		
		WebDriver driver = textContextSetup.testbase.WebDriverManager();
	    if (scenario.isFailed()) {
	    	File screenshotAsFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

	    	byte[] screenshotAsByte = FileUtils.readFileToByteArray(screenshotAsFile);

	    	scenario.attach(screenshotAsByte, "image/png", "image");
	       
	    }
	}

}
