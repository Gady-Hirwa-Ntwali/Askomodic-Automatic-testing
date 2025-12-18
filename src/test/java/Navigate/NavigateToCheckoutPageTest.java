package Navigate;

import ExecuteTest.ExecuteTest;
import org.testng.annotations.Test;

public class NavigateToCheckoutPageTest extends ExecuteTest {
    @Test
    public void navigateToCheckoutPage(){
        var store = homePage.clickShopNow();
        store.clickAddToCart();
        var checkout = store.hoverToBagIcon();
        checkout.clickCheckout();

    }
}
