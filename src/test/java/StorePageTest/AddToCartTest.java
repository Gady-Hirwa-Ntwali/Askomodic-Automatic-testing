package StorePageTest;

import ExecuteTest.ExecuteTest;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class AddToCartTest extends ExecuteTest {
    @Test
    public void testAddProduct(){
        var store = homePage.clickShopNow();
        assertEquals(store.clickAddToCart(),"View cart", "product is not added to cart");
        var addToCart = store.clickViewCart();
        assertEquals(addToCart.getProductName(), "Anchor Bracelet", "product is not added");
    }

}
