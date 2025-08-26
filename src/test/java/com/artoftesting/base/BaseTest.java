package com.artoftesting.base;

import java.io.FileInputStream;
import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterSuite;

import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

	protected static WebDriver driver;
	public static Logger log = LogManager.getLogger(BaseTest.class);
	public static Properties envConfig;
	static WebDriverWait wait;

	// Environment value fetched from POM with 'careersIn' and 'production' being
	// the valid values
	public static final String ENV = System.getProperty("env", "Amazon");

	// BROWSER value fetched from POM with Chrome being the default value
//	private static final String BROWSER = System.getProperty("browser", "Firefox");

	// Automation suite setup method to configure and instantiate a particular
	// browser

	public static String suiteSetup(String Browser, String Urlvalue) throws Exception {

		// Browser configuration - can add more browsers and remote driver here
		if (Browser.equalsIgnoreCase("Firefox")) {
			// WebDriverManager.firefoxdriver().setup();

			// can also use set property method for browser executables

			System.setProperty("webdriver.gecko.driver", "C:\\Users\\abhishek\\Downloads\\abhi\\geckodriver.exe");

			FirefoxOptions fx = new FirefoxOptions();
		//	fx.setHeadless(false);
			driver = new FirefoxDriver(fx);

		} else if (Browser.equalsIgnoreCase("Chrome")) {
			// WebDriverManager.chromedriver().setup();
			System.setProperty("webdriver.chrome.driver",
					"C:\\Users\\abhishek\\Downloads\\chromedriver-win64\\chromedriver.exe");
			// Instantiate a ChromeDriver class.

			ChromeOptions options = new ChromeOptions();
			options.addArguments("--disable-notifications");
			options.setAcceptInsecureCerts(true);
			// options.setExperimentalOption("useAutomationExtension", false);
			driver = new ChromeDriver(options);
			// System.setProperty("webdriver.chrome.driver","pathto\\chromedriver.exe");
			// ChromeOptions options = new ChromeOptions();

		} else if (Browser.equals("IE")) {
			WebDriverManager.iedriver().setup();
			driver = new InternetExplorerDriver();
		} else {
			throw new RuntimeException("Browser type unsupported");
		}

		// Setting implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.manage().window().maximize();


		// Setting WebDriverWait with max timeout value of 20 seconds
//	wait = new WebDriverWait(driver, Duration.ofSeconds(50));
//	wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("hj"))));

		// Environment specific properties file loading
		InputStream configFile = new FileInputStream(System.getProperty("user.dir")
				+ "\\src\\test\\java\\com\\artoftesting\\config\\" + ENV + ".properties");
		envConfig = new Properties();
		envConfig.load(configFile);
		String URLis = envConfig.getProperty(Urlvalue);
		return URLis;
	}

	public static void loadBaseUrl(ExtentTest test, String Browsername, String Url) throws Exception {

		String jj = suiteSetup(Browsername, Url);

		if (jj.length() > 0) {
			driver.get(jj);
			test.log(LogStatus.INFO, "the entered url is: " + jj);
			System.out.println("URL launched");
		} else {
			test.log(LogStatus.FAIL, "the entered URL is not Valid" + jj);
			throw new NullPointerException("Please enter valid URL to Launch");
		}
	}

	@AfterSuite
	public void suiteTearDown() {
		// driver.quit();
		System.out.println("All Test are run from the suit is Completed");
	}

}
