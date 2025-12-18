package StorePageTest;

import ExecuteTest.ExecuteTest;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class SearchTest extends ExecuteTest {
    @Test
    public void testSearch(){
        var store = homePage.clickShopNow();
        assertEquals(store.searchItem(), "Search results: “Shoes”", "search box failed");
    }
}
