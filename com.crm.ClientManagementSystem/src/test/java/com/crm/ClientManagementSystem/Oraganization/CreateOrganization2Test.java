package com.crm.ClientManagementSystem.Oraganization;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.ClientManagementSystem.GenericLibrarya.BaseClass1;
import com.crm.ClientManagementSystem.GenericLibrarya.FileUtils;
import com.crm.ClientManagementSystem.GenericLibrarya.JavaUtility;
import com.crm.ClientManagementSystem.GenericLibrarya.SeleniumUtility;
import com.crm.ClientManagementSystem.GenericLibrarya.listenerImplementation1;

import objectRepository.LoginPage;
import objectRepository.OrganizationPage;
import objectRepository.homepage;
@Listeners(listenerImplementation1.class)
public class CreateOrganization2Test extends BaseClass1{
		@Test
	public void creat1() throws EncryptedDocumentException, IOException {
		homepage hp=new homepage(d);
		hp.getOrglink().click();
		OrganizationPage op=new OrganizationPage(d);
		op.getPlusicon().click();
		FileUtils f=new FileUtils();
		String organizationname = f.readDataFromExcel("Sheet1", 1, 1);

		String email = f.readDataFromExcel("Sheet1", 1, 2);
		
		
		String billaddress= f.readDataFromExcel("Sheet1", 1, 3);
				String shipaddress= f.readDataFromExcel("Sheet1", 1, 4);
		
		String billcity= f.readDataFromExcel("Sheet1", 1, 5);
		
		String shipcity = f.readDataFromExcel("Sheet1", 1, 6);
		
		String billstate= f.readDataFromExcel("Sheet1", 1, 7);
		
		String shipstate= f.readDataFromExcel("Sheet1", 1, 8);
		String billcountry= f.readDataFromExcel("Sheet1", 1, 9);
		
		String shipcountry= f.readDataFromExcel("Sheet1", 1, 10);
		
		String desc= f.readDataFromExcel("Sheet1", 1, 11);
		JavaUtility j=new JavaUtility();
		int number = j.generatRandomnum(25);
		op.creatOganization(d, organizationname+" "+number, email, "Engineering", billaddress, shipaddress, billcity, shipcity, billstate, shipstate, billcountry, shipcountry, desc);
		op.getSave().click();
	}
	}


