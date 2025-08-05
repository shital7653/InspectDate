package loginModule;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import base.TestBase;

public class LoginPage extends TestBase {
	
	@FindBy(css = "a[href='/users/sign_in']")
	WebElement SignInText;
	@FindBy(id = "user_email")
	WebElement Username;	
	@FindBy(id = "password_field")
	WebElement Password; 
	@FindBy(css = "button[name='button']")
	WebElement SignInBtn; 
	@FindBy(xpath = "//div[@class='alert alert-success alert-dismissable']")
	WebElement SuccessMsg;
	
	
	
	public LoginPage() {
		PageFactory.initElements(driver, this);
	}
	
	public void Login_verify() throws InterruptedException {
		SignInText.click();
		Username.sendKeys(prop.getProperty("username"));
		Password.sendKeys(prop.getProperty("password"));
		SignInBtn.click();
		Thread.sleep(2000);
		String ActualTxt = SuccessMsg.getText();
		//System.out.println("This is Actual Text: " + ActualTxt);
		//System.out.println("This is Expected Text: " + prop.getProperty("expText"));
		Assert.assertEquals(ActualTxt, prop.getProperty("expText"), "Success message doesn't match.");
		System.out.println("Login Successfully");
		
	}
}
