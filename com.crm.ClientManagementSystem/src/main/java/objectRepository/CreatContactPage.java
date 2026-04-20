package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreatContactPage
{

	@FindBy(xpath ="//img[@title='Create Contact...']")
	private WebElement contactPlusIcon;
	
	@FindBy(name ="salutationtype")
	private WebElement nameDropDown;
	
	@FindBy(name ="firstname")
	private WebElement nametxt;
	
	@FindBy(name ="lastname")
	private WebElement lastname;
	
	@FindBy(name ="account_name")
	private WebElement orgname;
	
	@FindBy(name ="email")
	private WebElement email;
	
	@FindBy(name ="mobile")
	private WebElement mobile;
	
	@FindBy(name ="mailingcity")
	private WebElement mailingcity;
	
	@FindBy(name ="mailingstate")
	private WebElement mailingstate;
	
	@FindBy(name ="mailingcountry")
	private WebElement mailingcountry;
	 
	@FindBy(name="description")
	private WebElement desp;
	
	@FindBy(name="button")
	private WebElement savelink;
	
	public CreatContactPage (WebDriver d) {
		 PageFactory.initElements(d, this);
	 }

	public WebElement getContactPlusIcon() {
		return contactPlusIcon;
	}

	public WebElement getNameDropDown() {
		return nameDropDown;
	}

	public WebElement getNametxt() {
		return nametxt;
	}

	public WebElement getLastname() {
		return lastname;
	}

	public WebElement getOrgname() {
		return orgname;
	}

	public WebElement getEmail() {
		return email;
	}

	public WebElement getMobile() {
		return mobile;
	}

	public WebElement getMailingcity() {
		return mailingcity;
	}

	public WebElement getMailingstate() {
		return mailingstate;
	}

	public WebElement getMailingcountry() {
		return mailingcountry;
	}

	public WebElement getDesp() {
		return desp;
	}

	public WebElement getSavelink() {
		return savelink;
	}

	
//Bussines Logic
	public void creatContact(WebDriver d,String fname,String lname,String orgname,String email,String mobileno,String mailingcity,String mailingstate,String mailingcountry,String desp) {
		CreatContactPage c=new CreatContactPage(d);
		c.getNametxt().sendKeys(fname);
		c.getLastname().sendKeys(lname);
		c.getOrgname().sendKeys(orgname);
		c.getEmail().sendKeys(email);
		c.getMobile().sendKeys(mobileno);
		c.getMailingcity().sendKeys(mailingcity);
		c.getMailingstate().sendKeys(mailingstate);
		c.getMailingcountry().sendKeys(mailingcountry);
		c.getDesp().sendKeys(desp);
	}
	
}
