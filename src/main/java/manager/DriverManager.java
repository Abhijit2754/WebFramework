
package manager;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.safari.SafariOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class DriverManager {

    private static final Logger logger = LoggerFactory.getLogger(DriverManager.class);
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    public DriverManager() {
    }

    public WebDriver getDriver() {
        WebDriver driver = DRIVER.get();
        if (driver == null) {
            String driverName = System.getProperty("driverName", "CHROME").trim().toUpperCase(Locale.ROOT);
            logger.info("Creating {} driver on Thread: {}",driverName,Thread.currentThread().getId());
            driver = createDriver(driverName);
            DRIVER.set(driver);
        }
        return driver;
    }

    public WebDriver getCurrentDriver() {
        return DRIVER.get();
    }

    private WebDriver createDriver(String driverName) {
        WebDriver driver;
        switch (driverName) {
            case "CHROME":
                driver = createChromeDriver();
                break;
            case "EDGE":
                driver = createEdgeDriver();
                break;
            case "FIREFOX":
                driver = createFirefoxDriver();
                break;
            case "SAFARI":
                driver = createSafariDriver();
                break;
            case "ANDROID":
                driver = createLocalAndroidDriver();
                break;
            default:
                throw new IllegalArgumentException("Unknown browser you mentioned" + driverName);
        }
        return driver;
    }

    private WebDriver createChromeDriver() {
        logger.info("Launching Chrome browser");
        ChromeOptions options = new ChromeOptions();
//        options.addArguments("--start-maximized");
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--window-size=1920,1080");
        options.addArguments("--lang=en-US");
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("intl.accept_languages", "en-US,en");
        options.setExperimentalOption("prefs", prefs);
        return createBrowser(options, "CHROME");
    }

    private AndroidDriver createLocalAndroidDriver() {
        AndroidDriver androidDriver = null;
        try {
            DesiredCapabilities cap = new DesiredCapabilities();
            cap.setCapability("platformName", "platformName");
            cap.setCapability("platformVersion", "platformVersion");
            cap.setCapability("deviceName", "deviceName");
            cap.setCapability("udid", "udid");
            cap.setCapability("automationName", "automationName");
            cap.setCapability("appPackage", "appPackage");
            cap.setCapability("appActivity", "appActivity");
            cap.setCapability("noReset", true);
            //cap.setCapability("fullReset", true);
            cap.setCapability("clearSystemFiles", true);
            cap.setCapability("autoGrantPermissions", true);
            URL url = new URL("appiumURL");
            androidDriver = new AndroidDriver(url, cap);
            androidDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
            Map<String, Object> params = new HashMap<String, Object>() {
                {
                    this.put("appPackage", "appPackage"); // defaults to app under test if not provided
                    this.put("action", "grant"); // defaults to grant if not provided
                }
            };
            androidDriver.executeScript("mobile: changePermissions", params);
        } catch (Exception e) {
            logger.error(e.getLocalizedMessage());
        }
        return androidDriver;
    }

    private WebDriver createEdgeDriver() {
        logger.info("Launching Edge browser");
        EdgeOptions options = new EdgeOptions();
        options.addArguments("--ignore-certificate-errors");
        options.addArguments("--allow-insecure-localhost");
        options.setExperimentalOption("excludeSwitches",new String[]{"enable-automation"});
        return createBrowser(options, "EDGE");
    }

    private WebDriver createFirefoxDriver() {
        logger.info("Launching Firefox browser");
        FirefoxOptions options = new FirefoxOptions();
        return createBrowser(options, "FIREFOX");
    }

    private WebDriver createSafariDriver() {
        logger.info("Launching Safari browser");
        SafariOptions options = new SafariOptions();
        return createBrowser(options, "SAFARI");
    }

    private WebDriver createBrowser(MutableCapabilities options, String browserName) {
        WebDriver driver;
        String gridUrl = System.getProperty("gridUrl");
        try {
            if (gridUrl != null && !gridUrl.trim().isEmpty()) {
                logger.info("Connecting to Selenium Grid: {}", gridUrl);
                driver = new RemoteWebDriver(new URL(gridUrl),options);
            } else {
                logger.info("Starting local {} browser", browserName);
                switch (browserName) {
                    case "CHROME":
                        driver = new ChromeDriver((ChromeOptions) options);
                        break;
                    case "EDGE":
                        driver = new EdgeDriver((EdgeOptions) options);
                        break;
                    case "FIREFOX":
                        driver = new FirefoxDriver((FirefoxOptions) options);
                        break;
                    case "SAFARI":
                        driver = new SafariDriver((SafariOptions) options);
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown browser you mentioned" + browserName);
                }
            }
            driver.manage().window().maximize();
            return driver;
        } catch (MalformedURLException e) {
            throw new RuntimeException(
                    "Invalid Selenium Grid URL: " + gridUrl, e
            );
        }
    }

    public void quitDriver() {
        WebDriver driver = DRIVER.get();
        try {
            if (driver != null) {
                logger.info("Closing browser on Thread: {}",Thread.currentThread().getId());
                driver.quit();
                logger.info("Browser closed successfully");
            }

        } catch (Exception e) {
            logger.error("Error while closing browser", e);
        } finally {
            DRIVER.remove();
        }
    }
}