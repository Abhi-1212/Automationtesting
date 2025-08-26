package Stepdefinationfile;

import static org.testng.Assert.assertEquals;

import com.artoftesting.base.BasePage;
import com.artoftesting.base.BaseTest;
import com.artoftesting.locators.Elephant;
import com.artoftesting.pages.Elephant_Homepage;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.*;

public class ElephantCucumber extends BaseTest  {
	public static ExtentReports reports;
	public static ExtentTest test;
	@Given("enter url of Elephant")
	public void enter_url_of_elephant() throws Exception {
	    // Write code here that turns the phrase above into concrete actions
		loadBaseUrl(test, "Chrome", "Elephant"); 
	}

	@Then("verify title")
	public void verify_title() {
	    // Write code here that turns the phrase above into concrete actions
	
		System.out.println(BasePage.getTtle(driver));
	 BasePage.getTtle(driver);

		assertEquals(BasePage.getTtle(driver),
				"Compare & Buy/Renew Insurance Policy - Car, Health, Life, Bike - Elephant.in",
				"Actual and expected title is not matching###############");
		BasePage.reportpass(driver, test, "AAAAAAAAA", "BBBBBBBBBBB");
	   
	}

	@Then("click on Aboutus")
	public void click_on_aboutus() {
	    // Write code here that turns the phrase above into concrete actions
		Elephant_Homepage hy = new Elephant_Homepage(driver);
		hy.ClickonTermlifeinsurance(test);
	}


	
}
