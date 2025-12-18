package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage {
    WebDriver driver;
    public DashboardPage(WebDriver driver){
        this.driver = driver;
    }
    public String welcomingMessageAccount(){
        String message = driver.findElement(By.cssSelector("div.woocommerce-MyAccount-content p")).getText();
        System.out.println(message);
        return message;
    }

    public String welcomingMessageLogin(){
        String message = driver.findElement(By.cssSelector("div.woocommerce-MyAccount-content p")).getText();
        System.out.println(message);
        return message;
    }

    // logout

    public String clickLogout(){
        driver.findElement(By.linkText("Logout")).click();
        String message = driver.findElement(By.cssSelector("div.wp-block-cover__inner-container h1")).getText();
        System.out.print(message);
        return message;
    }
}
