package ProductDetailTest;

import ExecuteTest.ExecuteTest;
import org.testng.annotations.Test;

public class ProductReviewFormTest extends ExecuteTest {
    @Test
    public void testReviewForm(){
        var store = homePage.clickShopNow();
        var pDescription = store.clickProduct();
        pDescription.clickReview();
        pDescription.giveStars();
        pDescription.fillReviewForm("the product is fine", "Nasty c", "example@gmai.com");
    }
}
