package AccountManagementTest;

import ExecuteTest.ExecuteTest;
import org.testng.annotations.Test;

public class LostPassword extends ExecuteTest {

    @Test
    public void testLostPassword(){
        var account = homePage.clickAccount();
        account.clickLostPassword("example.email.com");
    }
}
