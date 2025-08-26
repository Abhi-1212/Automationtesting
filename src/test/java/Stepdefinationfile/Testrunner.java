package Stepdefinationfile;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src\\test\\java\\com\\artoftesting\\resources\\features\\Elephantsverify.feature", glue = "Stepdefinationfile")
public class Testrunner extends AbstractTestNGCucumberTests {

	public void testrunn() {

	}
}