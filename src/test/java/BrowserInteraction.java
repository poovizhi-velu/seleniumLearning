import org.example.BrowserInitialization;
import org.example.PageFactoryExample;
import org.example.commonActions;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class BrowserInteraction {


    public static void login() throws InterruptedException {
        WebElement userName= BrowserInitialization.getElement("CSSSelector","#user-name");
        WebElement pwd = BrowserInitialization.getElement("CSS","#password");
        WebElement loginBtn = BrowserInitialization.getElement("CSS","input[value='Login']");
        userName.click();
        userName.sendKeys("standard_user");
        System.out.println(pwd);
        pwd.click();
        pwd.sendKeys("secret_sauce");
        System.out.println(loginBtn);
        loginBtn.click();
    }


    @Test
    public void browserOpen() throws InterruptedException {
        BrowserInitialization.browserInitialization("https://www.saucedemo.com/");
        login();
    }


    @Test
    public void practiceRadio() {
        BrowserInitialization.browserInitialization("https://demoqa.com/radio-button");
        WebElement rad=BrowserInitialization.getElement("XPATH","//label[@for='impressiveRadio']");
        if (rad.isDisplayed())
        {
            System.out.println("Radio button is displayed");
            if (rad.isEnabled())
            {
                System.out.println("Radio button is enabled");
                rad.click();
                System.out.println("clicked on radio button");
                if (rad.isSelected())
                {
                    System.out.println("Impressive is selected");
                }
            }
        }else {
            System.out.println("Button is not displayed"+rad);
        }
    }

    @Test
    public void practiceAlert() throws InterruptedException {
        BrowserInitialization.browserInitialization("https://demoqa.com/alerts");
        WebElement alertSingle = BrowserInitialization.getElement("XPATH", "//button[@id='alertButton']");
        WebElement alertMulti = BrowserInitialization.getElement("XPATH", "//button[@id='confirmButton']");
        WebElement alertSendVal = BrowserInitialization.getElement("XPATH", "//button[@id='promtButton']");

        alertSingle.click();
        System.out.println("alert appeared");
        Thread.sleep(5000);
        Alert alert1=BrowserInitialization.driver.switchTo().alert();
        alert1.accept();

        System.out.println("alert accepted");
        Thread.sleep(5000);

        commonActions.click(alertMulti);
        System.out.println("two option got came");
        Thread.sleep(5000);
        Alert alert2=BrowserInitialization.driver.switchTo().alert();
        alert2.dismiss();
        System.out.println("alert dismissed");
        Thread.sleep(5000);

        commonActions.click(alertSendVal);
        System.out.println("sending vall");
        Thread.sleep(5000);
        Alert alert3=BrowserInitialization.driver.switchTo().alert();
        System.out.println(alert3.getText());
        alert3.sendKeys("poo");
        Thread.sleep(2000);
        alert3.accept();
        System.out.println("all done");

    }

    @Test
    public void practiceWindow()  {
        BrowserInitialization.browserInitialization("https://demoqa.com/browser-windows");
        WebElement tabBtn = BrowserInitialization.getElement("CSSSelector", "#tabButton");
        WebElement windBtn = BrowserInitialization.getElement("CSSSelector", "#windowButton");
        WebElement winWithMsg = BrowserInitialization.getElement("CSSSelector", "#messageWindowButton");

        String mainHandle=BrowserInitialization.driver.getWindowHandle();
        System.out.println("Main handle message is "+mainHandle);
        commonActions.click(winWithMsg);
        System.out.println("clicked on window with message");
        Set<String> handle=BrowserInitialization.driver.getWindowHandles();
        for (String hand:handle)
        {
            if (!hand.equals(mainHandle))
            {
                BrowserInitialization.driver.switchTo().window(hand);
                System.out.println("switched to the new window");
                BrowserInitialization.driver.close();
            }
        }

        System.out.println("going to switch back");
        ArrayList<String> tabs=new ArrayList<>(BrowserInitialization.driver.getWindowHandles());
        BrowserInitialization.driver.switchTo().window(tabs.get(0));
        System.out.println("switched back");

        commonActions.click(windBtn);
        System.out.println("Clicked on second window");
        Set<String> handle1=BrowserInitialization.driver.getWindowHandles();
        for (String hand:handle1)
        {
            if (!hand.equals(mainHandle))
            {
                BrowserInitialization.driver.switchTo().window(hand);
                System.out.println("switched to the new window");
                System.out.println(BrowserInitialization.driver.getTitle());
                BrowserInitialization.driver.close();
            }
        }

        System.out.println("now in current window");
        BrowserInitialization.driver.switchTo().window(mainHandle);
        System.out.println("handle is "+BrowserInitialization.driver.getTitle());

        //opening new window
        BrowserInitialization.driver.switchTo().newWindow(WindowType.WINDOW);
        System.out.println("New window");
        BrowserInitialization.driver.get("https://www.google.com");
        System.out.println("New google");
        BrowserInitialization.driver.switchTo().newWindow(WindowType.TAB);
        BrowserInitialization.driver.navigate().to("https://demoqa.com/");
        BrowserInitialization.driver.close();
        // Switch to previous window (google)
        Set<String> allHandles1 = BrowserInitialization.driver.getWindowHandles();
        for (String handle2 : allHandles1) {
            if (!handle2.equals(mainHandle)) {
                BrowserInitialization.driver.switchTo().window(handle2);
                break;
            }
        }
        BrowserInitialization.driver.close();
        System.out.println("New window opened closed");

        BrowserInitialization.driver.switchTo().window(mainHandle);
        System.out.println("Switched to main window");
        commonActions.click(tabBtn);

        BrowserInitialization.driver.quit();
        System.out.println("All the tabs are closed at once");

    }



    @Test
    public void practiceSelect()
    {
        BrowserInitialization.browserInitialization("https://demoqa.com/select-menu");
        WebElement selectEle= BrowserInitialization.getElement("ID","oldSelectMenu");
        WebElement selectMultiEle = BrowserInitialization.getElement("name","cars");

        Select select = new Select(selectEle);
        select.selectByIndex(2);
        System.out.println("Selected is ");//getAllSelectedOptions()-> returns list of Web element
        select.getAllSelectedOptions().stream().forEach(one -> System.out.println(one.getText()));
        select.selectByValue("red"); // give the value parameter value not the text of that option tag<option value='red'>Red</option>
        System.out.println("Selected is ");
        select.getAllSelectedOptions().stream().forEach(one -> System.out.println(one.getText()));
        select.selectByVisibleText("Blue");// give the text of that option tag value <option>Blue</option>
        System.out.println("Selected is ");
        select.getAllSelectedOptions().stream().forEach(one -> System.out.println(one.getText()));


        System.out.println("Multi select");
        Select selectMulti = new Select(selectMultiEle);
        //check the element is multi select
        if (selectMulti.isMultiple())
        {
            selectMulti.selectByIndex(1);
            selectMulti.selectByValue("opel");
            selectMulti.selectByVisibleText("Audi");
        }

        WebElement oneEle=selectMulti.getFirstSelectedOption();
        System.out.println("One "+oneEle.getText());

        List<WebElement> mul=selectMulti.getAllSelectedOptions();
        System.out.println("Multi ");
        mul.stream().forEach(one -> System.out.println(one.getText()));

        //select.deselectByIndex(1);
        //select.deselectByValue("red");  // deselect will work only for multi select options
        selectMulti.deselectAll();
        System.out.println("Deselected the multi select");

    }

    @Test
    public void tryingPageFactory() throws InterruptedException {
        //System.setProperty("webdriver.chrome.driver", "/Users/poovizhi/Downloads/chromedriver-mac-arm64/chromedriver");
        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/automation-practice-form");
        PageFactoryExample example=new PageFactoryExample(driver);
        example.goToTextBoxPage();
    }


}
