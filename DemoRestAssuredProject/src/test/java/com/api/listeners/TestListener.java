package com.api.listeners;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {
	private static final Logger logger = LogManager.getLogger(TestListener.class);

	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		logger.info("Test Suite Started!!!");
//		ITestListener.super.onStart(context);
	}

	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		logger.info("Test Suite Completed!!!");
//		ITestListener.super.onFinish(context);
	}

	@Override
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
		logger.error("Failed - " + result.getMethod().getMethodName());
//		ITestListener.super.onTestFailure(result);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		logger.info("Passed - " + result.getMethod().getMethodName());
		logger.info("Description - " + result.getMethod().getDescription());
//		ITestListener.super.onTestSuccess(result);
	}

	@Override
	public void onTestStart(ITestResult result) {
		// TODO Auto-generated method stub
		logger.info("Started - " + result.getMethod().getMethodName());
//		ITestListener.super.onTestStart(result);
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		logger.info("Skipped - " + result.getMethod().getMethodName());
//		ITestListener.super.onTestSkipped(result);
	}
}
