package Checkout;

import ExecuteTest.ExecuteTest;
import org.testng.annotations.Test;

public class CheckoutFormTest extends ExecuteTest {

    @Test
    public void testCheckoutForm(){
        var store = homePage.clickShopNow();
        store.clickAddToCart();
        var hovering = store.hoverToBagIcon();
        hovering.clickCheckout();
        hovering.fillOrderForm("Original", "Zone", "Kigal", "00000", "kigali", "example@gamil.com");
        hovering.placeOrder();

    }
}
