package com.artoftesting.pages;

import static org.testng.Assert.assertEquals;

import java.util.NoSuchElementException;

import org.openqa.selenium.WebDriver;

import com.artoftesting.base.BaseTest;
import com.artoftesting.locators.Elephant;
import com.relevantcodes.extentreports.ExtentTest;

public class Elephant_Homepage extends BaseTest  implements Elephant {
	public WebDriver driver;

	public Elephant_Homepage(WebDriver driver) {
		this.driver = driver;

	}
	public void ClickonTermlifeinsurance(ExtentTest test) {
		try {
			driver.findElement(terminsurance).click();
			log.info("user is clicked on "+terminsurance);
			
		} catch (Exception e) {
			// TODO: handle exception
			log.error("Xpath of "+terminsurance+"is not working");
			throw new NoSuchElementException("terminsurance xpath is not working"+terminsurance);
		}
		
		
	}
	
	
	public void verify_TermInsurance_pageloaded() {
	//	String title=driver.findElement().getText();
		
	}
	
	public void Enterworkemail(String workemail) {
		try {
			driver.findElement((work_email)).sendKeys(workemail);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
//	(String)ExcelTestdata.ExcelDataHeader("workemail")
	public void dateofbirth(String Datebirth) {
		driver.findElement((date_birth)).sendKeys(Datebirth);
		
		
	}
	
	
	
	
	public String istobacoselected(String boo) {
		if(boo.equalsIgnoreCase("TRUE")) {
			driver.findElement((istoabacosel)).click();
		}
		else if (boo.equalsIgnoreCase("FALSE")) {
			driver.findElement((istoabaconosel)).click();
		}
		else {
			System.out.println("User enterd invalid boolean value");
		}
		return boo;
		
	}
	public void entermobile(String entermobilenumber) {
		driver.findElement((Mobilenumber)).sendKeys(entermobilenumber);
	}
	
	public void verifyAboutus() {
		try {
			driver.findElement(aboutuslogo).click();
		}catch (Exception e) {
			throw new NoSuchElementException("about us button is not clicked"+e.getMessage());
			
		}
		}
	
	
	public void verifyaboutustext() {
		try {
			String textabout=driver.findElement((aboutustext)).getText();	
			if(textabout.length()>0) {
				System.out.println("About us text is"+textabout);
				assertEquals(textabout, textabout);
			}else {
				System.out.println("About us No text"+textabout);
			}
		} catch (NoSuchElementException e) {
			// TODO: handle exception
			System.out.println("Element is not present"+e.getMessage());
		}
		
		
	}
	
	
	
	

	
}
