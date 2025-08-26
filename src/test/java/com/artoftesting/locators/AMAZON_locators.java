/**
 * 
 */
package com.artoftesting.locators;

import org.openqa.selenium.By;

/**
 * @author abhishek
 *
 */
public interface AMAZON_locators {
	By emailclick = By.xpath("//input[@id='ap_email']");//emial field xpath
	By Loginbutton = By.xpath("//span[text()[normalize-space()='Account & Lists']]");
	By Clickoncontinue = By.xpath("//input[@id='continue']");
	By ClickonPassword = By.xpath("//*[@id='ap_password']");
	By Clickonsubmitpass = By.xpath("//*[@id=\"signInSubmit\"]");
	By productsearchclick = By.xpath("//input[@id='twotabsearchtextbox']");
	By Firstviewproduct = By.xpath("(//h2[contains(@class,'a-size-mini')]/a[1])[1]");
	By Secondviewproduct = By.xpath("(//h2[contains(@class,'a-size-mini')]/a[1])[2]");
	By Username = By.xpath("//span[contains(@id,'nav-link-account')]");
	By searchedProduct = By.xpath("//h1[contains(@id,'title')]/span[1]");
	// @FindBy(xpath="//span[text()[normalize-space()='Account & Lists']]")
	// WebElement Loginbutton;
	By pricerange = By.xpath("//span[text()='₹1,000 - ₹5,000']");
	By ProductPrice = By.xpath("//*[contains(@class,'a-price aok-align-center ')]//span[2]/span[2]");

}
