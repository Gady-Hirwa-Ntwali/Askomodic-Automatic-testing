package AccountManagementTest;

import ExecuteTest.ExecuteTest;
import Pages.DashboardPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class LogoutTest extends ExecuteTest {
    @Test
    public void testLogout(){
        var account = homePage.clickAccount();
        String Username = "Nasty c";
        String Password = "Wht123";
        DashboardPage message =  account.sendLoginCridentials(Username, Password);
        assertEquals(message.clickLogout(), "Account" , "logout failed");

    }
}
