package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PageFactoryExample {
    WebDriver driver;
    public PageFactoryExample(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//div[text()='Elements']")
    WebElement ele;

    @FindBy(xpath = "//span[text()='Text Box']/parent::li")
    WebElement textB;

    public void goToTextBoxPage() throws InterruptedException {
        ele.click();
        System.out.println("Clicked on ele");
        Thread.sleep(1000);
        textB.click();
        System.out.println("clicked on text box");

    }


}
