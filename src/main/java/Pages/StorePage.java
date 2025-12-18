package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public class StorePage {
    private WebDriver driver;
    public By storeTitle = By.cssSelector("#main > div > header > h1");
    public By viewCartLink = By.linkText("View cart");
    public StorePage(WebDriver driver){
        this.driver = driver;
    }
    public String theHeader(){
        return driver.findElement(storeTitle).getText();
    }

    public String clickAddToCart(){
        List<WebElement> addButtons = driver.findElements(By.linkText("ADD TO CART"));
        addButtons.getFirst().click();
        WebDriverWait wait  = new WebDriverWait(driver, Duration.ofSeconds(8));
        wait.until(ExpectedConditions.visibilityOfElementLocated(viewCartLink));
        return driver.findElement(viewCartLink).getText();
    }
    public AddToCartPage clickViewCart(){
        driver.findElement(viewCartLink).click();
        return new AddToCartPage(driver);
    }
    public CheckoutPage hoverToBagIcon(){
        WebElement checkoutLink = driver.findElement(By.cssSelector("#ast-site-header-cart > div.ast-site-header-cart-li > a > div > span"));
        Actions actions =new Actions(driver);
        actions.moveToElement(checkoutLink).perform();
        return new CheckoutPage(driver);
    }

    // Category DropDown

    public Select findElement(){
        driver.findElement(By.id("product_cat")).click();
        return new Select(driver.findElement(By.id("product_cat")));
    }
    public void selectFromDropDown(String option){
        findElement().selectByVisibleText(option);
    }
    public String getHeader(){
        String message = driver.findElement(By.cssSelector("div.ast-woocommerce-container h1")).getText();
        System.out.println(message);
        return message;
    }

    // Search test

    public String searchItem(){
        WebElement search = driver.findElement(By.id("woocommerce-product-search-field-0"));
                search.sendKeys("Shoes" + Keys.ENTER);
        String message = driver.findElement(By.cssSelector("div.ast-woocommerce-container h1")).getText();
        System.out.print(message);
        return message;
    }

    // Price range

    public void setRange(){
        double slider = driver.findElement(By.className("ui-slider-range")).getSize().getWidth();
        System.out.print(slider);

        WebElement leftPointer = driver.findElements(By.cssSelector(".ui-slider-handle")).getFirst();
        WebElement rightPointer = driver.findElements(By.cssSelector(".ui-slider-handle")).get(1);
        Actions action = new Actions(driver);

        action.dragAndDropBy(leftPointer, 50, 0).perform();
        action.dragAndDropBy(rightPointer, -100, 0).perform();

        driver.findElement(By.cssSelector("div.price_slider_amount button")).click();
    }

    public ProductDetailPage clickProduct(){
        driver.findElement(By.linkText("Anchor Bracelet")).click();
        return new ProductDetailPage(driver);
    }

}
