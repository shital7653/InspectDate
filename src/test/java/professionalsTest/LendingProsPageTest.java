package professionalsTest;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import lenders.LendersPage;
import loginModule.LoginPage;
import professionals.LendingProsPage;
import utils.TestUtils;

public class LendingProsPageTest extends LoginPage {
	
	LendingProsPage LPro;
	LoginPage loginpage;
	
	public LendingProsPageTest() {
		super();
	}
	
	@BeforeClass
	public void setup() throws InterruptedException {
		super.initialization();
		LPro = new LendingProsPage();
		loginpage = new LoginPage();
		loginpage.Login_verify();
		//TestUtils.logindetails("qatest1.tntra+sa2@gmail.com", "Ab#123456");
	}
	
	@Test (enabled = false)
	public void Verify_addLendingPros() throws InterruptedException {
		LPro.addLendingPros();			
	}
	
	@Test
	public void Verify_registerLendingPro() {
		LPro.registerLendingPro();
	}

}
