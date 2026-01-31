package com.swaglab.testrunner;

import org.junit.BeforeClass;
import org.junit.runner.RunWith;

import com.swaglab.utility.PropertyReader;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features = "src\\test\\resources\\Features\\swagflow.feature",
		glue = {"com.swaglab.stepdefinitions","com.swaglab.hooks"},
		plugin = {"pretty", "html:target/cucumber-report-localswagflow.html"},
		monochrome = true,
		dryRun = false
		)
public class LocalSwagflowTestRunner {

	@BeforeClass
	public static void setup() {
		PropertyReader.loadProperties("localconfig.properties");
	}

}
