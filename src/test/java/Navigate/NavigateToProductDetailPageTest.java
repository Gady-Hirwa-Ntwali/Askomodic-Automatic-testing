package Navigate;

import ExecuteTest.ExecuteTest;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

@Test
public class NavigateToProductDetailPageTest extends ExecuteTest {
    public void testProductDetail(){
        var store = homePage.clickShopNow();
        var detailPage= store.clickProduct();
        assertEquals(detailPage.productHeader(), "Anchor Bracelet", "wrong message");
    }
}
