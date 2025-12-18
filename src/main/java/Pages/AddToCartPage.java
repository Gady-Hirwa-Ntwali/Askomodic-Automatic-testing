package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddToCartPage {
    WebDriver driver;
    public AddToCartPage(WebDriver driver){
        this.driver = driver;
    }

    public String getProductName(){
        return driver.findElement(By.linkText("Anchor Bracelet")).getText();
    }
}
