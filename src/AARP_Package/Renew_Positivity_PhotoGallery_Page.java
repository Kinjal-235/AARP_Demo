package AARP_Package;

import org.testng.Assert;
import org.testng.AssertJUnit;
import org.testng.annotations.BeforeTest;
import java.util.ArrayList;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.awt.Dimension;
import java.io.IOException;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.TimeUnit;

public class Renew_Positivity_PhotoGallery_Page {

	WebDriver driver;
	WebElement email_invite;
	Set Handles;
	Set Handles_1;
	common cm;
	List<WebElement> icon;
	List<String> messages = new ArrayList<String>();
	String dispMessage = "";
	String URL = "http://www.renewpositivity.com/";

	/*
	 * @BeforeTest
	 * 
	 * public void I_navigate_to_RenewPositivity_Landing_Page() { cm=new common();
	 * driver.navigate().to("http://stage.renewpositivity.com/"); }
	 * 
	 */

	@BeforeTest

	public void setUp() throws Exception {

		// System.setProperty("webdriver.chrome.driver","C:\\Users\\User\\Desktop\\chromedriver.exe");
		System.setProperty("webdriver.chrome.driver", "D:\\workspace\\AARP_demo\\chromedriver.exe");

		driver = new ChromeDriver();
		// driver = new FirefoxDriver();

		driver.manage().window().maximize();

		driver.get(URL);
	}

	@Test(priority = 1)

	public void RenewPositivity_Landing_Page() throws Exception {
		System.out.println("=============");
		System.out.println("> Navigate to RenewPositivity Landing Page");
		System.out.println(" -> And check tab navigation :-");

		Then_I_click_on_Photo_Gallery_tab();

		Check_photo_grid();

		// Then_I_check_if_photos_are_listed_under_Photo_grid

	}

	//@Test(priority = 2)

	// Scenario: RenewPositivity Article Library Page - check photo grid and filter
	// @Given("^I navigate to RenewPositivity Landing Page$")

	public void check_photo_grid_and_filter() throws Exception {

		Then_I_check_View_more_Cards_buttons();

		Check_filter_section();

	}
	@Test(priority = 3)

	// Scenario: RenewPositivity Article Library Page - check imsges and article summaries
	

	public void check_images_and_article_summaries() throws Exception {

		I_hover_over_the_photo_and_click_on_View_button();

		check_the_image_and_share_tools_are_showing_on_hover_over_the_image();

	}
	public void Then_I_check_View_more_Cards_buttons() throws IOException {

		System.out.println("check 'View more Cards' button");

		try {
			WebElement Viewmorecard = driver.findElement(By.className("load-more-btn"));
			String Viewmore = Viewmorecard.getText();
			System.out.println(Viewmore);

			if (!Viewmore.equals("VIEW MORE CARDS")) {

				System.out.println("VIEW MORE CARDS button is missing");

			} else
				System.out.println("VIEW MORE CARDS button is present ");

		}

		catch (Exception e) {

			messages.add("Viewmore button is not Present ");
		}

	}

	public void Check_filter_section() throws IOException {

		System.out.println("check Filter by text ");
		try {

			WebElement Filterbytext = driver.findElement(By.xpath("//p[@class='filters-label']"));

			String Fitertext = Filterbytext.getText();
			System.out.println(Fitertext);

			if (!Fitertext.equals("Filter by:")) {

				System.out.println("Filter by :" + " text is present");

			} else
				System.out.println("Filter by :" + " text is missing");

		}

		catch (Exception e) {

			messages.add("Filter by text is not Present ");
		}

		// Then I click fourth filter tab

		try {
			System.out.println("click fourth tab from filter by section ");
			WebElement Fourthfiltertab = driver.findElement(By.xpath("//div[contains(text(),'Animals')]"));

			String fourthtab = Fourthfiltertab.getText();
			if (fourthtab.equals("Animals")) {
				System.out.println("Fourth filter " + fourthtab + " tab is Present");
			} else {
				System.out.println("Animals Tab is not Present");
			}
			Thread.sleep(5000);
			Fourthfiltertab.click();

			System.out.println("And fourth filter " + fourthtab + " tab is clickable");

			try {

				WebElement PhotoGalleygrid_dimesnsion = driver.findElement(By.className("renew-gallery-grid"));

				PhotoGalleygrid_dimesnsion.getSize();

				System.out.println();
			}

			catch (Exception e) {
			}
		} catch (Exception e) {
			messages.add(" Filter tab is not Present ");
		}

	}

	public void Then_I_click_on_Photo_Gallery_tab() throws IOException {

		/*
		 * WebElement tab =
		 * driver.findElement((By.className("main-nav-list")).tagName("Photo Gallery"));
		 * tab.click();
		 */
		try {
			// WebElement PhotoGallerytab =
			// driver.findElement(By.xpath("/html[1]/body[1]/div[2]/nav[1]/ul[1]/li[3]/a[1]"));
			WebElement PhotoGallerytab = driver
					.findElement(By.xpath("//a[contains(@class,'main-nav-link')][contains(text(),'Photo Gallery')]"));
			String strphototab = PhotoGallerytab.getText();
			if (strphototab.equals("Photo Gallery")) {
				System.out.println(strphototab + "tab is Present");
			} else {
				System.out.println("Photo Gallery tab is not Present");
			}
			Thread.sleep(5000);
			PhotoGallerytab.click();

			System.out.println("Photo Gallery tab is clickable");
		}

		catch (Exception e) {
			messages.add("Photo Gallery tab is not Present");
		}
		if (messages.size() > 0) {
			for (String msg : messages) {
				dispMessage = dispMessage + msg + "\n";
			}
		}
		AssertJUnit.assertTrue(dispMessage, dispMessage == "");

	}

	public void Check_photo_grid() throws IOException {

		try {

			WebElement PhotoGalleygrid = driver.findElement(By.className("renew-gallery-grid"));

			if (!(PhotoGalleygrid.isDisplayed())) {
				messages.add("Photo Grid is missing on photo gallery page " + driver.getCurrentUrl());
			} else {
				System.out.println(
						"Photo Grid section is displayed on photo gallery page" + " URL :- " + driver.getCurrentUrl());
				System.out.println("------------------");
			}

		} catch (Exception e) {
			messages.add("Photo grid section is missing ");
		}
	}
	
	
	public void I_hover_over_the_photo_and_click_on_View_button() throws InterruptedException {

        List<WebElement> articles_Grid = driver
                .findElement(By.className("page-viewport"))
                .findElement(By.className("card-gallery"))
                .findElements(By.className("container")).get(1)
                .findElement(By.className("row"))
                .findElement(By.className("renew-gallery-grid"))
                .findElements(By.className("card-gallery-image"));

        WebElement we = articles_Grid.get(1);
        Actions action = new Actions(driver);
        action.moveToElement(we).perform();
      
        WebElement view = we.findElement(By.className("grid-item-overlay")).findElement(By.className("grid-cta"));
        view.click();
    }
	
	//@Then("^check the image and share tools are showing on hover over the image$")
    public void check_the_image_and_share_tools_are_showing_on_hover_over_the_image() throws IOException{
        WebElement overly = driver.findElement(
                By.className("remodal-wrapper")).findElement(
                By.className("gallery-remodal"));
        String href = overly
                .findElement(By.className("gallery-remodal-image"))
                .findElement(By.tagName("img")).getAttribute("src");
        if (href.isEmpty()) {
            Assert.fail("IMAGE IS MISSING IN OVERLAY");
        } else {
        	verifystatus httpConnection1 = new verifystatus(href);
            int status = httpConnection1.testHttpConn();
            if (httpConnection1.testHttpConn() != 200) {
                Assert.fail("IMAGE IS BROKEN AND STATUS " + href + " "
                        + status);
            }
        }
        WebElement we1 = overly.findElement(
                By.className("gallery-remodal-image")).findElement(
                By.tagName("img"));
        Actions action1 = new Actions(driver);
        action1.moveToElement(we1).perform();
        List <WebElement> icons = driver.findElement(By.id("at-image-sharing-tool")).findElement(By.className("at-image-sharing-tool-btns")).findElements(By.tagName("a"));
        System.out.println("showing share icons on mouse over the image model " +icons.size());
        if(icons.size() != 3 ){
            Assert.fail("SHARE ICON IS MISSING WHEN MOUSE OVER THE IMAGE MODEL");
        }
    }
}

