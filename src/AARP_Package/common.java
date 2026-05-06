package AARP_Package;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.List;
import java.util.concurrent.TimeUnit;
import static org.junit.Assert.assertTrue;
/**
 * Created by mpannu on 11/19/2015.
 */
public class common {
    //protected WebDriver driver = Basic.driver; //Basic is Base class
    WebDriver driver;
    protected WebDriverWait wait = new WebDriverWait(driver, 90);
    protected int WAIT=3000;

    public void WaitUntilSpinnerDisappears(){
        wait.until(new ExpectedCondition<Boolean>() {
            public Boolean apply(WebDriver driver) {
                return driver.findElement(By.id("bigCenteredWaitSpinner")).getAttribute("style").contains("display: none;");
            }
        });
    }
    public void WaitUntilSpinnerDisappears2(){
        wait.until(new ExpectedCondition<Boolean>() {
            public Boolean apply(WebDriver driver) {
                return !driver.findElement(By.id("bigCenteredWaitSpinner")).isDisplayed();
            }
        });
    }

    // @Given("^closes the feedback window if present$")
    public void if_feedback_window_is_present_then_close_it() throws Throwable {
        try {
            WebElement auto = new WebDriverWait(driver, 10)
                    .until(ExpectedConditions.visibilityOfElementLocated(By
                            .id("IPEinvL")));

            WebElement close =
                    driver.findElement(By.id("IPEinvL")).findElement(By
                            .tagName("map")).findElements(By.tagName("area")).get(1);
            System.out.println("FOUND");
            close.click();
        }catch(Exception e){
            System.out.println("IF FEEDBACK WINDOW PRESENT THEN CLOSE IT ,OTHERWISE SKIP CLOSING OVERLAY CODE");
        }
       }
    public int Calculate_total_TC_that_user_wants_to_cover(double Percentage, int total_links) {
        //double Nr = Double.parseDouble(Percentage);
        int total_TC =(int) ((Percentage/100)*total_links);
        //int Total_TC =(int) Math.round(total_TC);
    return total_TC;
    }
    public WebElement WaitForVisibility(String element_id){
        wait = new WebDriverWait(driver, WAIT);
        System.out.println("waiting for element to be visible..");
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(element_id)));
        return element;
    }

    public void Scroll_to_an_element(WebElement element){
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }
    public void TimeOut(int seconds) {
        driver.manage().timeouts().implicitlyWait(seconds, TimeUnit.SECONDS);
    }

    }

