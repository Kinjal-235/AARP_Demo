package AARP_Package;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AYB_Template {

	WebDriver driver;
	List<String> messages = new ArrayList<String>();
	String dispMessage = "";
	
	@BeforeTest
	public void setUp() throws Exception {
	// System.setProperty("webdriver.gecko.driver", "D:\\workspace\\AARP_demo\\geckodriver.exe");
		System.setProperty("webdriver.chrome.driver", "D:\\workspace\\AARP_demo\\chromedriver.exe");

		driver = new ChromeDriver();
		// driver = new FirefoxDriver();

		driver.manage().window().maximize();

		driver.get("https://stage-medicare.uhc.com/?testharness=true");
		driver.manage().deleteAllCookies();
	}
	
	@Test(priority = 1)
	public void Check_Login_Process() throws Exception {
		// Check Sign in
		check_sign_in();

		// check health and wellness page url
		check_health_and_wellness_page_url();
	}
	
	@Test(priority = 2)
	public void check_Header_section() throws Exception {

		wait_for_the_presence_of_dashboard_body_and_locate_banner();
		// Check Header section
		Check_Header_section();

	}
	public void check_sign_in() throws Exception {

		Thread.sleep(3000);
		System.out.println("========== Check Sign in form Heading ==========");

		// Code for Random User

		/*
		 * String [] Username_list =
		 * {"q2_jun_aarp0070","q2_jun_ship0166","q2_jun_grp0023"}; int idx = new
		 * Random().nextInt(Username_list.length); String random_user =
		 * (Username_list[idx]);
		 */

		// Code for Random User

		String random_user = "Ship_AYB_028";

		System.out.println("============ Login Process Start ============");
		WebElement Username = driver.findElement(By.id("hsid-username"));
		Username.clear();
		Username.sendKeys(random_user);

		WebElement Password = driver.findElement(By.id("hsid-password"));
		Password.clear();
		Password.sendKeys("Password@1");

		try {
			WebElement SignInButton = new WebDriverWait(driver, 20)
					.until(ExpectedConditions.visibilityOfElementLocated(By.id("hsid-submit")));
			String Signin_button = SignInButton.getText();
			if (Signin_button.equals("Sign in")) {
				System.out.println("Button text is :" + Signin_button);
			} else {
				System.out.println("Button text should be 'SIGN IN' instead of :" + Signin_button);
			}
			Thread.sleep(3000);
			SignInButton.click();

		} catch (Exception e) {
			messages.add(" SignIn Button is Missing  " + driver.getCurrentUrl());
		}

		Thread.sleep(60000);

		String H_W_url = driver.getCurrentUrl();

		System.out.println(H_W_url);

		String Redirect_url = "https://stage-medicare.uhc.com/content/medicare/member/testharness.html";
		if (H_W_url.equals(Redirect_url)) {
			check_home_page();
		} else {
			System.out.println("=============== Question Answer Page ===============");

			WebElement MainForm = new WebDriverWait(driver, 20)
					.until(ExpectedConditions.visibilityOfElementLocated(By.id("formContainer")));
			WebElement Find_Question = MainForm.findElement(By.id("authQuestiontextLabelId"));

			String Question_1 = "What is your best friend's name?";
			String Question_2 = "What is your favorite color?";
			String Question_3 = "What was your first phone number?";
			System.out.println(Find_Question.getText());
			System.out.println("Answering the Question");

			WebElement ANS = MainForm.findElement(By.id("challengeQuestionList[0].userAnswer"));
			ANS.clear();
			if (Question_1.equals(Find_Question.getText())) {
				ANS.sendKeys("name1");
			} else if (Question_2.equals(Find_Question.getText())) {
				ANS.sendKeys("color1");
			} else if (Question_3.equals(Find_Question.getText())) {
				ANS.sendKeys("number1");
			}
			WebElement Check_Box = MainForm.findElement(By.id("remembermydevice"));
			Thread.sleep(2000);
			Check_Box.click();

			WebElement Continue_button = MainForm.findElement(By.id("continueSubmitButton"));

			((JavascriptExecutor) driver).executeScript("window.scrollTo(0," + Continue_button.getLocation().y + ")");
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", Continue_button);

			Continue_button.click();

			// For Chrome

			// Continue_button.submit();

			Thread.sleep(5000);
			check_home_page();
		}

	}
	
	public void check_home_page() throws InterruptedException {
		try {
			Thread.sleep(8000);

			System.out.println("========== Check Health and Wellness tab ==========");
			// WebElement Tab_hw = driver.findElement(By.xpath("id(\"healthwellness_3\")"));
			// closes feedback window
			closes_feedback_window();

			Thread.sleep(2000);
			WebElement Tab_hw = new WebDriverWait(driver, 20)
					.until(ExpectedConditions.visibilityOfElementLocated(By.id("healthwellness_6")));
			String HW_Tab_text = Tab_hw.getText();
			if (HW_Tab_text.equals("HEALTH & WELLNESS")) {
				System.out.println(HW_Tab_text + " tab is Present");
			} else {
				System.out.println("HEALTH & WELLNESS tab is not Present");
			}
			Thread.sleep(5000);
			Tab_hw.click();
		}

		catch (Exception e) {
			messages.add("Health & Wellness tab is not Present ");
		}
	}
public void check_health_and_wellness_page_url() throws Exception {
		try {
			Thread.sleep(5000);
			closes_feedback_window();
			String H_W_url = driver.getCurrentUrl();
			if (H_W_url.indexOf("/aarp/member/health-and-wellness.html") <= -1) {
				messages.add("Page Redirected to Wrong URL");
			}
			System.out.println("Page Redirected to Correct URL : " + H_W_url);

		} catch (Exception e) {
			messages.add("Page Redirected to Wrong URL");
		}
	}
	
public void Check_Header_section() throws Exception

{

	System.out.println("============= Check Header Section =============");

	// check header container
	try {
		WebElement header = new WebDriverWait(driver, 20).until(ExpectedConditions.visibilityOfElementLocated(By.className("hw-header")));

		try {
			WebElement Header_element = new WebDriverWait(driver, 20)
					.until(ExpectedConditions.visibilityOfElementLocated(By.className("hw-title__text")));
			String Header_text = Header_element.getText();

			if (Header_text.equals("Health & Wellness")) {
				System.out.println("Page Header: " + Header_text + " is Displaying");
			}

			else {
				messages.add("Page Header is not Displaying as per Expected");
			}
		} catch (Exception e) {
			messages.add("Health & Wellness title is missing");
		}

		try {
			// Check Welcome Message

			WebElement Welcome_element = new WebDriverWait(driver, 20).until(ExpectedConditions
					.visibilityOfElementLocated(By.xpath("//p[@class='u-w-m600 unity-type-large u-m-b-0']")));
			String Welcome_Msg = Welcome_element.getText();

			if (Welcome_Msg.equals("Welcome! This is your Health & Wellness page")) {
				System.out.println("Welcome Message : " + Welcome_Msg + " is Displaying");
			}

			else {

				messages.add("Welcome Message is not as per expectation");
			}
		} catch (Exception e) {
			messages.add("Welcome Message  is missing");
		}

		try {
			// Check Search Functionality

			WebElement Search_element = new WebDriverWait(driver, 20).until(
					ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"single-search-input\"]")));

			Search_element.clear();
			Search_element.sendKeys("cancer");
			try {
				WebElement Search_btn_element = new WebDriverWait(driver, 20)
						.until(ExpectedConditions.visibilityOfElementLocated(
								By.xpath("//div[@class='c-input-group__append']//button[@type='button']")));

				Search_btn_element.click();
			} catch (Exception e) {
				messages.add("Search button is missing");
			}
			String H_W_url = driver.getCurrentUrl();
			if (H_W_url.indexOf("q1=cancer") <= -1) {
				messages.add("Clicking Search button not redircet user to search result page ");
			} 
			else 
			{
				System.out.println("Page Redirected to Currect URL : " + H_W_url);
				WebElement Search_result_Heading = new WebDriverWait(driver, 20).until(ExpectedConditions
						.visibilityOfElementLocated(By.xpath("//div[@id='hl-div-threecol-body']//h1")));
				System.out.println("Search Result page Heading" + Search_result_Heading.getText());

				driver.navigate().back();
			}
		} catch (Exception e) {
			messages.add("Search textbox is missing");
		}

	} catch (Exception e) {
		messages.add("Header is missing ");
	}
	Thread.sleep(5000);
}
	
	
	public void wait_for_the_presence_of_dashboard_body_and_locate_banner() {
		WebElement dashboard_body = new WebDriverWait(driver, 20)
				.until(ExpectedConditions.visibilityOfElementLocated(By.className("hw-hero-container")));

	}

	public void closes_feedback_window() throws Exception {
		Thread.sleep(5000);
		/*
		 * driver.switchTo().frame("IPerceptionsEmbed"); Actions action1 = new
		 * Actions(driver); action1.sendKeys(Keys.ESCAPE).build().perform();
		 */

		/* driver.switchTo().defaultContent(); */
		try {
			driver.switchTo().frame("IPerceptionsEmbed");
			System.out.println("Switch works");
			WebElement auto = new WebDriverWait(driver, 40)
					.until(ExpectedConditions.visibilityOfElementLocated(By.id("header")));
			// WebElement close =
			// driver.findElement(By.id("IPEinvL")).findElement(By.tagName("map")).findElements(By.tagName("area")).get(1);
			System.out.println(auto);

			WebElement close = auto.findElement(By.id("closeButton"));

			/*
			 * ((JavascriptExecutor) driver).executeScript("window.scrollTo(0," +
			 * close.getLocation().y + ")"); ((JavascriptExecutor)
			 * driver).executeScript("arguments[0].click();", close);
			 */

			System.out.println("Feedback Window Found!");
			close.click();
			driver.switchTo().defaultContent();

			Thread.sleep(5000);
			System.out.println("Feedback Window closed!");
		} catch (Exception e) {
			System.out.println("THE FEEDBACK WINDOW WAS NOT FOUND!!!");
		}
	}
}
