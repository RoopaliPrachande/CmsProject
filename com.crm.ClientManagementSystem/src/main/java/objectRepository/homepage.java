
package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class homepage {
@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
private WebElement profile;

@FindBy(linkText ="Sign Out")
private WebElement signoutlink;

@FindBy(linkText ="Calendar")
private WebElement Calenderlink;

@FindBy(linkText ="Leads")
private WebElement leadslink;

@FindBy(xpath ="//a[text()='Organizations']")
private WebElement orglink;

@FindBy(linkText ="Contacts")
private WebElement contactlink;

@FindBy(linkText ="//a[text()='Opportunities']/parent::td[@class='tabUnSelected']")
private WebElement opertunitylink;

@FindBy(xpath ="//a[text()='Products']")
private WebElement productlink;

@FindBy(xpath ="//a[text()='Documents']")
private WebElement documentlink;

@FindBy(linkText  ="Email")
private WebElement emailtlink;

@FindBy(linkText  ="//a[text()='Trouble Tickets']/parent::td[@class='tabUnSelected']")
private WebElement troubleTicketlink;

@FindBy(linkText  ="//a[text()='Dashboard']/parent::td[@class='tabUnSelected']")
private WebElement dashboardlink;

//initialization

public WebElement getProfile() {
	return profile;
}

public WebElement getSignoutlink() {
	return signoutlink;
}

public WebElement getCalenderlink() {
	return Calenderlink;
}

public WebElement getLeadslink() {
	return leadslink;
}

public WebElement getOrglink() {
	return orglink;
}

public WebElement getContactlink() {
	return contactlink;
}

public WebElement getOpertunitylink() {
	return opertunitylink;
}

public WebElement getProductlink() {
	return productlink;
}

public WebElement getDocumentlink() {
	return documentlink;
}

public WebElement getEmailtlink() {
	return emailtlink;
}

public WebElement getTroubleTicketlink() {
	return troubleTicketlink;
}

public WebElement getDashboardlink() {
	return dashboardlink;
}

public  homepage(WebDriver d)
{
	PageFactory.initElements(d, this);
}

}
