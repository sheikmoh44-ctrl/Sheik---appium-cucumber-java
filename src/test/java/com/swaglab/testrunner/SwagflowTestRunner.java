package com.swaglab.testrunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features = "src\\test\\resources\\Features",
		glue = {"com.swaglab.stepdefinitions","com.swaglab.hooks"},
		plugin = {"pretty", "html:target/cucumber-report.html"},
		monochrome = true,
		dryRun = false
		)
public class SwagflowTestRunner {

}
