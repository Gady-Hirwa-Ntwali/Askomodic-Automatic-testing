package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailPage {
    WebDriver driver;
    public ProductDetailPage(WebDriver driver){
        this.driver = driver;
    }
    public String productHeader(){
        String productHeader = driver.findElement(By.className("product_title")).getText();
        System.out.println(productHeader);
        return productHeader;
    }

    // review a product
    public void clickReview(){
        driver.findElement(By.linkText("Reviews (0)")).click();
    }
    // review header text
    public String getReviewHeader(){
        String reviewHeader = driver.findElement(By.className("woocommerce-Reviews-title")).getText();
        System.out.print(reviewHeader);
        return reviewHeader;
    }

    public void giveStars(){
        driver.findElement(By.linkText("1")).click();
        driver.findElement(By.linkText("2")).click();
        driver.findElement(By.linkText("3")).click();

    }
    public void fillReviewForm(String comment, String name, String email){
        driver.findElement(By.id("comment")).sendKeys(comment);
        driver.findElement(By.id("author")).sendKeys(name);
        driver.findElement(By.id("email")).sendKeys(email);
        driver.findElement(By.id("submit")).click();
    }
}
