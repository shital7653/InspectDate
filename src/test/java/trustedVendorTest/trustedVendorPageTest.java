package trustedVendorTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import trustedVendor.trustedVendorPage;
import loginModule.LoginPage;
import utils.TestUtils;

public class trustedVendorPageTest extends LoginPage {
	
	trustedVendorPage TV;
	LoginPage loginpage;
	
	
	public trustedVendorPageTest(){
		super();
	}
	
	@BeforeClass
	public void setup() throws InterruptedException {
		super.initialization();
		TV = new trustedVendorPage();
		loginpage = new LoginPage();
		loginpage.Login_verify();		
	}
	
	@Test 
	public void Verify_addTrusVendor() throws InterruptedException {
		TV.addTrusVendor();	
		
	}

}
