package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage 
{
	//declaration
@FindBy (name = "user_name")
private WebElement untxb;

@FindBy (name = "user_password")
private WebElement pwtxb;

@FindBy (id = "submitButton")
private WebElement login;

//initialization
public  LoginPage(WebDriver d) {
	PageFactory.initElements(d, this);
}
//utilization

public WebElement getUntxb() {
	return untxb;
}

public WebElement getPwtxb() {
	return pwtxb;
}

public WebElement getLogin() {
	return login;
}

//bussiness logic
 public void logintoCms(WebDriver d,String un,String pwd) {
	 LoginPage l=new LoginPage(d);
	 l.untxb.sendKeys(un);
	 l.pwtxb.sendKeys(pwd);
	 l.login.click();
 }
 
 
}
