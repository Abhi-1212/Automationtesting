package com.artoftesting.pages;

import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.InvalidSelectorException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.artoftesting.base.BasePage;
import com.artoftesting.base.BaseTest;
import com.artoftesting.locators.AMAZON_locators;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

public class Amazon_Login extends BaseTest implements AMAZON_locators {

	public WebDriver driver;

	public Amazon_Login(WebDriver driver) {
		this.driver = driver;

	}

	public boolean clickonLogin() {
		driver.findElement(Loginbutton).click();
		return true;

	}

	public boolean ClickonEmail(String Enteremail, ExtentTest test) {
		driver.findElement(emailclick).sendKeys(Enteremail);
		BasePage.reportpass(driver, test, Enteremail, Enteremail);
		return true;
	}

	public void ClickonContinue(ExtentTest test) {
		try {
			driver.findElement(Clickoncontinue).click();
			test.log(LogStatus.INFO, "ygy");
		} catch (InvalidSelectorException e) {
			log.error("the eleent is not clicked", e.fillInStackTrace());
			throw new InvalidSelectorException("Element is not clicked");

		}

	}

	public String ClickonPassword(String Enterpassword, ExtentTest test) {
		driver.findElement(ClickonPassword).sendKeys(Enterpassword);
		BasePage.capturescreenshot(driver);
		BasePage.reportpass(driver, test, Enterpassword, Enterpassword);
		return Enterpassword;

	}

	public boolean submitpass() {
		driver.findElement(Clickonsubmitpass).click();

		return true;
	}

	public boolean clickonSearch(String Enterproductname) throws Exception {

		WebElement pdt = driver.findElement(productsearchclick);
		pdt.click();
		Thread.sleep(1000);
		pdt.sendKeys("earphones");
		Thread.sleep(1000);
		pdt.sendKeys(Keys.ARROW_DOWN);
		pdt.sendKeys(Keys.ENTER);
		Thread.sleep(1000);

		return true;
	}

	public void Searchedproductname() {

		try {
			String searchedpro = driver.findElement(searchedProduct).getText();
			System.out.println(searchedpro);

		} catch (Exception e) {
			e.printStackTrace();

		}

	}

	public void PrizeText() {
		Integer number;

		try {
			Thread.sleep(7000);
			BasePage.scrolltoelement(driver, driver.findElement(pricerange));
			Thread.sleep(2000);
			String price = driver.findElement(pricerange).getText();
			System.out.println("Got Price range Text is" + price);
			Thread.sleep(2000);

			String str = price;
			String delimiter = "-";
			String[] temp = str.split(delimiter);

			String min = temp[0];
			System.out.println(min);
			String max = temp[1];
			System.out.println(max);
			System.out.println("Minimum price rang is " + min + "Maximum price range is " + max);
			String rupee = "₹";
			String rupee1 = " ₹";

			String min1 = min.replaceAll(rupee, "");
			String max1 = max.replaceAll(rupee1, "");

			String comma = ",";
			String min2 = min1.replaceAll(comma, "");
			String max2 = max1.replaceAll(comma, "");
			System.out.println("after removing comma" + min2 + "after" + max2);

			String space = " ";
			String min31 = min2.replaceAll(space, "");
			System.out.println(min31);

			System.out.println("After Removal Rupee Product price min is" + min1
					+ "After Removal Rupee Product price max is" + max1);
			System.out.println(min2);
			System.out.println(max2);
			driver.findElement(pricerange).click();
			Thread.sleep(4000);
			System.out.println("Clicked on price range");
			BasePage.scrolltoelement(driver, driver.findElement(Firstviewproduct));
			Thread.sleep(4000);

			Actions ar = new Actions(driver);
			ar.moveToElement(driver.findElement(By.xpath("(//h2[contains(@class,'a-size-mini')]/a[1])[5]"))).click()
					.perform();

			Thread.sleep(1000);
			BasePage.switchwindow(driver);
			Thread.sleep(2000);
			WebElement ff = driver.findElement(By.xpath("//*[@id='ppd']/div[4]/div[1]"));
			ff.getText();
			System.out.println("Searched Project first Project text" + ff);
			Thread.sleep(2000);

			String Searchedprice = driver.findElement(ProductPrice).getText();
			Thread.sleep(2000);
			String pr_price = Searchedprice.replaceAll(comma, "");
			System.out.println("Removed comma from product Price" + pr_price);

			int searchedpr = Integer.parseInt(pr_price);
			System.out.println("Product price is" + searchedpr);
			try {
				int number2 = Integer.parseInt(min31);
				System.out.println("Converted to integer" + number2); // output = 25
				int number21 = Integer.parseInt(max2);
				System.out.println(number21); // output = 25

				if ((searchedpr > number2) && (searchedpr < number21)) {
					System.err.println("Price is under range" + searchedpr);

				} else {
					System.out.println("Price is not under range" + searchedpr);
				}

			} catch (NumberFormatException ex) {
				ex.printStackTrace();
			}

		} catch (Exception e) {
			System.out.println(e.getMessage());

			// System.out.println(e);
		}

	}

}
