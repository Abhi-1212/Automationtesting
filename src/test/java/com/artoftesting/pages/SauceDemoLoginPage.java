package com.artoftesting.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.artoftesting.base.BasePage;


public class SauceDemoLoginPage {
 WebDriver driver;
	
	private static final Logger log = LogManager.getLogger(SauceDemoLoginPage.class);
	
	@FindBy(id="user-name")
	 WebElement username;
	
	@FindBy(id="password")
  WebElement password;
	
	@FindBy(id="login-button")
	 	WebElement loginButton;
	
	@FindBy(xpath="//select[@data-test='product_sort_container']")
	WebElement selectfilter;
	
	
	
	
	
	
	
	
	public SauceDemoLoginPage(WebDriver driver) {
		this.driver = driver;
        PageFactory.initElements(driver, this);
	}
	
	
	public  void setUsername(String uname) {
		username.sendKeys(uname);
		log.info("Userentered username is "+uname);
	}
	
	
	public   void setPassword(String pwd) {
		password.sendKeys(pwd);
	
		log.info("Userentered password is"+pwd);
	}
	
	public  void clickLoginButton() {
		loginButton.click();
		
		log.info("User clicked on Submit");
	}
	
	public  SauceDemoInventoryPage login(String username, String password) throws Exception {
		log.info("Logging with username - " + username + "  and password - " + password);
		setUsername(username);
		setPassword(password);
		clickLoginButton();
		
		return new SauceDemoInventoryPage(driver);
	}
	

	public String getTitle() {
		return driver.getTitle();
	}
	
	
	public void Dropwe() {
		BasePage.selectdropdownbyvisibletext(driver, "Price (low to high)", selectfilter);
		
	}
	
	
	
}
