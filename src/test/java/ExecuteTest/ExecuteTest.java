package ExecuteTest;

import Pages.Homepage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class ExecuteTest {
    WebDriver driver;
    protected Homepage homePage;
    @BeforeClass
    public void websiteTest(){
        System.setProperty("webdriver.chrome.driver", "Resources/Chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://askomdch.com/");
        homePage = new Homepage(driver);
    }

    //@AfterClass
    //public void stop(){
        //driver.quit();
    //}

}
