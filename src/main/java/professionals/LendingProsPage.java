package professionals;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import base.TestBase;
import utils.TestUtils;

public class LendingProsPage extends TestBase {
	
	@FindBy(xpath = "//span[normalize-space()='Professionals']")
	WebElement ProfessionalsMenu; 
	@FindBy(xpath = "//a[normalize-space()='All Lending Pros']")
	WebElement AllLendingProsMenu;
	@FindBy(xpath = "//a[@class='btn circle-btn btn-primary']")
	WebElement AddLendingProBtn; 
	@FindBy(xpath = "//div[@class='modal-content']//h5[@id='myModalLabel']")
	WebElement AddLendingProTitle; 
	@FindBy(xpath = "//div[@class='modal-content']//input[@id='user_invitation_email']")
	WebElement Email; 
	@FindBy(xpath = "//select[@id='user_invitation_bank_id']")
	WebElement Lenders; 
	@FindBy(xpath = "//textarea[@id='user_invitation_message']")
	WebElement Message; 
	@FindBy(xpath = "//button[@id='btnUserInvitation']")
	WebElement SendInvitaionBtn;  
	@FindBy(xpath = "//div[@class='alert alert-success alert-dismissable']")
	WebElement SuccessMessage; 
	@FindBy(xpath = "//input[@id='user_profile_name']")
	WebElement LProName;
	@FindBy(xpath = "//input[@id='user_profile_contact']")
	WebElement LProPhone;
	@FindBy(xpath = "//input[@id='user_profile_department']")
	WebElement LProDepartment;
	@FindBy(xpath = "//input[@id='user_password']")
	WebElement LProPassword;
	@FindBy(xpath = "//input[@id='confirm_password']")
	WebElement LProConfirmPassword;
	@FindBy(xpath = "//input[@name='commit']")
	WebElement LProIAcceptBtn;
	
	
	
	
	public LendingProsPage() {
	PageFactory.initElements(driver, this);
	}
	
	public void addLendingPros() throws InterruptedException {
		ProfessionalsMenu.click();
		AllLendingProsMenu.click();
		Thread.sleep(1000);
		AddLendingProBtn.click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(AddLendingProTitle));
		String TitleActual =  AddLendingProTitle.getText(); 
		System.out.println("Title of the All Lending Pro: " + TitleActual);
		Assert.assertEquals(TitleActual, prop.getProperty("ExpLendingProTitle", "Add Lending Pro"));
		Email.sendKeys(prop.getProperty("LenderEmailForLPro"));
		Select Le = new Select(Lenders);
		Le.selectByVisibleText(prop.getProperty("LenderForLendingPro"));
		Message.sendKeys(prop.getProperty("MessageForLPro"));
		SendInvitaionBtn.click();
		Alert alert = driver.switchTo().alert();
		String AlertText = alert.getText();
		System.out.print("Alert is: " +AlertText);
		alert.accept();
		String ActSuccessMessage = SuccessMessage.getText();
		System.out.println("Actual Success Message is :" + ActSuccessMessage);
		String ExpLendingProMsg = prop.getProperty("ExpLendingProMsg");		
		Assert.assertEquals(ActSuccessMessage, ExpLendingProMsg, "Message doesn't match");
		
		
	}
	
	public void registerLendingPro() {
		
		driver.get(prop.getProperty("RegisterLinkForLPro"));
		String Ra_LProName = TestUtils.RandomNameGenerator();
		System.out.println("Random Name of the Lending Pro is: " +Ra_LProName);
		LProName.sendKeys(Ra_LProName);
		String Ra_LProPhone = TestUtils.RandomMobileNumberGenerator();
		LProPhone.sendKeys(Ra_LProPhone);
		LProDepartment.sendKeys(prop.getProperty("RegisterLProDepartment")); 
		LProPassword.sendKeys(prop.getProperty("RegisterLProPassword"));
		LProConfirmPassword.sendKeys(prop.getProperty("RegisterLProConPass"));
		LProIAcceptBtn.click();
		
		String expectedUrl = "https://inspectdate-staging.tntra.io";
		Assert.assertTrue(driver.getCurrentUrl().contains(expectedUrl), "User was not redirected to expected page after registration");
		
		
	}

}
