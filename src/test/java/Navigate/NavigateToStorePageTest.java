package Navigate;

import ExecuteTest.ExecuteTest;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class NavigateToStorePageTest extends ExecuteTest {

    @Test
    public void testStorePageNavigation(){
        var store = homePage.clickShopNow();
        assertEquals(store.theHeader(), "Store", "Wrong header");
    }
}
