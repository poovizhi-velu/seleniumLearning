import org.example.BrowserInitialization;
import org.example.commonActions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class BrowserInteractionAdvanced {


    @Test
    public void practiceFrame() {
        BrowserInitialization.browserInitialization("https://demoqa.com/frames");
        WebElement frame1=BrowserInitialization.getElement("CSSSELECTOR","#frame1");
        WebElement frame2=BrowserInitialization.getElement("CSSSELECTOR","#frame2");
        BrowserInitialization.driver.switchTo().frame(frame1);
        System.out.println("Switched to the frame");
        WebElement ele=BrowserInitialization.getElement("XPATH","//h1[@id='sampleHeading']");
        System.out.println(ele.getText());
        System.out.println("switch back on the frame");
        BrowserInitialization.driver.switchTo().defaultContent();
        System.out.println("Switched to default content");
        BrowserInitialization.driver.switchTo().frame(frame2);
        System.out.println("Switched to frame2");
        WebElement ele1=BrowserInitialization.getElement("XPATH","//h1[@id='sampleHeading']");
        System.out.println(ele1.getText());
        System.out.println("Switch back");
        BrowserInitialization.driver.switchTo().defaultContent();
        System.out.println("Switched back to main content");
        WebElement heading = BrowserInitialization.getElement("XPATH", "//h1[text()='Frames']");
        System.out.println("final element"+heading.getText());
    }

    @Test
    public void practiceNestedFrame() {
        BrowserInitialization.browserInitialization("https://demoqa.com/nestedframes");
        WebElement iframeElement = BrowserInitialization.getElement("XPATH","//iframe[@id='frame1']");
        //BrowserInitialization.driver.switchTo().frame("frame1"); -- switching to frame by id
        BrowserInitialization.driver.switchTo().frame(iframeElement); // switching to frame by web element
        System.out.println("Switched to the frame");
        WebElement ele=BrowserInitialization.getElement("TAGNAME","body"); // accessing element inside a frame
        System.out.println(ele.getText());
        System.out.println("switching to second frame");
        WebElement frame2=BrowserInitialization.getElement("TAGNAME","iframe"); // accessing child frame
        BrowserInitialization.driver.switchTo().frame(frame2);
        System.out.println("Switched to frame2");
        WebElement ele1=BrowserInitialization.getElement("XPATH","//p[text()='Child Iframe']");
        System.out.println(ele1.getText());
        System.out.println("Switch back");
        BrowserInitialization.driver.switchTo().parentFrame(); // switching to parent frame
        System.out.println(ele.getText());
        BrowserInitialization.driver.switchTo().defaultContent(); // switching to default screen
        System.out.println("Switched back to main content");
        WebElement heading = BrowserInitialization.getElement("XPATH", "//h1[text()='Nested Frames']");
        System.out.println("final element "+heading.getText());
    }

    @Test
    public void practiceAction() throws InterruptedException {
        System.out.println("Inside action class");
        BrowserInitialization.browserInitialization("https://demoqa.com/tool-tips");
        WebElement hoverEle=BrowserInitialization.getElement("XPATH","//button[text()='Hover me to see']");

        // Mouse Hover and get the text of the hovered element
        Actions action= new Actions(BrowserInitialization.driver);
        action.moveToElement(hoverEle).perform();
        WebDriverWait wait =new WebDriverWait(BrowserInitialization.driver, Duration.ofSeconds(10));
        WebElement tooltip = wait.until(
                ExpectedConditions.visibilityOfElementLocated(BrowserInitialization.locator("CSSSELECTOR",".tooltip-inner"))
        ); // to get the class of the hovered element press cmd+shift+c and click on the hovered text you will get to see the html part
        System.out.println("hove ele is "+tooltip.getText());


        commonActions.click(BrowserInitialization.getElement("XPATH","//div[@class='element-list collapse show']//li[@id='item-7']"));
        System.out.println("Moved to menu element");
        Thread.sleep(5000);
        //moving to element
        WebElement ele = BrowserInitialization.getElement("XPATH","//a[text()='Main Item 2']");
        WebElement eleMenu1= BrowserInitialization.getElement("XPATH","//a[text()='Sub Item']");

        action.moveToElement(ele).click(eleMenu1).perform();
        System.out.println("clicked on menu 1 item");
        //doing double click
        action.doubleClick(eleMenu1).perform();
        System.out.println("double clicked");

        //context click
        action.contextClick(eleMenu1).perform();
        System.out.println("context clicked");

    }

    @Test
    public void practiceDragDrop() throws InterruptedException {
        BrowserInitialization.browserInitialization("https://demoqa.com/droppable");
        WebElement srcEle=BrowserInitialization.getElement("XPATH","//div[@id='draggable']");
        WebElement targetEle=BrowserInitialization.getElement("XPATH","//div[@class='simple-drop-container']//div[@id='droppable']");
        Thread.sleep(5000);
        Actions action = new Actions(BrowserInitialization.driver);
        //drag and drop using action class
        action.dragAndDrop(srcEle,targetEle).perform();
        System.out.println("Dragged and dropped");

    }


}
