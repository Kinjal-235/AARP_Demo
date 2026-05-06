package AARP_Package;

import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
//import test.Utils.verrifystatus;

import java.io.IOException;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * Created by mpannu on 6/5/2016.
 */
public class ArticleSteps {
    protected WebDriver driver = Basic.driver; //Basic is Base class
    common cm;
    protected static List<WebElement> articles_Grid;
    protected static int total_articles;
    protected WebDriverWait wait = new WebDriverWait(driver, 90);

    @Then("^I click on Article Library tab$")
    public void I_click_on_Article_Library_tab() throws  InterruptedException{
        cm =new common();
        /*
        WebElement Tab = driver.findElement(By.id("main-nav"))
                .findElement(By.className("main-nav-list"))
                .findElements(By.tagName("li")).get(1);
        Tab.click();
        */
        WebElement Tab = driver.findElement(By.xpath(".//*[@id='main-nav']/ul/li[2]/a"));
        Tab.click();
        Thread.sleep(3000);
    }

    @Then("^I take list of articles listed under this tab$")
    public void I_take_list_of_articles_listed_under_this_tab() {
        wait = new WebDriverWait(driver, 20);
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("article-index")));
        articles_Grid = driver
                .findElement(By.className("page-viewport"))
                .findElement(By.className("article-index"))
                .findElements(By.className("container")).get(1)
                .findElement(By.className("article-grid-container"))
                .findElements(By.className("article-grid-item"));
        total_articles = articles_Grid.size();
    }
    @Then("^I check if images and article summaries are fine$")
    public void I_check_if_images_and_article_summaries_are_fine() throws IOException{
        for (int i = 0; i < articles_Grid.size(); i++) {
            WebElement img = articles_Grid.get(i)
                    .findElement(By.className("item-image"))
                    .findElement(By.tagName("img"));
            cm.Scroll_to_an_element(img);
            if (img.getAttribute("src").isEmpty()) {
                Assert.fail("IMAGE IS BROKEN ON ARTICLE LIBRARY");
            } else {
                verrifystatus httpConnection1 = new verrifystatus(
                        img.getAttribute("src"));
                int status = httpConnection1.testHttpConn();
                if (httpConnection1.testHttpConn() != 200) {
                    Assert.fail("IMAGE LINK IS BROKEN AND STATUS "
                            + img.getAttribute("src") + " " + status);
                }
            }
            String href = articles_Grid.get(i)
                    .findElement(By.className("item-button"))
                    .findElement(By.className("button"))
                    .findElement(By.tagName("a")).getAttribute("href");
            if (href.isEmpty()) {
                Assert.fail("CTA LINK IS NOT CLICKABLE IN ARTICLE LIBRARY AND LINK IS "
                        + href);
            } else {
                verrifystatus httpConnection1 = new verrifystatus(href);
                int status = httpConnection1.testHttpConn();
                if (httpConnection1.testHttpConn() == 302
                        || httpConnection1.testHttpConn() == 301) {
                    System.out.println("CTA LINK IS REDIRECTED " + href);
                } else if (httpConnection1.testHttpConn() != 200) {
                    Assert.fail("CTA LINK IS BROKEN AND STATUS " + href
                            + " " + status);
                }
            }
            WebElement Text = articles_Grid.get(i)
                    .findElement(By.className("item-content-wrapper"))
                    .findElement(By.className("item-content"));
            if (Text.findElement(By.tagName("div")).getText().isEmpty()
                    || Text.findElement(By.tagName("h2")).getText()
                    .isEmpty()) {
                Assert.fail("DATE OR CONTENT MISSING UNDER ARTICLE LIBRARY ");
            }
        }
    }
    @And("^I select any filter$")
    public void I_select_any_filter() {
        List<WebElement> filter = driver
                .findElement(By.className("page-viewport"))
                .findElement(By.className("article-index"))
                .findElements(By.className("container")).get(1)
                .findElement(By.className("article-filters"))
                .findElement(By.className("filters-container"))
                .findElement(By.className("filters__list"))
                .findElements(By.tagName("li"));
        Random r = new Random();
        int Low = 1;
        int High = filter.size();
        int Rndm = r.nextInt(High - Low) + Low;
        filter.get(2).click(); //Right now we are only filtering through Social, later imptove to randomly select any filter
    }
    @Then("^I check if results are filtered$")
    public void I_check_if_results_are_filtered() {
        List<WebElement> articles_social = driver
                .findElement(By.className("page-viewport"))
                .findElement(By.className("article-index"))
                .findElements(By.className("container")).get(1)
                .findElement(By.className("article-grid-container"))
                .findElements(By.className("social"));
        int counter = 0;
        for (int i = 0; i < articles_social.size(); i++) {
            try {
                if (articles_social.get(i).getAttribute("style")
                        .contains("display: none")) {
                } else {
                    counter++;
                }
            } catch (NullPointerException e) {
            }
        }
        //filter year
        WebElement filter_yr = driver
                .findElement(By.className("page-viewport"))
                .findElement(By.className("article-index"))
                .findElements(By.className("container")).get(1)
                .findElement(By.className("article-filters"))
                .findElement(By.className("year-container"))
                .findElement(By.className("year-wrapper"))
                .findElement(By.className("custom-select"));
        Select yr = new Select(filter_yr.findElement(By.tagName("select")));
        yr.selectByIndex(2);
        List<WebElement> article = driver
                .findElement(By.className("page-viewport"))
                .findElement(By.className("article-index"))
                .findElements(By.className("container")).get(1)
                .findElement(By.className("article-grid-container"))
                .findElements(By.className("year2015"));
        int counter2 = 0;
        for (int i = 0; i < article.size(); i++) {
            try {
                if (article.get(i).getAttribute("style")
                        .contains("display: none")) {
                } else {
                    counter2++;
                }
            } catch (NullPointerException e) {
            }
        }
        if (counter2 ==total_articles) {
            Assert.fail("DROPDOWN YEAR IS NOT WORKING");
        }
    }
}
