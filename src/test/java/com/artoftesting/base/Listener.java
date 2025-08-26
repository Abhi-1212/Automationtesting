package com.artoftesting.base;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listener implements ITestListener {

	public void onTestStart(ITestResult result) {
		// TODO Auto-generated method stub
		System.out.println("TestName " +result.getMethod().getMethodName().toString()+" Started");
	}

	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		System.out.println("Testname "+result.getMethod().getMethodName().toString()+" Success");
	}

	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
		System.out.println("Testname "+result.getMethod().getMethodName().toString()+" Failed");
	}

	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		System.out.println("Testname "+result.getMethod().getMethodName().toString()+" Skipped");
	}

	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		System.out.println("Testname "+result.getMethod().getMethodName().toString()+" onTestFailedButWithinSuccessPercentage");
	}

	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		System.out.println("Testname "+result.getMethod().getMethodName().toString()+" onTestFailedWithTimeout");
	}

	public void onStart(ITestResult result) {
		// TODO Auto-generated method stub
		System.out.println("Testname "+result.getMethod().getMethodName().toString()+" onStart");
	}

	public void onFinish(ITestResult result) {
		// TODO Auto-generated method stub
		System.out.println("Testname "+result.getMethod().getMethodName().toString()+" Finsh");
	}

}
