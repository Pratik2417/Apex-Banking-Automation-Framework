package com.banking.framework.base;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.io.FileInputStream;
import java.util.Properties;
import java.time.Duration;
import org.testng.annotations.*;

public class BaseTest {
    protected WebDriver driver;
    protected Properties prop;
    
    @BeforeMethod
    public void setUp() {
        try {
            prop = new Properties();
            FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
            prop.load(fis);
        } catch(Exception e) { e.printStackTrace(); }
        
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage.timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(prop.getProperty("baseUrl"));
    }
    @AfterMethod
    public void tearDown() { if(driver != null) { driver.quit(); } }
}
