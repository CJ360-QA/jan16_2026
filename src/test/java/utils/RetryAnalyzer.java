package utils;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer{

	
	int attempt=0;
	int retrycount=5;
	
	public boolean retry(ITestResult result) {
		
		if(attempt<retrycount) {
			 
			attempt++;
			return true;
		}
		return false;
	}
}
