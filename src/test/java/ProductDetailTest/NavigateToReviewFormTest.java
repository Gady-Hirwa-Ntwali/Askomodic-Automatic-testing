package ProductDetailTest;

import ExecuteTest.ExecuteTest;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class NavigateToReviewFormTest extends ExecuteTest {
    @Test
    public void testReviewNavigation(){
        var store = homePage.clickShopNow();
        var pDescription = store.clickProduct();
        pDescription.clickReview();
        assertEquals(pDescription.getReviewHeader(), "Reviews", "wrong header");

    }
}
