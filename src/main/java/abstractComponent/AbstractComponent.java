package abstractComponent;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AbstractComponent {

        WebDriver driver;

        public AbstractComponent(WebDriver driver) {

            this.driver = driver;
        }

        public void hover(WebElement ele) {

            Actions a = new Actions(driver);

            a.moveToElement(ele).perform();
        }

        public void waitForElement(By locator) {

            WebDriverWait wait =
                    new WebDriverWait(driver,
                            Duration.ofSeconds(5));

            wait.until(
                    ExpectedConditions
                            .visibilityOfElementLocated(locator));
        }
    }

