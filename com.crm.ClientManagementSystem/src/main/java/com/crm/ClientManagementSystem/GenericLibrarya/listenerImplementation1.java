package com.crm.ClientManagementSystem.GenericLibrarya;

import java.io.File;
import java.io.IOException;

import org.apache.poi.xssf.model.ThemesTable.ThemeElement;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.google.common.io.Files;

public class listenerImplementation1 extends BaseClass1 implements ITestListener
	{
	ExtentReports r;
		@Override
		public void onTestStart(ITestResult result)
		{
			Reporter.log("TestScript exicution started",true);
		}

		@Override
		public void onTestSuccess(ITestResult result) {
			String name=result.getName();
			r.createTest(name);
		}
		@Override
		public void onFinish(ITestContext context)
		{
			r.flush();
			Reporter.log("Exucution completed",true);
		}
		

		@Override
		public void onStart(ITestContext context)  
		{
			ExtentSparkReporter reporter=new ExtentSparkReporter("./ExtentReport/report.html");
			reporter.config().setDocumentTitle("CMS");
			reporter.config().setReportName("CMS Execution");
			reporter.config().setTheme(Theme.DARK);
			r=new ExtentReports();
			r.attachReporter(reporter);
			r.setSystemInfo("url", "http://localhost:8888");
			r.setSystemInfo("os", "windows");
			r.setSystemInfo("browser", "chrome");
			r.setSystemInfo("test engg", "roopa");	
			
		}

		@Override
		public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
			
		}

		@Override
		public void onTestFailedWithTimeout(ITestResult result) {
			
		}

		@Override
		public void onTestFailure(ITestResult result)
		{
			String name = result.getName();
			JavaUtility j=new JavaUtility();
			String dateandtimestamp = j.getDateAndTime("dd-MM-yyyy hh-mm-ss");
			TakesScreenshot t=(TakesScreenshot)d;
			File src = t.getScreenshotAs(OutputType.FILE);
			
			File dst = new File("./screenshot/"+name+" "+dateandtimestamp+".png");
			try {
              Files.copy(src, dst);
			     } catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			     }
		     }

		@Override
		public void onTestSkipped(ITestResult result) {
		
		}
	}


