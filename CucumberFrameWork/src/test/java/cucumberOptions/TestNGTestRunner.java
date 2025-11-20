package cucumberOptions;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="src/test/java/features", glue="stepDefinitions", monochrome=true, tags="@PlaceOrder or @OffersPage",
plugin = {"html:target/cucumber.html", "json:target/cucumber.json",
		"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:","rerun:target/failed_scenarios.txt"})
public class TestNGTestRunner extends AbstractTestNGCucumberTests

{
	@Override
	@DataProvider(parallel=true)
	public Object[][] scenarios()
	{
		
		return super.scenarios();
	}

}


//Single responsibility principle : we have to write classes loosely coupled (means that should be able to enhance in the future by sharing the information from one class to other class)

//Factory design pattern : which is responsible for creating for all the objects 

//super means we are asking to execute method in parent class

//how do  you make your test run parellelly in cucumber using TestNGRunner
//A. I will the scenarios method from its parent class (AbstractTestNGCucumberTests) using super keyboard and set the parallel keyword to true