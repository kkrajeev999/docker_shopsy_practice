package baseclass;


import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class BaseClassTest {

    public WebDriver driver;



    @BeforeMethod
    public void setUp() throws MalformedURLException {

        ChromeOptions options  = new ChromeOptions();
        driver = new RemoteWebDriver(new URL("http://localhost:4444"),options);


        // Initialize Chrome Browser
        //driver = new ChromeDriver();

        // Optional
        driver.manage().window().maximize();
        driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(30));
        // Open URL
        //driver.get("https://www.google.com/");
        //driver.get("https://www.flipkart.com/");
        driver.get("https://www.shopsy.in/");
        String url1 = driver.getCurrentUrl();
        System.out.println(url1);
    }

    @AfterMethod
    public void tearDown() {

        // Close browser
        if(driver != null) {
            driver.quit();
        }
    }

    public String captureScreenshot(String testName) throws IOException {

        TakesScreenshot ts = (TakesScreenshot) driver;

        File source = ts.getScreenshotAs(OutputType.FILE);

        String destination =
                System.getProperty("user.dir") + "\\Screenshots\\" + testName + ".png";

        FileUtils.copyFile(source, new File(destination));

        return destination;
    }
}