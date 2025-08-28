package com.artoftesting.test;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class NewTest {
	 @Test(alwaysRun = true,invocationCount = 2,skipFailedInvocations = true,invocationTimeOut = 2000)
	  public void f1() {
		  System.out.println("Test1 annotation");
	  }
	  @Test(alwaysRun = true,groups = {"Smoke"})
	  public void f2() {
		  
		  
		  
	
	    }
	  
  @BeforeMethod(groups = {"Smoke"})
  public void beforeMethod() {
	  System.out.println("beforeMethod annotation");
  }

  @AfterMethod
  public void afterMethod() {
	  System.out.println("afterMethod annotation");
  }

  @BeforeClass
  public void beforeClass() {
	  System.out.println("beforeClass annotation");
  }

  @AfterClass
  public void afterClass() {
	  System.out.println("afterClass annotation");
  }

  @BeforeTest
  public void beforeTest() {
	  System.out.println("beforeTest annotation");
  }

  @AfterTest
  public void afterTest() {
	  System.out.println("afterTest annotation");
  }

  @BeforeSuite
  public void beforeSuite() {
	  System.out.println("beforeSuite annotation");
  }

  @AfterSuite
  public void afterSuite() {
  
	  System.out.println("afterSuite annotation");}

}
