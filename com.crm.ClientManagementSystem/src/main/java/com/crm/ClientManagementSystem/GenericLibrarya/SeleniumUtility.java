package com.crm.ClientManagementSystem.GenericLibrarya;

import java.awt.Desktop.Action;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class SeleniumUtility 
{
public void launchBrowser(WebDriver d) {
	d=new ChromeDriver();
}

public void maximizeBrowser(WebDriver d) {
	d.manage().window().maximize();
}
public void implicitWait(WebDriver d) {
	d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
}

public void navToApp(WebDriver d,String url) {
	d.get(url);
}
 public void mouseover(WebDriver d, WebElement address) {
	Actions a=new Actions(d);
	a.moveToElement(address).perform();
}
 
 public void logout(WebDriver d) {
	 d.quit();
 }
 
 public void handelvisibletext(WebElement address,String text) {
	 Select s=new Select(address);
	 s.selectByVisibleText(text);
	 
 }
}
