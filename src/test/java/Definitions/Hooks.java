package Definitions;

import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Hooks {

    public static WebDriver driver;

    @Before
    public static void setUp(){
        //navegador Chrome
        System.setProperty("webdriver.chrome.driver","src/test/resources/driver/chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();

       // System.setProperty("webdriver.gecko.driver","src/test/resources/driver/geckodriver.exe");

        //driver = new FirefoxDriver();
        //driver.manage().window().maximize();

    }
}
