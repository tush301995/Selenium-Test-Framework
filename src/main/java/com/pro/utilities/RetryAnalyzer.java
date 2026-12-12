package com.pro.utilities;

import org.testng.IRetryAnalyzer;

import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer{
	
	private int retrycount=0;
	private static final int max_retry=2;
	
	
	@Override
	public boolean retry(ITestResult result)
	{
		if(retrycount<max_retry)
		{
			retrycount++;
			return true;
		}
		return false;
	}

}
