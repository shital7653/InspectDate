package loginModuleTest;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.TestBase;
import loginModule.LoginPage;

public class LoginPageTest extends TestBase {
	LoginPage loginpage ;
	
	
	public LoginPageTest() {
		super();
	}
	
	@BeforeClass
	public void setup() {
		super.initialization();
		loginpage = new LoginPage();
	}
	
	@Test
	public void Verify_login_functionality() throws InterruptedException {
		loginpage.Login_verify();
	}
}
