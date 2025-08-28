package com.artoftesting.test;

import static org.testng.Assert.assertEquals;

import java.lang.reflect.Method;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.artoftesting.base.BasePage;
import com.artoftesting.base.BaseTest;
import com.artoftesting.pages.Elephant_Homepage;
import com.artoftesting.util.ExcelTestdata;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

public class Test_Elephant_Automation_Testing extends BaseTest {
	public static ExtentReports reports;
	public static ExtentTest test;
	WebDriverWait wait;

	@AfterMethod
	public void endTest() {
		reports.endTest(test);
		reports.flush();
	}

	@BeforeMethod
	public void launchurl(Method method) {

		reports = new ExtentReports(System.getProperty("user.dir") + "\\ExtentReports\\"
				+ Test_Elephant_Automation_Testing.class.getSimpleName().trim() + ".html", false);
		test = reports.startTest("Test Started " + method.getName());
	}

	@Test(enabled = true)
	public void Verify_Elephant_Homepage_Title() {
		try {
			loadBaseUrl(test, "Chrome", "Elephant");
			System.out.println(BasePage.getTtle(driver));
			test.log(LogStatus.INFO, "title of the lodded url is " + BasePage.getTtle(driver));

			assertEquals(BasePage.getTtle(driver),
					"Compare & Buy/Renew Insurance Policy - Car, Health, Life, Bike - Elephant.in",
					"Actual and expected title is not matching###############");
			BasePage.reportpass(driver, test, "AAAAAAAAA", "BBBBBBBBBBB");
			// BasePage.reportfail(driver, test, "AAAAAAAAA", "BBBBBBBBBBB");

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Test(enabled = true)
	public void Verify_Terminsurancepage() throws Exception {

		loadBaseUrl(test, "Chrome", "Elephant");
		test.log(LogStatus.WARNING, "Warrning");
		assertEquals(BasePage.getTtle(driver),

				"Compare & Buy/Renew Insurance Policy - Car, Health, Life, Bike - Elephant.in",
				"Actual and expected title is not matching");
		BasePage.reportpass(driver, test,
				"Compare & Buy/Renew Insurance Policy - Car, Health, Life, Bike - Elephant.in",
				"Compare & Buy/Renew Insurance Policy - Car, Health, Life, Bike - Elephant.in matching");

		Elephant_Homepage hy = new Elephant_Homepage(driver);
		hy.ClickonTermlifeinsurance(test);
		BasePage.reportpass(driver, test,
				"^^Compare & Buy/Renew Insurance Policy - Car, Health, Life, Bike - Elephant.in@@@@@@@@@@@@@2",
				"Compare & Buy/Renew Insurance Policy - Car, Health, Life, Bike - Elephant.in matching^^^^^^^^^");
		hy.Enterworkemail(ExcelTestdata.ExcelDataHeader("workemail"));
		hy.dateofbirth(ExcelTestdata.ExcelDataHeader("Dateofbith"));
		hy.istobacoselected(ExcelTestdata.ExcelDataHeader("TobaccoSelection"));
		hy.entermobile(ExcelTestdata.ExcelDataHeader("Mobilenumber"));

	}
	
	
	@Test
	public void Verify_About() throws Exception {
		loadBaseUrl(test, "Chrome", "Elephant");
		Elephant_Homepage hy1 = new Elephant_Homepage(driver);
		hy1.verifyAboutus();
		hy1.verifyaboutustext();
	}

}
