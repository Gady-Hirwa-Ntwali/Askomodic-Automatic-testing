package AccountManagementTest;

import ExecuteTest.ExecuteTest;
import Pages.DashboardPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class CreateAccountTest extends ExecuteTest {

    @Test
    public void testCreateAccount(){
        var account = homePage.clickAccount();
        String Username = "theGame";
        String Email = "google@gmail.com";
        String Password = "Wht098";
       DashboardPage message =  account.sendAccountCridentials(Email, Password, Username);

       assertEquals(message.welcomingMessageAccount(), "Hello theGame (not theGame? Log out)", "wrong message");

    }
}
