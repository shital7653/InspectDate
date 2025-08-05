package lendersTest;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import lenders.LendersPage;
import loginModule.LoginPage;
import utils.TestUtils;

public class LendersPageTest extends LoginPage {
	
	LendersPage LP;
	LoginPage loginpage;
	
	
	public LendersPageTest(){
		super();
	}
	
	@BeforeClass
	public void setup() throws InterruptedException {
		super.initialization();
		LP = new LendersPage();
		loginpage = new LoginPage();
		loginpage.Login_verify();
		//TestUtils.logindetails("qatest1.tntra+sa2@gmail.com", "Ab#123456");
	}
	
	@Test  (enabled = false)
	public void Verify_addLender() throws InterruptedException {
		LP.addLender();	
		
	}
	
	@Test
	public void Verify_updateLender() throws InterruptedException {
		String newLendersName = "Megan Lender";
		LP.updateLender(newLendersName);
	}
	
	/*
	 @DataProvider
	    public Object[][] AddLenderData() {
	        return TestUtils.getTestData("Add Lenders");
	    }

	    @Test(dataProvider = "AddLenderData")
	    public void Verify_checkAddLender(String username, String website) throws InterruptedException {
	    	LP.checkAddLender(username, website);
	    }
	*/
	
	

}
