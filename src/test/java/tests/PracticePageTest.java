package tests;

import com.anand.BaseTest;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.Alert;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import pages.PracticePage;
import utils.JavaScriptUtils;

import java.time.Duration;
import java.util.List;

public class PracticePageTest
        extends BaseTest {
  ExtentTest test;

    @Test
    public void verifyDropdown() throws InterruptedException {


        PracticePage page =
                new PracticePage(driver);

        test = extent.createTest("Verify Dropdown");

        test.info("Dropdown test started");
        Select select =
                new Select(page.getDropdown());

        List<WebElement> options = select.getOptions();

        for (int i = 0; i < options.size(); i++) {

            select.selectByIndex(i);

            System.out.println(
                    "Selected: "
                            + select.getFirstSelectedOption().getText());

            Thread.sleep(1000);
        }
        test.pass("Dropdown test passed");
        //select.selectByVisibleText("Option1");
    }

    @Test
    public void getAllHeader() throws InterruptedException {

        PracticePage page =
                new PracticePage(driver);
        test = extent.createTest("Getting all header");

        test.info("Getting header one by one..");
        List<WebElement> arr= page.getTheHeader();
        Actions a= new Actions(driver);
        for(WebElement i:arr){
            System.out.println(i.getText());
            Thread.sleep(1000);

            a.moveToElement(i)
                    .keyDown(Keys.CONTROL)
                    .click()
                    .build()
                    .perform();
        }
        a.release().perform();
        test.pass("Header fetched completely..");
    }

//    @Test
//    public void getAllHeader1() throws InterruptedException {
//
//        PracticePage page =
//                new PracticePage(driver);
//        test = extent.createTest("Header text..");
//
//        test.info("Header Text titles..");
//        List<WebElement> arr= page.getTheHeader1();
//
//        for(WebElement i:arr){
//            System.out.println(i.getText());
//            Thread.sleep(1000);
//        }
//
//        test.pass("Header Text title test passed");
//    }

//    @Test
//    public void radioOption() {
//        PracticePage page =
//                new PracticePage(driver);
//        test = extent.createTest("Radio Otion:");
//        WebDriverWait w=new WebDriverWait(
//                driver, Duration.ofSeconds(5)
//        );
//
//        test.info("Getting radio name started");
//        List<WebElement> rad = page.Radio_Option();
//
//
//        for (WebElement r : rad) {
//            w.until(ExpectedConditions.visibilityOf(r));
//            System.out.println(r.getText());
//        }
//
//        test.pass("Radio name fetched successfuly");
//    }

//    @Test
//    public void checkBoxes() throws InterruptedException {
//        PracticePage page =
//                new PracticePage(driver);
//        test = extent.createTest("Checkboxes Test case : ");
//
//        test.info("checkboxes test started");
//        List<WebElement> chek =page.checkboxes();
//        for (WebElement opt : chek) {
//
//            System.out.println(
//                    "Checkbox clicked: "
//                            + opt.getAttribute("value"));
//
//            opt.click();
//
//            Thread.sleep(1000);
//        }
//        test.pass("checkboxes test passed");
//
//    }

//    @Test
//    public void openWindow(){
//        test = extent.createTest("open window ..");
//
//        test.info("Open window  test started");
//        PracticePage page =
//                new PracticePage(driver);
//        WebDriverWait w=new WebDriverWait(
//                driver, Duration.ofSeconds(5)
//        );
//        WebElement wb=page.newWindow();
//        w.until(ExpectedConditions.visibilityOf(wb));
//        wb.click();
//        test.pass("Open window test passed");
//    }

    @Test
    public void AlertHandle(){
        PracticePage page =
                new PracticePage(driver);
        test = extent.createTest("Alert window :");

        test.info("Alert window test started");
        WebElement alrt=page.alertConf();

        JavaScriptUtils.enterText(driver, alrt, "Anand");
        page.confirm().click();
        Alert alert =
                driver.switchTo().alert();
        System.out.println(alert.getText());
        alert.accept();
        test.pass("Alert test passed");

    }
}
