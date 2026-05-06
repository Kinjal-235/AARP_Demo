package AARP_Package;
import org.testng.annotations.Test;
import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;

public class RewardSearch {
	WebDriver driver;
	List<String> messages = new ArrayList<String>();
	String dispMessage = "";

	@BeforeTest
	public void setUp() throws Exception {
		// System.setProperty("webdriver.gecko.driver",
		// "D:\\workspace\\AARP_demo\\geckodriver.exe");
		System.setProperty("webdriver.chrome.driver", "D:\\workspace\\AARP_demo\\chromedriver.exe");

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		// driver.get(URL);

		// System.setProperty("webdriver.chrome.driver",
		// "D:\\workspace\\AARP_demo\\chromedriver.exe");

		// driver = new ChromeDriver();
		/*
		 * driver = new FirefoxDriver();
		 * 
		 * driver.manage().window().maximize();
		 */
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
	public void Check_dashboard_Page() throws Exception {

		wait_for_the_presence_of_dashboard_body_and_locate_banner();

		// Check Sub Hero Section

	}

	@Test(priority = 3)
	public void Check_Search() throws Exception {
		// Check Sub Hero Section
		Check_Search_Widget();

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

		// String random_user = "q2_jun_aarp0070";
		// Reward User
		// String random_user = "q4_RTO_10027";
		// Non Reward User
		String random_user = "q2_jun_grp0023";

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

			WebElement Continue_button = MainForm.findElement(By.id("continueSubmitButton"));

			// ((JavascriptExecutor) driver).executeScript("window.scrollTo(0," +
			// Continue_button.getLocation().y + ")");
			// ((JavascriptExecutor) driver).executeScript("arguments[0].click();",
			// Continue_button);

			// Continue_button.click();

			// For Chrome

			Continue_button.submit();

			Thread.sleep(5000);
			check_home_page();
		}

	}

	public void check_home_page() throws Exception {
		try {
			Thread.sleep(8000);

			System.out.println("========== Check Health and Wellness tab ==========");

			// closes feedback window
			closes_feedback_window();

			Thread.sleep(2000);
			WebElement Tab_hw = new WebDriverWait(driver, 20)
					.until(ExpectedConditions.visibilityOfElementLocated(By.id("healthwellness_4")));
			String HW_Tab_text = Tab_hw.getText();
			if (HW_Tab_text.equals("HEALTH & WELLNESS")) {
				System.out.println(HW_Tab_text + " tab is Present");
			} else {
				System.out.println("HEALTH & WELLNESS tab is not Present");
			}
			Thread.sleep(7000);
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
			} else {
				System.out.println("Page Redirected to Currect URL : " + H_W_url);
			}
		} catch (Exception e) {
			messages.add("Page Redirected to Wrong URL");
		}
	}

	public void Check_Search_Widget() throws Exception {

		Thread.sleep(7000);
		System.out.println("============= Check Search Widget =============");
		try {

			Cookie Memberhasreward = driver.manage().getCookieNamed("MemberHasRewards");
			System.out.println("Member has Rewards Value: " + Memberhasreward.getValue());
			String rewardhas = Memberhasreward.getValue();

			// String novohas = "no";

			Thread.sleep(3000);

			WebElement Search_element = new WebDriverWait(driver, 20).until(
					ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='single-search-input']")));
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Search_element);

			Search_element.clear();
			Search_element.sendKeys("rewards");

			try {
				WebElement Search_btn_element = new WebDriverWait(driver, 20)
						.until(ExpectedConditions.visibilityOfElementLocated(
								By.xpath("//div[@class='c-input-group__append']//button[@type='button']")));

				Search_btn_element.click();
			} catch (Exception e) {
				messages.add("Search magnifire icon is missing. ");
			}
			String HW_url = driver.getCurrentUrl();
			if (HW_url.indexOf("q1=rewards") <= -1) {
				messages.add("Clicking Search button not redircet user to search result page. ");
			} else {
				System.out.println("Page Redirected to Currect URL : " + HW_url);

				try {
					
					WebElement Search_result_Heading = new WebDriverWait(driver, 20).until(ExpectedConditions
							.visibilityOfElementLocated(By.id("hl-div-threecol-body-class")));
					System.out.println("abc");
					
				}catch (Exception e) {
					messages.add(" Center content is missing on result page. ");
				}
				/*try {
					WebElement Search_result_Heading = new WebDriverWait(driver, 20).until(ExpectedConditions
							.visibilityOfElementLocated(By.xpath("//div[@id='hl-div-threecol-body']//h1")));

					System.out.println("Search Result page Heading: " + Search_result_Heading.getText());
				} catch (Exception e) {
					messages.add(" Search Result page Heading is missing on result page. ");
				}*/
			/*	try {
					WebElement searchresult = new WebDriverWait(driver, 20)
							.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
									"//div[@id='hl-box-articles']/div[@class='hl-box-simple-body']/ul/li[1]//a")));
					System.out.println(" Search Result: " + searchresult.getText());

					if (rewardhas.equals("Y")) {
						System.out.println("Current User is reward eligible member. ");
						if (searchresult.getText().equals("RENEW REWARDS")) {
							System.out.println("'RENEW REWARDS' is shows up in search result page. ");
						} else {

							System.out.println(
									" Search term should be 'RENEW REWARDS' instead of " + searchresult.getText());
						}

					} else {
						System.out.println("Current User is Non reward member. ");
						if (!searchresult.getText().equals("RENEW REWARDS")) {
							System.out.println(
									"'RENEW REWARDS' is not display on search result page for non reward user. ");
						} else {
							System.out.println("'Renew Reward' is shows up for Non reward member. ");
						}
					}

				} catch (Exception e) {
					messages.add(" Renew Rewards should be show up in search result for reward user. ");
				}*/

				driver.navigate().back();
			}

			System.out.println("---------------------------------------------------");

		} catch (Exception e) {

			System.out.println("search widget is missing" + e.toString());
		}
	}

	public void wait_for_the_presence_of_dashboard_body_and_locate_banner() {
		WebElement dashboard_body = new WebDriverWait(driver, 30)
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
