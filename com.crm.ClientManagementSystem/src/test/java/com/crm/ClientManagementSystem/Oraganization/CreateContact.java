package com.crm.ClientManagementSystem.Oraganization;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.ClientManagementSystem.GenericLibrarya.BaseClass1;
import com.crm.ClientManagementSystem.GenericLibrarya.FileUtils;
import com.crm.ClientManagementSystem.GenericLibrarya.JavaUtility;
import com.crm.ClientManagementSystem.GenericLibrarya.listenerImplementation1;

import objectRepository.CreatContactPage;
import objectRepository.homepage;
@Listeners(listenerImplementation1.class)
public class CreateContact extends BaseClass1{
	@Test
 public void creat() throws EncryptedDocumentException, IOException {
	 homepage hp=new homepage(d);
	 hp.getContactlink().click();
	 CreatContactPage c=new CreatContactPage(d);
	 c.getContactPlusIcon().click();
	 FileUtils f=new FileUtils();
	 String Firstname= f.readDataFromExcelContact("Sheet1", 1, 1);
	 String Lastname= f.readDataFromExcelContact("Sheet1", 1, 2);
	 String Orgtname= f.readDataFromExcelContact("Sheet1", 1, 3);
	 String Email= f.readDataFromExcelContact("Sheet1", 1, 4);
	 String MobileNo= f.readDataFromExcelContact("Sheet1", 1, 5);
	 String MailingCity= f.readDataFromExcelContact("Sheet1", 1, 6);
	 String MailingState= f.readDataFromExcelContact("Sheet1", 1, 7);
	 String MailingCountry= f.readDataFromExcelContact("Sheet1", 1, 8);
	 String Desp= f.readDataFromExcelContact("Sheet1", 1, 9);
	 JavaUtility j=new JavaUtility();
	int number = j.generatRandomnum(25);
	c.creatContact(d, Firstname+" "+number, Lastname, Orgtname, Email, MobileNo, MailingCity, MailingState, MailingCountry, Desp);
	c.getSavelink().click();
 }
}
