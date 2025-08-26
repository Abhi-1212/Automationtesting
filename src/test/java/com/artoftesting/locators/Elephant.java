package com.artoftesting.locators;

import org.openqa.selenium.By;

public interface Elephant {
	By emailclick = By.xpath("//input[@id='ap_email']");//emial field xpath
	
	By terminsurance=By.xpath("//*[@id='personal-insurance']/div[1]/a[3]");
	By work_email=By.xpath("(//input[@class='form-control'])[2]");
	By date_birth=By.xpath("(//input[@class='form-control'])[3]");
	By istoabacosel=By.xpath("//img[@alt='Smoking Yes']");
	By istoabaconosel=By.xpath("//img[@alt='Smoking No']");
	
	By Mobilenumber=By.xpath("(//input[@type='number'])[2]");
	
	By aboutuslogo =By.xpath("//*[text()='ABOUT US']");
	
	By aboutustext =By.xpath("//div[@class='aboutTitle']");
}
