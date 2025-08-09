package org.example;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class commonActions {

    public static void click(String type,String value)
    {
        WebElement element=BrowserInitialization.getElement(type,value);
        try
        {
            element.click();
            takeScreenshot(value);
        } catch (Exception e) {
            System.out.println("inside exception");
            JavascriptExecutor executor=(JavascriptExecutor) BrowserInitialization.driver;
            executor.executeScript("arguments[0].click();",element);
            takeScreenshot(value);
        }
    }

    public static void click(WebElement ele)
    {
        try
        {
            ele.click();
            takeScreenshot(ele.getText());
        } catch (Exception e) {
            System.out.println("inside exception");
            JavascriptExecutor executor=(JavascriptExecutor) BrowserInitialization.driver;
            executor.executeScript("arguments[0].click();",ele);
            takeScreenshot(ele.getText());
        }
    }

    public static void takeScreenshot(String fileName)
    {
        File src=  ((TakesScreenshot)BrowserInitialization.driver).getScreenshotAs(OutputType.FILE);
        File dest = new File("screenshots/"+fileName+".png");
        try
        {
            FileUtils.copyFile(src,dest);
        }catch (IOException e)
        {
            System.out.println(e);
        }
    }

    public static void captureElementScreenshot(WebElement element,String fileName)
    {
        File src=element.getScreenshotAs(OutputType.FILE);
        File dest = new File("screenshots/"+fileName+".png");
        try
        {
            FileUtils.copyFile(src,dest);
        }catch (Exception e)
        {
            System.out.println(e);
        }
    }

    public void implicitWait()
    {
        BrowserInitialization.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
    }

    public static WebElement explicitWait(WebElement element)
    {
        WebDriverWait wait = new WebDriverWait(BrowserInitialization.driver,Duration.ofSeconds(50));
        WebElement loginBtn=wait.until(
                ExpectedConditions.elementToBeClickable(element));
        return loginBtn;
    }

    public WebElement fluentWait(String locator,String value)
    {
        Wait<WebDriver> fluent=new FluentWait<>(BrowserInitialization.driver)
                .withTimeout(Duration.ofSeconds(50))
                .pollingEvery(Duration.ofSeconds(5))
                .ignoring(NoSuchElementException.class);
        WebElement element=fluent.until(s->BrowserInitialization.getElement(locator,value));
        //.withTimeout(Duration.ofSeconds(50)) --- maximum time to wait
        return element;
    }

}
