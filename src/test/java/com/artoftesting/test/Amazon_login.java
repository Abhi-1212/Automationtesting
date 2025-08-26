package com.artoftesting.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.artoftesting.base.BasePage;
import com.artoftesting.base.BaseTest;
import com.artoftesting.pages.Amazon_Login;
import com.beust.jcommander.Parameter;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

@Listeners(com.artoftesting.base.Listener.class)
public class Amazon_login extends BaseTest {

	public static ExtentReports reports;
	public static ExtentTest test;
	WebDriverWait wait;

	@AfterMethod
	public void endTest() {
		reports.endTest(test);
		reports.flush();
	}

	@BeforeMethod
	public void launchurl() {

		reports = new ExtentReports(System.getProperty("user.dir") + "\\ExtentReports\\"
				+ Amazon_login.class.getSimpleName().trim() + ".html", false);
		test = reports.startTest("<b>test started</b>");
	}

	@Test(groups = "smoke", description = "Login with valid user", enabled = true)
	public void AmazonLogin() throws Exception {
		loadBaseUrl(test, "Chrome", "baseUrl");
		Amazon_Login ar = new Amazon_Login(driver);
		ar.clickonLogin();
		System.out.println("abhishk");
		test.log(LogStatus.INFO, "<i>Entered username as Abhishek<i>");
		test.log(LogStatus.PASS, "report for enter");
		ar.ClickonEmail("7900140736", test);
		BasePage.reportpass(driver, test, "sdfsd", "dxdd");
		test.log(LogStatus.INFO, "<b>Enter email is 7900140736<b>");
		ar.ClickonContinue(test);
		ar.ClickonPassword("Roy@1997", test);
		test.log(LogStatus.INFO, "Enter password is Roy@1997");
		ar.submitpass();
		BasePage.reportfail(driver, test, "Report fail", "Report fail");
	//	wait = new WebDriverWait(driver, 10);
		String Expected = "Hello, Abhisek";
		// String actual =
		// driver.findElement(By.xpath("//span[contains(@id,'nav-link-account')]")).getText();
		// System.out.println("looged user name is " + actual);
		// assertEquals(actual, Expected, "Logged user name is different");
//		
	}

	@Parameters("Browsername")
	@Test(priority = 2, groups = "regress", description = "searchproduct", enabled = false)
	public void SearchProduct(String Browsername) throws Exception {
		loadBaseUrl(test, Browsername, "baseUrl");
		Amazon_Login ar1 = new Amazon_Login(driver);

	//	ar1.clickonSearch("Earphones");
	//	wait = new WebDriverWait(driver, 2);
		driver.findElement(By.xpath("(//*[@role='listitem'])[1]")).click();
		System.out.println("element cliked");
		Thread.sleep(10000);
		BasePage.switchwindow(driver);
		
		// wait = new WebDriverWait(driver, 30);
		// boolean gg =
		// driver.findElement(By.xpath("//*[@id='ppd']/div[4]/div[1]")).isDisplayed();
		// System.out.println("@@@@@@@@@@" + gg);

		// driver.findElement(By.xpath("//a[@id='bylineInfo']")).click();
		// WebElement ff = driver.findElement(By.xpath("//*[@id='ppd']/div[4]/div[1]"));
		// ff.getText();
		// System.out.println("#################" + ff);
	}

	@Test(priority = 3, description = "Searched product price range verification", enabled = false)
	public void searchedproduct() throws Exception {
		loadBaseUrl(test, "Chrome", "baseUrl");
	//	wait = new WebDriverWait(driver, 30);
		Amazon_Login ar5 = new Amazon_Login(driver);
		ar5.clickonSearch("Earphones");
		// wait = new WebDriverWait(driver, 15);
		Amazon_Login hy = new Amazon_Login(driver);
		hy.PrizeText();

	}

	@Test(priority = 4, description = "searchproduct", enabled = false)
	public void validateprice_() {

	}

}
