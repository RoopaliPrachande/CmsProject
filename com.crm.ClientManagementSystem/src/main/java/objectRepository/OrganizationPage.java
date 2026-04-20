package objectRepository;

import java.sql.Driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.crm.ClientManagementSystem.GenericLibrarya.SeleniumUtility;

public class OrganizationPage
{
	@FindBy(xpath ="//img[@title='Create Organization...']")
	private WebElement plusicon;
	
	@FindBy(name ="accountname")
	private WebElement orgname;
	
	@FindBy(name ="email1")
	private WebElement email;
	
	@FindBy(name ="industry")
	private WebElement industrydropdown;
	
	@FindBy(name ="accounttype")
	private WebElement typedropdown;
	
	@FindBy(name ="assigntype")
	private WebElement groupradiobutton;
	
	@FindBy(name ="bill_street")
	private WebElement billingaddress;
	
	@FindBy(name ="bill_street")
	private WebElement shippingaddress;
	
	@FindBy(name ="bill_city")
	private WebElement billingcity ;
	
	@FindBy(name ="ship_city")
	private WebElement shippingcity;
	
	@FindBy(name ="bill_state")
	private WebElement billingstate;
   
	@FindBy(name ="ship_state")
	private WebElement shippingstate;
  
	@FindBy(name ="bill_country")
	private WebElement billingcountry;

	@FindBy(name ="ship_country")
	private WebElement shippingcountry;

	@FindBy(name ="description")
	private WebElement description;
   
	@FindBy(name ="button")
	private WebElement save;



 public  OrganizationPage (WebDriver d) {
	 PageFactory.initElements(d, this);
 }

 public WebElement getPlusicon() {
	return plusicon;
 }

 public WebElement getOrgname() {
	return orgname;
 }

 public WebElement getEmail() {
	return email;
 }

 public WebElement getIndustrydropdown() {
	return industrydropdown;
 }

 public WebElement getTypedropdown() {
	return typedropdown;
 }

 public WebElement getGroupradiobutton() {
	return groupradiobutton;
 }

 public WebElement getBillingaddress() {
	return billingaddress;
 }

 public WebElement getShippingaddress() {
	return shippingaddress;
 }

 public WebElement getBillingcity() {
	return billingcity;
 }

 public WebElement getShippingcity() {
	return shippingcity;
 }

 public WebElement getBillingstate() {
	return billingstate;
 }

 public WebElement getShippingstate() {
	return shippingstate;
 }

 public WebElement getBillingcountry() {
	return billingcountry;
 }

 public WebElement getShippingcountry() {
	return shippingcountry;
 }

 public WebElement getDescription() {
	return description;
 }

 public WebElement getSave() {
	return save;
 }
 
 //bussiness logic

 public void creatOganization(WebDriver d,String orgname,String email,String text,String billaddress,String shipaddress,String billcity,String shipcity,String billstate,String shipstate,String billcountry,String shipcountry,String desc) {
	 OrganizationPage op=new OrganizationPage(d);
	 op.getOrgname().sendKeys(orgname);
	 op.getEmail().sendKeys(email );
	 WebElement address = op.getIndustrydropdown();
	 SeleniumUtility s=new SeleniumUtility();
	 s.handelvisibletext(address, text);
	 
	 op.getBillingaddress().sendKeys(billaddress );
	 op.getShippingaddress().sendKeys(shipaddress );
	 op.getBillingcity().sendKeys(billcity);
	 op.getShippingcity().sendKeys(shipcity );
	 op.getBillingstate().sendKeys(billstate);
	 op.getShippingstate().sendKeys(shipstate);
	 op.getBillingcountry().sendKeys(billcountry);
	 op.getEmail().sendKeys(shipcountry);
	 op.getDescription().sendKeys(desc);
 }

}


