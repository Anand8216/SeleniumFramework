package pages;
import abstractComponent.AbstractComponent;
import org.openqa.selenium.*;

import java.util.List;

public class PracticePage extends AbstractComponent {

    WebDriver driver;

    By autoComplete =
            By.id("autocomplete");

    By dropdown =
            By.id("dropdown-class-example");

    By mouseHover =
            By.id("mousehover");

    By nav= By.xpath("//header/div/a");
    By navLink=By.xpath("//header/div");
    By checkBoxes=  By.xpath(
            "//div[contains(@id,'checkbox-example')]//input[contains(@type,'checkbox')]"
    );

    By openWindow= By.id("openwindow");

    By radio_btn=By.id("radio-btn-example");
    By alert=By.id("name");

    By confrm_btn=By.id("confirmbtn");

    public PracticePage(WebDriver driver) {
        super(driver);

        this.driver = driver;
    }

    public WebElement getMouseHover() {

        return driver.findElement(mouseHover);
    }

    public WebElement getDropdown() {

        return driver.findElement(dropdown);
    }

    public List<WebElement> getTheHeader(){
        return driver.findElements(nav);
    }

    public List<WebElement> getTheHeader1(){
        return driver.findElements(navLink);
    }

    public List<WebElement> checkboxes(){
        return driver.findElements(checkBoxes);
    }

    public WebElement newWindow(){
        waitForElement(openWindow);
        return driver.findElement(openWindow);

    }
    public List<WebElement> Radio_Option(){
        return driver
                .findElements(radio_btn);
    }

    public WebElement alertConf(){
        waitForElement(alert);
        return driver.findElement(alert);
    }

    public WebElement confirm(){
        waitForElement(confrm_btn);
        return driver.findElement(confrm_btn);
    }
}
