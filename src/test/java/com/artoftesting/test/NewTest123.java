package com.artoftesting.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import com.artoftesting.util.ExcelUtil;

public class NewTest123 {
  @Test
  public void f() throws Exception {
	  System.setProperty(
	            "webdriver.chrome.driver",
	            "C:\\Users\\abhishek\\Downloads\\ArtOfTestingAutomationFramework-master\\chromedriver-win64\\chromedriver.exe");
	        // Instantiate a ChromeDriver class.
	  ChromeOptions options = new ChromeOptions();
	  
	  options.addArguments("--disable-notifications");
	        WebDriver driver = new ChromeDriver(options);
	 
	        // Maximize the browser
	        driver.manage().window().maximize();
	 
	        // Launch Website
	        driver.get("https://elephant.in/");
	        Thread.sleep(3000);
	        
	        WebElement ac=driver.findElement(By.xpath("//*[@id='personal-insurance']/div[1]/a[3]"));
	        Actions a=new Actions(driver);
	        
	        a.moveToElement(ac).click().perform();
	        
	        
	        
	    }
	  
	  
	  
  }

