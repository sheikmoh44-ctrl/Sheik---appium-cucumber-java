package com.swaglab.testrunner;

import org.junit.BeforeClass;
import org.junit.runner.RunWith;

import com.swaglab.utility.PropertyReader;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features = "src\\test\\resources\\Features\\swagflow2.feature",
		glue = {"com.swaglab.stepdefinitions","com.swaglab.hooks"},
		plugin = {"pretty", "html:target/cucumber-report-androidswagflow.html"},
		monochrome = true,
		dryRun = false
		)
public class AndroidSwagflowTestRunner {

	@BeforeClass
	public static void setup() {
		PropertyReader.loadProperties("androidcloudconfig.properties");
	}

}
