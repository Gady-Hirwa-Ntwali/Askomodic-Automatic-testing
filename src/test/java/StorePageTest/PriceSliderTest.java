package StorePageTest;

import ExecuteTest.ExecuteTest;
import org.testng.annotations.Test;

public class PriceSliderTest extends ExecuteTest {
    @Test
    public void testPriceSlider(){
        var store = homePage.clickShopNow();
        store.setRange();
    }
}
