import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;

public class testBaseParallel {

    @Parameters({"browserName", "osVersion", "browserVersion"})
    @Test
    public void loginTest(String browser, String OSver, String broVer) throws MalformedURLException {
        WebDriver driver= null;
        String username = "miteshkumar1089";
        String accessKey = "LT_bhuHKmLZcT8QC2qGy3kr1YOoEZCuc2p7cpuBmBqQgz4PI7A";

        String gridURL = "https://" + username + ":" + accessKey +
                "@hub.lambdatest.com/wd/hub";

        HashMap<String, Object> ltOptions = new HashMap<String, Object>();
        ltOptions.put("username", username);
        ltOptions.put("accessKey", accessKey);
        ltOptions.put("video", true);
        ltOptions.put("build", "LambdaAutomation");
        ltOptions.put("project", "CloudAutomation");
        ltOptions.put("selenium_version", "4.2.1");
        ltOptions.put("w3c", true);

        if(browser.equalsIgnoreCase("Chrome")){
            ChromeOptions browserOptions = new ChromeOptions();
            browserOptions.setPlatformName(OSver);
            browserOptions.setBrowserVersion(broVer);
            browserOptions.setCapability("LT:Options", ltOptions);

        driver = new RemoteWebDriver(new URL(gridURL), browserOptions);
        }

        if(browser.equalsIgnoreCase("Firefox")){
            FirefoxOptions browserOptions = new FirefoxOptions();
            browserOptions.setPlatformName(OSver);
            browserOptions.setBrowserVersion(broVer);
            browserOptions.setCapability("LT:Options", ltOptions);

            driver = new RemoteWebDriver(new URL(gridURL), browserOptions);
        }

        driver.get("https://www.google.com");
        driver.findElement(By.name("q")).sendKeys("LambdaTest Selenium");
        driver.quit();
    }
}
