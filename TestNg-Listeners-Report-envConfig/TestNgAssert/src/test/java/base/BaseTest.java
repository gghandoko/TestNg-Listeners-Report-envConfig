package base;

//import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.util.Properties;

public class BaseTest {
    protected WebDriver driver;
    private static final Logger log = LogManager.getLogger(BaseTest.class);
    protected static Properties config;
    @BeforeSuite(alwaysRun = true)
    public void loadConfig(){
        String env = System.getProperty("env");
        env = ( env == null || env.isEmpty()) ? "staging": env;
        config = ConfigReader.loadProperties(env);
        log.info("Loaded config env : {}", env);

    }

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        String driverPath = "/src/test/java/drivers/chromedriver";
        System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + driverPath);
        System.out.println("=== Setup dijalankan ===");

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com");
        System.out.println("=== Browser terbuka ===");

    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        if (driver != null) {

            driver.quit();

        }
    }
}
