package base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.asserts.SoftAssert;

public class BaseTest {

    protected WebDriver driver;
    protected Properties properties;
  
    protected SoftAssert softAssert;

    // Load configuration file once before all tests
    @BeforeClass
    public void loadConfig() throws IOException {
        FileInputStream file = new FileInputStream(System.getProperty("user.dir") + "\\testdata\\config.properties");
        properties = new Properties();
        properties.load(file);
    }

    // Set up WebDriver and page objects before each test method
    @BeforeMethod
    public void setUp() {
        driver = new EdgeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        String url = properties.getProperty("appUrl");
        driver.get(url);
        System.out.println("Opened: " + url);

     
       
    }
    // Clean up after test
    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
