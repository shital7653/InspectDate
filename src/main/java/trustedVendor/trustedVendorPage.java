package trustedVendor;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import base.TestBase;
import utils.TestUtils;

public class trustedVendorPage extends TestBase {
	@FindBy(xpath = "//span[normalize-space()='Trusted Vendors']")
	WebElement MenuTrustedVendors;
	@FindBy(xpath = "//a[normalize-space()='All Vendors']")
	WebElement MenuAllVendors; 
	@FindBy(xpath = "//a[@class='btn circle-btn btn-primary']")
	WebElement PlusBtn;
	@FindBy(xpath = "")
	WebElement TitleTV;
	
	
	public trustedVendorPage() {
		PageFactory.initElements(driver, this);
	}
	
	public void addTrusVendor() {
		MenuTrustedVendors.click();
		MenuAllVendors.click();
		PlusBtn.click();
		String TitleActual =  TitleTV.getText(); 
		//System.out.println("Actual title is: " +TitleActual);
		//System.out.println("Expected title is: " +prop.getProperty("AddLenderTitleExp"));
		
		String ExpTrustedVendorMsg = prop.getProperty("AddTrustedVendorExp");		
		Assert.assertEquals(TitleActual, ExpTrustedVendorMsg, "Titles doesn't match");
		
		
		
	}

}
