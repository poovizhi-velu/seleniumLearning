package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class BrowserInitialization {

    public static WebDriver driver;
    public static void browserInitialization(String url) {

        //System.setProperty("webdriver.chrome.driver", "/Users/poovizhi/Downloads/chromedriver-mac-arm64/chromedriver");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");
        options.addArguments("--disable-notifications");

        driver = new ChromeDriver(options);
        // Test Script -> Selenium Client Library -> HTTP Request -> Browser Driver -> Browser -> HTTP Response
        driver.get(url);
        driver.manage().window().maximize();

        String path = System.getProperty("user.dir");
        System.out.println("Current directory: " + path);

    }


    public static WebElement getElement(String element, String value)
    {
        return driver.findElement(locator(element,value));
    }

    public static By locator(String locator,String value)
    {
        switch (locator.toLowerCase()) {
            case "id":
                return By.id(value);
            case "name":
                return By.name(value);
            case "classname":
            case "class":
                return By.className(value);
            case "tagname":
            case "tag":
                return By.tagName(value);
            case "css":
            case "cssselector":
                return By.cssSelector(value);
            case "xpath":
                return By.xpath(value);
            case "linktext":
                return By.linkText(value);
            case "partiallinktext":
                return By.partialLinkText(value);
            default:
                throw new IllegalArgumentException("Invalid locator type: " + locator);

        }
    }



}