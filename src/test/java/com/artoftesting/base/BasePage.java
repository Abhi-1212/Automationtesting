package com.artoftesting.base;

import java.io.File;
import java.sql.Driver;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.InvalidSelectorException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.NoSuchFrameException;
import org.openqa.selenium.NoSuchWindowException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

public class BasePage extends BaseTest {
	public static String reportscreenshot;

	public static void selectdropdownbyindex(WebDriver driver, int indexsize, WebElement gtt) {
		try {
			Select drop = new Select(gtt);
			drop.selectByIndex(indexsize);
			log.info("Selected index is" + indexsize);
		} catch (NoSuchElementException e) {
			log.error("Selected index is" + indexsize + "is not cliackable", e.fillInStackTrace());
			throw new NoSuchElementException("The option at this index is not selected " + gtt);
		}

	}

	public static void selectdropdownbyvisibletext(WebDriver driver, String Text, WebElement yyy) {
		try {
			Select drop1 = new Select(yyy);
			drop1.selectByVisibleText(Text);
			log.info("Selected Text is: " + Text);
		} catch (NoSuchElementException e) {
			log.error("Selected Text is" + Text + "is not cliackable", e.fillInStackTrace());
			throw new NoSuchElementException("The option at this Text is not selected " + yyy);
			// TODO: handle exception
		}
	}

	public static void selectdropdownbyvalue(WebDriver driver, String Value, WebElement gtut) {
		try {
			Select drop = new Select(gtut);
			drop.deselectByValue(Value);
			log.info("Selected index is" + Value);
		}

		catch (NoSuchElementException e) {
			log.error("Selected value is" + Value + "is not cliackable", e.fillInStackTrace());
			throw new NoSuchElementException("no matching option elements are found " + gtut);
		}

	}

	public static String getTtle(WebDriver driver) {
		log.info("The title of the page is " + driver.getTitle());
		return driver.getTitle();

	}

	public static void click(WebDriver driver, WebElement elt) {
		try {
			elt.click();
			log.info("The element is clicked" + elt);

		} catch (InvalidSelectorException e) {
			log.error("the eleent is not clicked", e.fillInStackTrace());
			throw new InvalidSelectorException("Element is not clicked" + elt);

			// TOD=O: handle exception
		}

	}

	public static void switchwindow(WebDriver driver) {
		try {
			String parent = driver.getWindowHandle();
			Set<String> s = driver.getWindowHandles();
			// Now iterate using Iterator
			Iterator<String> I1 = s.iterator();
			while (I1.hasNext()) {
				String child_window = I1.next();
				if (!parent.equals(child_window)) {
					driver.switchTo().window(child_window);
					log.info("Window is switched to " + child_window);
					System.out.println("Switched window title is " + driver.switchTo().window(child_window).getTitle());
				}
			}

		} catch (NoSuchWindowException e) {
			// TODO: handle exception
			log.error("Window is not switched", e.fillInStackTrace());
			throw new NoSuchWindowException("Window switched is not working");
		}

	}

	public static int framebyindex(WebDriver driver, int indexframe) {
		try {
			driver.switchTo().frame(indexframe);
			log.info("Switched to frame index " + indexframe);
			return indexframe;
		} catch (NoSuchFrameException e) {
			// TODO: handle exception
			log.error("No frame is present with the index" + indexframe, e.fillInStackTrace());
			throw new NoSuchFrameException("Not switched to frame");
		}

	}

	public static boolean framebyName(WebDriver driver, String framename) {
		try {
			driver.switchTo().frame(framename);
			log.info("Switched to frame by name" + framename);
			return true;
		} catch (NoSuchFrameException e) {
			// TODO: handle exception
			log.error("Switched to frame by name is notworking" + e.getMessage());
			return false;
		}

	}

	public static void refresh(WebDriver driver) {
		driver.navigate().refresh();
		log.info("navigated page is Refereshed");

	}

	public static void navigateback(WebDriver driver) {
		driver.navigate().back();
		log.info("Page is navigated back to previous page");
	}

	public static void forwardto(WebDriver driver) {
		driver.navigate().forward();
		log.info("Page is navigated back to previous page");
	}

	public static boolean scrollDown(WebDriver driver) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,350)", "");

		log.info("Page scroll down");
		return true;
	}

	public static boolean scrollup(WebDriver driver) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,-350)", "");
		log.info("Page scroll down");
		return true;
	}

	public static boolean scrolltoelement(WebDriver driver, WebElement element) {
		try {
			JavascriptExecutor js1 = (JavascriptExecutor) driver;
			js1.executeScript("arguments[0].scrollIntoView();", element);
			log.info("Page scroll down");
		} catch (NoSuchElementException e) {
			// TODO: handle exception
			throw new NoSuchElementException("WebElement xpath is invalid" + element);
		}

		return true;
	}

	public static String getCurrentURL(WebDriver driver) {
		String kk = driver.getCurrentUrl();
		log.info("the current url is\n" + kk.trim());
		return kk;
	}

	public static String enterurl(WebDriver driver, String URL, ExtentTest test) {
		if (URL != null) {
			driver.get(URL);
			;
			log.info("the enter URL is\n " + URL.trim());
			test.log(LogStatus.INFO, "Launched url is" + URL.trim());
		} else {
			log.error("Please enter valid URL \n" + (URL.trim()));
			test.log(LogStatus.FAIL, "Entered url is invalid" + URL.trim());
		}

		return URL;

	}

	public boolean Movetoelement(WebDriver driver, String Locator, WebElement jj) {

		Actions as = new Actions(driver);
		as.moveToElement(jj).click().build();
		return false;
	}

	public static String Datewithtime() {
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy HH.mm.ss");
		LocalDateTime now = LocalDateTime.now();
		String date_time = dtf.format(now);
		System.out.println(date_time);

		return date_time;

	}

	public static String capturescreenshot(WebDriver driver) {
		reportscreenshot = new File("").getAbsolutePath().toString().trim() + "/ExtentReports/screenshot/";

		try {

			TakesScreenshot ts = (TakesScreenshot) driver;
			File source = ts.getScreenshotAs(OutputType.FILE);
			String Dest = reportscreenshot + Datewithtime() + ".png";
			File Destinantion = new File(Dest);
			FileUtils.copyFile(source, Destinantion);
			System.out.println("Screenshot Taken");
			return Dest;

		} catch (Exception e) {
			// TODO Auto-generated catch block
			System.out.println("Exception while taking screenshot");
			return e.getMessage();
		}

	}

	public static void reportpass(WebDriver driver, ExtentTest test, String ActualResult, String ExpectedResult) {
		String ScreenshotPath = capturescreenshot(driver);
		String image = test.addScreenCapture(ScreenshotPath);
		test.log(LogStatus.PASS, "Expected result is" + ExpectedResult + ",Actual Result is:" + ActualResult + image);
	}

	public static void reportfail(WebDriver driver, ExtentTest test, String ActualResult, String ExpectedResult) {
		String ScreenshotPath = capturescreenshot(driver);
		String image = test.addScreenCapture(ScreenshotPath);
		test.log(LogStatus.FAIL, "Expected result is" + ExpectedResult + ",Actual Result is:" + ActualResult + image);

	}
}
