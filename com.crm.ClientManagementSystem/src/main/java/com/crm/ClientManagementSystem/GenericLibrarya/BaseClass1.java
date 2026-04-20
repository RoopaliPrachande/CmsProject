package com.crm.ClientManagementSystem.GenericLibrarya;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import objectRepository.LoginPage;
import objectRepository.homepage;

public class BaseClass1
{
public static WebDriver d;
FileUtils f=new FileUtils();
SeleniumUtility sutil=new SeleniumUtility();

@BeforeSuite
public void connectingWithDataBase() {
 Reporter.log("database connected",true);
}

@BeforeTest
public void launchTheBrowser() throws IOException {
	
	d=new ChromeDriver();
	sutil.maximizeBrowser(d);
	sutil.implicitWait(d);
	d.manage().window().maximize();
	d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	String URL = f.readDataFromPropertyFile("url");
	sutil.navToApp(d, URL);
}

@BeforeMethod
public void loginToCMS() throws IOException
{
	String un = f.readDataFromPropertyFile("username");
	LoginPage lp=new LoginPage(d);
	
	lp.getUntxb().sendKeys(un);
	String pwd = f.readDataFromPropertyFile("password");
	lp.getPwtxb().sendKeys(pwd);
	lp.getLogin().click();
	    Reporter.log("loged in",true);
}

@AfterMethod
public void logoutfromCMS() 
{
homepage hp=new homepage(d);
WebElement element = hp.getProfile();
sutil.mouseover(d, element);
hp.getOrglink().click();
	}

@AfterTest
public void closetheBrowser() {
	sutil.logout(d);
	}

@AfterSuite
public void disconnectFromDatabase() {
	 Reporter.log("Database Disconnected",true);
	}
	
}
