import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;

public class testBase {

    @Test
    public void loginTest() throws MalformedURLException {

        String username = "miteshkumar1089";
        String accessKey = "LT_bhuHKmLZcT8QC2qGy3kr1YOoEZCuc2p7cpuBmBqQgz4PI7A";

        String gridURL = "https://" + username + ":" + accessKey +
                "@hub.lambdatest.com/wd/hub";

        ChromeOptions browserOptions = new ChromeOptions();
        browserOptions.setPlatformName("Windows 11");
        browserOptions.setBrowserVersion("116.0");
        HashMap<String, Object> ltOptions = new HashMap<String, Object>();
        ltOptions.put("username", username);
        ltOptions.put("accessKey", accessKey);
        ltOptions.put("video", true);
        ltOptions.put("build", "LambdaAutomation");
        ltOptions.put("project", "CloudAutomation");
        ltOptions.put("selenium_version", "4.2.1");
        ltOptions.put("w3c", true);
        browserOptions.setCapability("LT:Options", ltOptions);

        WebDriver driver = new RemoteWebDriver(new URL(gridURL), browserOptions);

        driver.get("https://www.google.com");
        driver.findElement(By.name("q")).sendKeys("LambdaTest Selenium");
        driver.quit();
    }
}
