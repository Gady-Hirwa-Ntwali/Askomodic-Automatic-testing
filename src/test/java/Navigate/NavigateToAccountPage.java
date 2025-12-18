package Navigate;

import ExecuteTest.ExecuteTest;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class NavigateToAccountPage extends ExecuteTest {
    @Test
    public void testAccountLink(){
        var account = homePage.clickAccount();
        assertEquals(account.AccountHeader(), "Account", "Wrong text");
    }

}
