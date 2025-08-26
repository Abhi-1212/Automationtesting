package com.artoftesting.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SauceDemoInventoryPage {

	WebDriver driver;
	
	@FindBy(css="div.product_label")
	WebElement productLabel;

//	@FindBy(xpath="//div[text()="+Product_Search+"]")
	WebElement product_list;
	public SauceDemoInventoryPage(WebDriver driver) {
		this.driver = driver;
        PageFactory.initElements(driver, this);
	}
	
	
	public String getProductLabel() {
		return productLabel.getText();
	}
	
	
	public static boolean ClickonProduct(String product_name,WebDriver driver) {
		driver.findElement(By.xpath("//div[text()="+product_name+"]")).click();
		return true;
		
		
	}
}
