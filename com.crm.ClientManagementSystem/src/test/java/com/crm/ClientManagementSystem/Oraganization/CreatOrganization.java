package com.crm.ClientManagementSystem.Oraganization;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.crm.ClientManagementSystem.GenericLibrarya.BaseClass1;
import com.crm.ClientManagementSystem.GenericLibrarya.FileUtils;
import com.crm.ClientManagementSystem.GenericLibrarya.SeleniumUtility;

import objectRepository.OrganizationPage;
import objectRepository.homepage;

public class CreatOrganization extends BaseClass1{
	@Test
public void creat() throws EncryptedDocumentException, IOException {
	homepage hp=new homepage(d);
	hp.getOrglink().click();
	OrganizationPage op=new OrganizationPage(d);
	op.getPlusicon().click();
	FileUtils f=new FileUtils();
	String organizationname = f.readDataFromExcel("Sheet1", 1, 1);
	op.getOrgname().sendKeys(organizationname);
	String email = f.readDataFromExcel("Sheet1", 1, 2);
	op.getEmail().sendKeys(email );
	WebElement address = op.getIndustrydropdown();
	SeleniumUtility s=new SeleniumUtility();
	s.handelvisibletext(address, "Engineering");
	
	String billaddress= f.readDataFromExcel("Sheet1", 1, 3);
	op.getBillingaddress().sendKeys(billaddress );
	String shipaddress= f.readDataFromExcel("Sheet1", 1, 4);
	op.getShippingaddress().sendKeys(shipaddress );
	String billcity= f.readDataFromExcel("Sheet1", 1, 5);
	op.getBillingcity().sendKeys(billcity);
	String shipcity = f.readDataFromExcel("Sheet1", 1, 6);
	op.getShippingcity().sendKeys(shipcity );
	String billstate= f.readDataFromExcel("Sheet1", 1, 7);
	op.getBillingstate().sendKeys(billstate);
	String shipstate= f.readDataFromExcel("Sheet1", 1, 8);
	op.getShippingstate().sendKeys(shipstate);
	String billcountry= f.readDataFromExcel("Sheet1", 1, 9);
	op.getBillingcountry().sendKeys(billcountry);
	String shipcountry= f.readDataFromExcel("Sheet1", 1, 10);
	op.getEmail().sendKeys(shipcountry);
	String desc= f.readDataFromExcel("Sheet1", 1, 11);
	op.getDescription().sendKeys(desc);
	op.getSave().click();
}
}
