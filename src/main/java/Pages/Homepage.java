package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v140.fedcm.model.AccountUrlType;
import org.openqa.selenium.interactions.Actions;

import javax.swing.*;
import java.util.List;

public class Homepage {
    public WebDriver driver;
    public Homepage(WebDriver driver){
        this.driver = driver;
    }

    public void linktext(String textLink){
        //driver.findElement(By.cssSelector(textLink)).click();
        List<WebElement> links = driver.findElements(By.linkText(textLink));
        links.getFirst().click();
    }

    public StorePage clickShopNow(){
        linktext("SHOP NOW");
        return new StorePage(driver);
    }
    public AccountPage clickAccount(){
        driver.findElement(By.linkText("Account")).click();
        return new AccountPage(driver);
    }
}
