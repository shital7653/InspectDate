package lenders;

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

public class LendersPage extends TestBase {
	
	@FindBy(xpath = "//a[normalize-space()='Add Lender']")
	WebElement MenuAddLenders; 
	@FindBy(xpath = "//h2[normalize-space()='Add Lender']")
	WebElement TitleAddLenders; 
	@FindBy(xpath = "//input[@id='bank_bank_name']")
	WebElement LendersName; 
	@FindBy(xpath = "//input[@id='bank_url']")
	WebElement Website;
	@FindBy(xpath = "//input[@id='bank-logo']")
	WebElement Logo; 
	@FindBy(xpath = "//input[@id='bank_primary_contact_name']")
	WebElement ContactName; 
	@FindBy(xpath = "//input[@id='bank_phone_number']")
	WebElement ContactPhone;
	@FindBy(xpath = "//input[@id='bank_email']")
	WebElement ContactEmail;
	@FindBy(xpath = "//input[@id='bank_address_attributes_street']")
	WebElement AddressStreet;
	@FindBy(xpath = "//input[@id='bank_address_attributes_suite']")
	WebElement AddressSuite;
	@FindBy(xpath = "//input[@id='bank_address_attributes_city']")
	WebElement AddressCity;
	@FindBy(xpath = "//select[@id='bank_address_attributes_state_id']")
	WebElement AddressState;
	@FindBy(xpath = "//input[@id='bank_address_attributes_zipcode']")
	WebElement AddressZipcode;
	@FindBy(xpath = "//div[@class='form-group']//div[1]//label[1]//span[1]")
	WebElement Flow1ChkBox; 
	@FindBy(xpath = "//div[@class='form-group']//div[2]//label[1]//span[1]")
	WebElement Flow2ChkBox; 
	@FindBy(xpath = "//div[@class='form-group']//div[3]//label[1]//span[1]")
	WebElement Flow3ChkBox; 
	@FindBy(xpath = "//div[@class='form-group']//div[4]//label[1]//span[1]")
	WebElement Flow4ChkBox; 
	@FindBy(xpath = "//div[@class='form-group']//div[5]//label[1]//span[1]")
	WebElement Flow5ChkBox; 
	@FindBy(xpath = "//input[@name='commit']")
	WebElement SubmitBtn;
	@FindBy(xpath ="//div[@class='alert alert-success alert-dismissable']")
	WebElement succsesMsg; 
	
	
	public LendersPage(){
		PageFactory.initElements(driver, this);
	}
	
	public void addLender() throws InterruptedException {
		MenuAddLenders.click();
		Thread.sleep(2000);
		String TitleActual =  TitleAddLenders.getText(); 
		//System.out.println("Actual title is: " +TitleActual);
		//System.out.println("Expected title is: " +prop.getProperty("AddLenderTitleExp"));
		Assert.assertEquals(TitleActual, prop.getProperty("AddLenderTitleExp", "Add Lenders Page title doesn't match"));
		String Ra_LendersName = TestUtils.RandomNameGenerator();
		LendersName.sendKeys(Ra_LendersName);
		Website.sendKeys(TestUtils.RandomWebsiteGenerator());
		Logo.sendKeys(prop.getProperty("LogoPath"));
		String Ra_ContactName = TestUtils.RandomNameGenerator();
		ContactName.sendKeys(Ra_ContactName);
		String Ra_ContactPhone = TestUtils.RandomMobileNumberGenerator();
		ContactPhone.sendKeys(Ra_ContactPhone);
		String Ra_ContactEmail = TestUtils.RandomEmailGenerator();
		ContactEmail.sendKeys(Ra_ContactEmail);
		AddressStreet.sendKeys(TestUtils.RandomStreet());
		AddressSuite.sendKeys(prop.getProperty("Suite"));
		AddressCity.sendKeys(TestUtils.RandomCity());
		AddressZipcode.sendKeys(TestUtils.RandomZipcode());
		Flow1ChkBox.click();
		Flow2ChkBox.click();
		Flow3ChkBox.click();
		Flow4ChkBox.click();
		Flow5ChkBox.click();
		SubmitBtn.click();	
		// Check the added data on the listing page
		String ActualMsg = succsesMsg.getText();
		Assert.assertTrue(ActualMsg.contains(prop.getProperty("ExpAddLenderSucMsg")));
		
		boolean nameFound = false;

		List<WebElement> rows = driver.findElements(By.cssSelector("#bank_listing tbody tr"));

		for (WebElement row : rows) {
		    // Get the bank name cell
		    String bankNameCell = row.findElement(By.cssSelector("td.bank-name a")).getText().trim();
		    //String bankName = bankNameCell.getText().trim();

		    if (bankNameCell.equalsIgnoreCase(Ra_LendersName)) {
		    	nameFound = true;
		        
		        String contact = row.findElement(By.cssSelector("td.contact-name")).getText().trim();
		        String email = row.findElement(By.cssSelector("td.email-id")).getText().trim();
		        String phone = row.findElement(By.cssSelector("td.phone-number")).getText().trim();
		        Assert.assertEquals(contact, Ra_ContactName, "Contact name doesn't match");
		        Assert.assertEquals(email, Ra_ContactEmail, "Email doesn't match");
		        String actualPhoneDigits = phone.replaceAll("\\D", "");
		        String expectedPhoneDigits = Ra_ContactPhone.replaceAll("\\D", "");
		        Assert.assertEquals(actualPhoneDigits, expectedPhoneDigits, "Phone doesn't match");
		        System.out.println("All values matched for lender: " + bankNameCell);
		        // Optional: click or perform action
		        // bankNameCell.click();

		        break;
		    }
		}

		// Assertion to verify name was found
		Assert.assertTrue(nameFound, "Lender name '" + Ra_LendersName + "' not found in the table.");
				
	}
	// Fetching data from excel to add as a Lender
	public void chk_addedLender() throws InterruptedException {
		MenuAddLenders.click();
		Thread.sleep(2000);		
		//LendersName.sendKeys(TestUtils.);
	
	}
	/*public void checkAddLender(String username, String website) throws InterruptedException {
		MenuAddLenders.click();
		Thread.sleep(2000);
		LendersName.sendKeys(username);
		Website.sendKeys(website);
	} */
	public void updateLender(String SearchLendersName) throws InterruptedException {
		System.out.println("This the search name" +SearchLendersName);
		//String SearchLendersName = "Louie Okuneva";
		//boolean nameFound = false;		
		/* with the loop
		 * List<WebElement> rows = driver.findElements(By.cssSelector("#bank_listing tbody tr"));

		for (WebElement row : rows) {
		    String bankNameCell = row.findElement(By.cssSelector("td.bank-name a")).getText().trim();
		    
		    if (bankNameCell.equalsIgnoreCase(SearchLendersName)) {
		    	nameFound = true;
		    	// Find 3-dots button inside this row and click it
        		WebElement threeDots = row.findElement(By.xpath(".//button[contains(@class,'btn-light')]"));
        		threeDots.click();
		    	// Wait for dropdown and click Update
        		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        		WebElement updateLink = wait.until(ExpectedConditions.visibilityOfElementLocated(
            	By.xpath("//div[contains(@class,'dropdown-menu') and contains(@class,'show')]//a[normalize-space()='Update']")));

        updateLink.click();	    
		    } 
		} */
		// With accessing the row
		WebElement row = driver.findElement(By.xpath("//td[@class='bank-name']/a[normalize-space(text())='" + SearchLendersName + "']/ancestor::tr"));
		WebElement ThreeDots = row.findElement(By.xpath(".//button[contains(@class,'btn-light')]"));
		ThreeDots.click(); 
		// Wait for dropdown to appear
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		WebElement updateOption = wait.until(ExpectedConditions
		    .visibilityOfElementLocated(By.xpath("//div[contains(@class,'dropdown-menu') and contains(@class,'show')]//a[normalize-space()='Update']")));
		updateOption.click();
		// Update page
		String Ra_LendersName = TestUtils.RandomNameGenerator();		
		LendersName.clear(); 
		LendersName.sendKeys(Ra_LendersName);
		System.out.println("New Lender Name:" +Ra_LendersName);
		String Ra_website = TestUtils.RandomWebsiteGenerator();
		Website.clear();
		Website.sendKeys(Ra_website);
		Logo.clear();
		Logo.sendKeys(prop.getProperty("LogoPath"));
		ContactName.clear();
		String Ra_ContactName = TestUtils.RandomNameGenerator();		
		ContactName.sendKeys(Ra_ContactName);
		ContactPhone.clear();
		String Ra_ContactPhone = TestUtils.RandomMobileNumberGenerator();
		ContactPhone.sendKeys(Ra_ContactPhone);
		ContactEmail.clear();
		String Ra_ContactEmail = TestUtils.RandomEmailGenerator();
		ContactEmail.clear();
		ContactEmail.sendKeys(Ra_ContactEmail);
		AddressStreet.clear();
		AddressStreet.sendKeys(TestUtils.RandomStreet());
		AddressSuite.clear();
		AddressSuite.sendKeys(prop.getProperty("Suite"));
		AddressCity.clear();
		AddressCity.sendKeys(TestUtils.RandomCity());
		AddressZipcode.clear();
		AddressZipcode.sendKeys(TestUtils.RandomZipcode());
		/*
		if (Flow1ChkBox.isSelected()) {
			Flow1ChkBox.click();
		}
		Flow1ChkBox.click();
		if (Flow2ChkBox.isSelected()) {
			Flow2ChkBox.click();
		}
		Flow2ChkBox.click();
		// Unchecking 3 4 AND 5
		Flow3ChkBox.click();
		Flow4ChkBox.click();
		Flow5ChkBox.click(); */
		SubmitBtn.click();
				// Listing Page
		String ActualMsg = succsesMsg.getText();
		System.out.println("Actual Message: " +ActualMsg);
		Assert.assertTrue(ActualMsg.contains(prop.getProperty("UpdateLenderMsg")));
		// search
		WebElement N_row = driver.findElement(By.xpath("//td[@class='bank-name']/a[normalize-space(text())='" + Ra_LendersName + "']/ancestor::tr"));
		WebElement N_ThreeDots = N_row.findElement(By.xpath(".//button[contains(@class,'btn-light')]"));
		N_ThreeDots.click(); 
		// Wait for dropdown to appear
		WebElement N_updateOption = wait.until(ExpectedConditions
		    .visibilityOfElementLocated(By.xpath("//div[contains(@class,'dropdown-menu') and contains(@class,'show')]//a[normalize-space()='Update']")));
		N_updateOption.click();
		Thread.sleep(1000);
		// Update page
		String Updated_LendersName = LendersName.getAttribute("value");
		System.out.println("Ramdom Lender Name: " +Ra_LendersName);
		System.out.println("Updated Lender Name: " +Updated_LendersName);
		Assert.assertEquals(Updated_LendersName, Ra_LendersName, "Updated Lenders Name is not matching");
		
		String Updated_Website = Website.getAttribute("value");
		System.out.println("Ramdom Lender website: " +Ra_website);
		System.out.println("Updated Lender website: " +Updated_Website);
		Assert.assertEquals(Updated_Website, Ra_website, "Updated website is not matching");
		
		System.out.println("File name: " + Logo.getText());
		
		String Updated_ContactName = ContactName.getAttribute("value");
		System.out.println("Ramdom Lender Contact Name: " +Ra_ContactName);
		System.out.println("Updated Lender Conact Name: " +Updated_ContactName);
		Assert.assertEquals(Updated_ContactName, Ra_LendersName, "Updated Lenders Contact Name is not matching");
		
		String Updated_ContactPhone = ContactPhone.getAttribute("value");
		System.out.println("Ramdom Lender Contact Phone: " +Ra_ContactPhone);
		System.out.println("Updated Lender Contact Phone: " +Updated_ContactPhone);
		Assert.assertEquals(Updated_ContactPhone, Ra_ContactPhone, "Updated Lenders Contact Phone is not matching");
		
		String Updated_ContactEmail = ContactEmail.getAttribute("value");
		System.out.println("Ramdom Lender Contact Email: " +Ra_ContactEmail);
		System.out.println("Updated Lender Contact Email: " +Updated_ContactEmail);
		Assert.assertEquals(Updated_ContactPhone, Ra_ContactEmail, "Updated Lenders Contact Email is not matching");
	}
}
