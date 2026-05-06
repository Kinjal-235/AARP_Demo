package AARP_Package;

import static org.testng.AssertJUnit.assertTrue;
import org.openqa.selenium.*;
import org.openqa.selenium.By.ByXPath;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.testng.annotations.Test;

public class TC2_Dashboard {

	WebDriver driver;
	// protected WebDriverWait wait = new WebDriverWait(driver, 90);
	List<String> messages = new ArrayList<String>();
	String dispMessage = null;
	protected WebElement Banner_Dashboard;
	WebElement Bucket_Dashboard;
	List<WebElement> Unauth_Buck;

	String URL = "https://stage-medicare.uhc.com/?testharness=true";
	// WebElement Banner =
	// driver.findElement(By.id("hl-div-threecol-body")).findElement(By.id("hl-div-threecol-lc"));
	// WebElement Banner_link =
	// Banner.findElement(By.id("hl-hw-banner")).findElement(By.tagName("a"));

	@BeforeTest

	public void setUp() throws Exception {
		// System.setProperty("webdriver.gecko.driver",
		// "D:\\workspace\\AARP_demo\\geckodriver.exe");
		System.setProperty("webdriver.chrome.driver", "D:\\workspace\\AARP_demo\\chromedriver.exe");

		driver = new ChromeDriver();
		// driver = new FirefoxDriver();

		driver.manage().window().maximize();

		driver.get(URL);
	}

	@Test(priority = 1)
	public void Check_Login_Process() throws Exception {
		// check Page Title
		Check_Page_Title();

		// Sign in
		Sign_in();

		// click HW tab
		click_HW_tab();

		// check health and wellness page url
		check_health_and_wellness_page_url();

	}

	@Test(priority = 2)
	public void Check_if_H_W_Dashboard_Page_is_good() throws InterruptedException, IOException {

		// wait for the presence of dashboard body and locate banner
		wait_for_the_presence_of_dashboard_body_and_locate_banner();

		// check Background Image for Renew Buckets "ULayer"
		check_Background_Image_for_Renew_Buckets();

		// Less than 2 buckets should appear on Dashboard Page
		less_than_2_buckets_should_appear_on_Dashboard_Page();

		// Lifestyle bucket should appear on Dashboard Page
		Lifestyle_bucket_should_appear_on_Dashboard_Page();

		// Learning bucket should appear on Dashboard Page
		Learning_bucket_should_appear_on_Dashboard_Page();

		// Final Assertion
		Final_Assertion();

	}

	public void Final_Assertion() {
		if (messages.size() > 0) {
			for (String msg : messages) {
				dispMessage = dispMessage + msg + "\n";
			}
		}
		assertTrue(dispMessage, dispMessage == null);
	}

	public void wait_for_the_presence_of_dashboard_body_and_locate_banner() {
		WebElement dashboard_body = new WebDriverWait(driver, 20)
				.until(ExpectedConditions.visibilityOfElementLocated(By.id("hl-div-threecol-body")));
		Banner_Dashboard = driver.findElement(By.id("hl-div-threecol-body")).findElement(By.id("hl-div-threecol-lc"));

	}

	public void Check_Page_Title() throws Exception {

		System.out.println("__________User is on Digital 2.0 Login Page__________");
		System.out.println("========== Check Login Page Title ==========");

		String expectedPageTitle = "Sign In";
		String actualPageTitle = driver.getTitle();
		System.out.println(actualPageTitle);
		if (expectedPageTitle.equals(actualPageTitle)) {
			System.out.println(actualPageTitle + " title is displayed on the web page.");
		} else {
			System.out.println("Verification Failed - Title should be 'Sign In' instead of " + actualPageTitle);
		}
	}

	public void Sign_in() throws InterruptedException {

		Thread.sleep(3000);
		System.out.println("========== Check Sign in form Heading ==========");

		System.out.println("Login Process Start");
		WebElement Username = driver.findElement(By.id("username"));
		Username.clear();
		Username.sendKeys("q1_aarp_feb448");

		WebElement Password = driver.findElement(By.id("password"));
		Password.clear();
		Password.sendKeys("Password@1");

		// WebElement SignInButton = driver.findElement(By.id("sign-in-btn"));

		try {
			WebElement SignInButton = new WebDriverWait(driver, 20)
					.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-in-btn")));
			String Signin_button = SignInButton.getText();
			if (Signin_button.equals("SIGN IN")) {
				System.out.println("Button text is :" + Signin_button);
			} else {
				System.out.println("Button text should be 'SIGN IN' instead of :" + Signin_button);
			}
			Thread.sleep(3000);
			SignInButton.click();
			Thread.sleep(8000);
			// closes feedback window
			closes_feedback_window();
		} catch (Exception e) {
			messages.add(" SignIn Button is Missing  " + driver.getCurrentUrl());
		}
	}

	public void click_HW_tab() throws InterruptedException {
		try {
			Thread.sleep(8000);

			System.out.println("========== Check Health and Wellness tab ==========");
			// WebElement Tab_hw = driver.findElement(By.xpath("id(\"healthwellness_3\")"));

			WebElement Tab_hw = new WebDriverWait(driver, 20)
					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("id(\"healthwellness_3\")")));
			String HW_Tab_text = Tab_hw.getText();
			if (HW_Tab_text.equals("HEALTH & WELLNESS")) {
				System.out.println(HW_Tab_text + " tab is Present");
			} else {
				System.out.println("Health & Wellness tab is not Present");
			}
			Thread.sleep(5000);
			Tab_hw.click();
		} catch (Exception e) {
			messages.add("Health & Wellness tab is not Present ");
		}
	}

	public void check_health_and_wellness_page_url() throws InterruptedException {
		try {
			Thread.sleep(3000);
			String H_W_url = driver.getCurrentUrl();
			String Expected_url = "https://stage-medicare.uhc.com/aarp/member/health-and-wellness.html";

			if (Expected_url.equals(H_W_url)) {
				System.out.println("Page Redirected to Expected URL : " + H_W_url);
			} else {
				System.out.println("Page Redirected to Wrong URL.");
			}

			closes_feedback_window();
		} catch (Exception e) {
			messages.add("Page Redirected to Wrong URL");
		}
	}

	public void check_Background_Image_for_Renew_Buckets() throws IOException {
		try {
			Bucket_Dashboard = driver.findElement(By.id("hl-div-threecol-body"))
					.findElement(By.id("hl-div-threecol-lc"));
			String Background_Image = Bucket_Dashboard.findElement(By.className("hw-bucket-container"))
					.getAttribute("style");
			System.out.println("style contains the background image block >> " + Background_Image);

			// if
			// (!Background_Image.contains("/uhccmsresource/924x590_Dashboard_Background_5.jpg"))
			// {
			// if (!Background_Image.contains("/uhccmsresource/Tile_Background_Image.jpg"))
			// {
			if (!Background_Image.contains("/uhccmsresource/Tile_Background_Image.jpg")) {
				messages.add("BACKGROUND IMAGE IS MISSING IN BUCKET BLOCK " + Background_Image);
			}

		} catch (Exception e) {

			messages.add("Backgound image is not Present");
		}
	}

	public void less_than_2_buckets_should_appear_on_Dashboard_Page() {
		Unauth_Buck = Bucket_Dashboard.findElement(By.className("hw-bucket-container"))
				.findElements(By.className("hw-bucket"));
		System.out.println("Number of bucket displays : " + Unauth_Buck.size());
		if (Unauth_Buck.size() > 2) {
			messages.add("MORE THAN TWO BUCKETS WIDGETS ARE APPEARING ON DASHBOARD PAGE" + Unauth_Buck.size());
		}
	}

	public void Lifestyle_bucket_should_appear_on_Dashboard_Page() throws InterruptedException {

		try {

			WebElement buck_Lifestyle = Bucket_Dashboard.findElement(By.className("hw-bucket-container"))
					.findElements(By.className("hw-bucket")).get(0).findElement(By.tagName("a"));

			String src = buck_Lifestyle.findElement(By.className("hw-bucketImage")).getAttribute("src");

			if (src.isEmpty() || !src.contains("/uhccmsresource/Tile_Renew_Lifestyle_Auth.jpg")) { // "DashboardBucket_Lifestyle-B-03_1.jpg
																									// for BLayer
				messages.add("LIFESTYLE BUCKET IMAGE IS MISSING ON DASHBOARD PAGE FOR ULAYER " + src);
			}

			// buck_Lifestyle.click();
			JavascriptExecutor executor = (JavascriptExecutor) driver;
			executor.executeScript("arguments[0].click();", buck_Lifestyle);
			Thread.sleep(15000);
			String title1 = driver.getCurrentUrl();

			System.out.println("LIFESTYLE bucket link URL " + title1);

			driver.navigate().back();
			Thread.sleep(5000);

		} catch (Exception e) {
			// TODO: handle exception

			messages.add("Lifestyle bucket not appear on Dashboard page");

		}
	}

	public void Learning_bucket_should_appear_on_Dashboard_Page() throws InterruptedException {

		try {

			WebElement buck_Learning = new WebDriverWait(driver, 20).until(
					ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='hl-hw-buckets']//div[2]/a[1]")));

			String src = buck_Learning.findElement(By.className("hw-bucketImage")).getAttribute("src");

			if (src.isEmpty() || !src.contains("/uhccmsresource/Tile_Renew_Learning_Auth.jpg")) {
				messages.add("LEARNING BUCKET IMAGE IS MISSING ON DASHBOARD PAGE FOR ULAYER " + src);
			}

			// buck_Lifestyle.click();
			JavascriptExecutor executor = (JavascriptExecutor) driver;
			executor.executeScript("arguments[0].click();", buck_Learning);
			Thread.sleep(15000);

			String title2 = driver.getCurrentUrl();

			System.out.println("LEARNING bucket link URL " + title2);

			driver.navigate().back();
			Thread.sleep(2000);

		} catch (Exception e) {
			// TODO: handle exception

			messages.add("LEARNING bucket not appear on Dashboard page");

		}
	}

	public void closes_feedback_window() throws Exception {
		Actions action1 = new Actions(driver);
		action1.sendKeys(Keys.ESCAPE).build().perform();

		try {
			WebElement auto = new WebDriverWait(driver, 40)
					.until(ExpectedConditions.visibilityOfElementLocated(By.id("IPEinvL")));
			WebElement close = driver.findElement(By.id("IPEinvL")).findElement(By.tagName("map"))
					.findElements(By.tagName("area")).get(1);
			System.out.println("Feedback Window Found!");
			close.click();
			System.out.println("Feedback Window closed!");
		} catch (Exception e) {
			System.out.println("THE FEEDBACK WINDOW WAS NOT FOUND!!!");
		}
	}
}
