package vijaypractice;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Base.Baseclass;
import Pages.LoginPage;




public class Loginvijay extends Baseclass {

    @Test
    public void loginTest() {

        LoginPage lp = new LoginPage(driver);

        lp.EnterUsername("vijay");
        lp.EnterPassword("8610273967");
        lp.clickLoginbtn();
    }
}
