package StorePageTest;

import ExecuteTest.ExecuteTest;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class CategoryFilterTest extends ExecuteTest {
    @Test
    public void testDropDown(){
        var store = homePage.clickShopNow();
        store.selectFromDropDown("Men’s Shoes  (1)");
        assertEquals(store.getHeader(), "Men's Shoes", "Drop down is not working");
    }
}
