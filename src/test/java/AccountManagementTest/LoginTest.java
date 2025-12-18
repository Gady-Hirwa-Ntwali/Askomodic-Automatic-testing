package AccountManagementTest;

import ExecuteTest.ExecuteTest;
import Pages.DashboardPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class LoginTest extends ExecuteTest {
    @Test
    public void testLogin(){
        var account = homePage.clickAccount();
        String Username = "Nasty c";
        String Password = "Wht123";
        DashboardPage message =  account.sendLoginCridentials(Username, Password);
        assertEquals(message.welcomingMessageLogin(), "Hello Nasty c (not Nasty c? Log out)", "login fail");
    }

}
