package AARP_Package;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.AssertJUnit;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Brain_Games_Search {
	WebDriver driver;
	List<String> messages = new ArrayList<String>();
	String dispMessage = "";
	String str_search_result;
	@BeforeTest
	public void setUp() throws Exception {
		System.setProperty("webdriver.chrome.driver", "D:\\workspace\\AARP_demo\\chromedriver.exe");

		driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://stage-medicare.uhc.com/?testharness=true");
	}

	@Test(priority = 1)
	public void Check_Login_Process() throws Exception {
		// Check Sign in
		check_sign_in();

		// check health and wellness page url
		check_health_and_wellness_page_url();
	}

	@Test(priority = 2)
	public void Check_Quick_Link() throws Exception {

		wait_for_the_presence_of_dashboard_body_and_locate_banner();

		// Check Sub Hero Section
		Check_Search_Widget();

	}

	public void check_sign_in() throws Exception {

		Thread.sleep(3000);
		System.out.println("========== Check Sign in form Heading ==========");

		// Code for Random User

		//String random_user = "q2_jun_uhc0001";
		String random_user = "q2_jun_aarp0060";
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

			/*((JavascriptExecutor) driver).executeScript("window.scrollTo(0," + Continue_button.getLocation().y + ")");
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", Continue_button);*/
			
			//Continue_button.click();
			 Continue_button.submit();
			
			Thread.sleep(5000);
			check_home_page();
			
			
		}
	}

	public void check_home_page() throws InterruptedException {
		try {
			Thread.sleep(8000);

			System.out.println("========== Check Health and Wellness tab ==========");

			// closes feedback window
			closes_feedback_window();

			WebElement Tab_hw = new WebDriverWait(driver, 20).until(ExpectedConditions.visibilityOfElementLocated(By.id("healthwellness_5")));
			
			String HW_Tab_text = Tab_hw.getText();
			if (HW_Tab_text.equals("HEALTH & WELLNESS")) {
				System.out.println(HW_Tab_text + " tab is Present");
			} else {
				System.out.println("HEALTH & WELLNESS tab is not Present");
			}
			Thread.sleep(5000);
			Tab_hw.click();
		} catch (Exception e) {
			messages.add("Health & Wellness tab is not Present ");
		}
	}

	public void check_health_and_wellness_page_url() throws InterruptedException {
		try {
			Thread.sleep(5000);
			closes_feedback_window();
			String H_W_url = driver.getCurrentUrl();
			if (H_W_url.indexOf("/member/health-and-wellness.html") <= -1) {
				messages.add("Page Redirected to Wrong URL.");
				System.out.println("Page Redirected to : " + H_W_url);

			}

		} catch (Exception e) {
			messages.add("Page Redirected to following URL: " + driver.getCurrentUrl());
		}
	}

	public void Check_Search_Widget() throws Exception {

		Thread.sleep(7000);
		System.out.println("============= Check Search Widget =============");
		try {

			WebElement Search_element = new WebDriverWait(driver, 20).until(
					ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='single-search-input']")));
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Search_element);

			Search_element.clear();
			Search_element.sendKeys("Brain Games");

			try {
				WebElement Search_btn_element = new WebDriverWait(driver, 20)
						.until(ExpectedConditions.visibilityOfElementLocated(
								By.xpath("//div[@class='c-input-group__append']//button[@type='button']")));

				Search_btn_element.click();
			} catch (Exception e) {
				messages.add("Search magnifire icon is missing. ");
			}
			String HW_url = driver.getCurrentUrl();
			if (HW_url.indexOf("q1=Brain%20Games") <= -1) {
				messages.add("Clicking Search button not redircet user to search result page. ");
			} else {
				System.out.println("'Brain Games' Search Term Redirected to URL : " + HW_url);

				try {

					WebElement Search_result_Heading = new WebDriverWait(driver, 20)
							.until(ExpectedConditions.visibilityOfElementLocated(By.id("hl-div-threecol-body")));

				} catch (Exception e) {
					messages.add(" Center content is missing on result page. " + driver.getCurrentUrl());
				}
				try {
					WebElement searchresult = new WebDriverWait(driver, 20)
							.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
									"//div[@id='hl-box-articles']/div[@class='hl-box-simple-body']/ul/li[1]//a")));
					System.out.println("Search Result: " + searchresult.getText());

					str_search_result = searchresult.getText();			
					searchresult.click();
				
					// Get the current window handle
					String windowHandle = driver.getWindowHandle();
					// Get the list of window handles
					ArrayList tabs = new ArrayList(driver.getWindowHandles());
					// Use the list of window handles to switch between windows
					driver.switchTo().window((String) tabs.get(1));

					Thread.sleep(1000);
					String H_W_url = driver.getCurrentUrl();
					if (H_W_url.indexOf("https://gamecenter.stage-medicare.uhc.com") <= -1) {
						messages.add(str_search_result + " link bring user to Wrong URL : " + driver.getCurrentUrl());
					} else {
						System.out.println(str_search_result
								+ " link Redirected to the New Brain Games Center Page URL : " + H_W_url);
					}
					driver.switchTo().window((String) tabs.get(0));
				} catch (Exception e) {
					messages.add("Search result should be 'Renew Game Center' instead of "  + str_search_result );
				}
			}

			System.out.println("---------------------------------------------------");

		} catch (Exception e) {
			System.out.println("search widget is missing " + e.toString());
		}
	}

	public void wait_for_the_presence_of_dashboard_body_and_locate_banner() {
		WebElement dashboard_body = new WebDriverWait(driver, 20)
				.until(ExpectedConditions.visibilityOfElementLocated(By.className("hw-hero-container")));

	}

	public void closes_feedback_window() throws Exception {
		Thread.sleep(5000);
		try {
			driver.switchTo().frame("IPerceptionsEmbed");

			WebElement auto = new WebDriverWait(driver, 40)
					.until(ExpectedConditions.visibilityOfElementLocated(By.id("header")));

			WebElement close = auto.findElement(By.id("closeButton"));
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
