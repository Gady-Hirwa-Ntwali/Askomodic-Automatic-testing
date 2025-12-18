package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountPage {
    WebDriver driver;
    public AccountPage(WebDriver driver){
        this.driver = driver;
    }
    public String AccountHeader(){
        return driver.findElement(By.className("has-text-align-center")).getText();
    }

    // Create account test

    public DashboardPage sendAccountCridentials(String Email, String Password, String UserName){
        driver.findElement(By.id("reg_username")).sendKeys(UserName);
        driver.findElement(By.id("reg_email")).sendKeys(Email);
        driver.findElement(By.id("reg_password")).sendKeys(Password);
        driver.findElement(By.name("register")).click();
        return new DashboardPage(driver);
    }

    // login
    public DashboardPage sendLoginCridentials(String Username, String Password){
        driver.findElement(By.id("username")).sendKeys(Username);
        driver.findElement(By.id("password")).sendKeys(Password);
        driver.findElement(By.name("login")).click();
        return new DashboardPage(driver);
    }

    //forgot password
    public void clickLostPassword(String email){
        driver.findElement(By.linkText("Lost your password?")).click();
        driver.findElement(By.id("user_login")).sendKeys(email);
        driver.findElement(By.className("woocommerce-Button")).click();
    }
}
