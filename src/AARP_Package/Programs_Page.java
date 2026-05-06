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
import org.openqa.selenium.remote.server.handler.GetCurrentUrl;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Programs_Page {
	WebDriver driver;
	List<String> messages = new ArrayList<String>();
	String dispMessage = "";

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
		check_home_page();
		// check health and wellness page url
		check_health_and_wellness_page_url();
	}

	@Test(priority = 2)
	public void Check_Quick_Link() throws Exception {

		wait_for_the_presence_of_dashboard_body_and_locate_banner();
		Check_Program_Page_Link();

	}

	@Test(priority = 3)
	public void Check_Past_Renew_Page() throws Exception {
		Check_Program_Page_Title_and_Summary();
		Check_Program_Page_Widgets();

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

		String random_user = "q2_jun_aarp0052";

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

		Thread.sleep(6000);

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

			System.out.println("========== Check For This ==========");

			if (Question_1.equals(Find_Question.getText())) {
				ANS.sendKeys("name1");
			} else if (Question_2.equals(Find_Question.getText())) {
				ANS.sendKeys("color1");
			} else if (Question_3.equals(Find_Question.getText())) {
				ANS.sendKeys("number1");
			}

			WebElement Continue_button = MainForm.findElement(By.id("continueSubmitButton"));

			Continue_button.submit();

			Thread.sleep(5000);
			check_home_page();
		}

	}

	public void check_home_page() throws InterruptedException {
		try {
			Thread.sleep(8000);

			System.out.println("========== Check Health and Wellness tab ==========");
			closes_feedback_window();

			Thread.sleep(2000);
			WebElement Tab_hw = new WebDriverWait(driver, 50)
					.until(ExpectedConditions.visibilityOfElementLocated(By.id("healthwellness_5")));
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

	public void check_health_and_wellness_page_url() throws InterruptedException {

		try {

			Thread.sleep(5000);
			closes_feedback_window();
			String H_W_url = driver.getCurrentUrl();
			if (H_W_url.indexOf("/aarp/member/health-and-wellness.html") <= -1) {
				messages.add("Page Redirected to Wrong URL");
			}
			System.out.println("Page Redirected to Currect URL : " + H_W_url);

		} catch (Exception e) {
			messages.add("Page Redirected to Wrong URL");
		}
	}

	public void Check_Program_Page_Link() throws Exception

	{
		Thread.sleep(7000);
		System.out.println(
				"============= Check Quick Link Section & Click on 'Past Renew Magazine' Program Page link  =============");
		try {

			try {

				WebElement Quick_Header_element = new WebDriverWait(driver, 20)
						.until(ExpectedConditions.visibilityOfElementLocated(
								By.xpath("//h3[@class='unity-type-h3 u-text-bold u-m-b u-text-sentence']")));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Quick_Header_element);

				System.out.println("Quick Link section Header is : " + Quick_Header_element.getText());

			} catch (Exception e) {
				messages.add("Quick Link Header is missing");
			}
			// Click 'Past Renew Magazine' link
			try {
				List<WebElement> PastRenewLink = driver.findElement(By.id("quick-links"))
						.findElements(By.className("hw-quicklinks__item"));
				WebElement PastRenewLinks = PastRenewLink.get(0).findElement(By.className("u-text-center"));
				PastRenewLinks.click();

				System.out.println("Page Redirected to Currect URL : " + driver.getCurrentUrl());

			} catch (Exception e) {
				messages.add("'Past Renew Magazine' link is missing");
			}
		} catch (Exception e) {
			messages.add(" Quick section is missing ");

		}

	}

	public void Check_Program_Page_Title_and_Summary() throws Exception {
		try {
			System.out.println("============= Check Page Title & Summary  =============");
			// check title
			Thread.sleep(7000);
			WebElement PageTitle = driver.findElement(By.id("hw-programs-main-content"))
					.findElement(By.className("hw-programs-container")).findElement(By.tagName("h1"));
			String PastRenew = PageTitle.getText();
			if (PastRenew.equals("Past Issues of Renew Magazine")) {
				System.out.println(PastRenew + " title is displayed.");
			} else {
				Assert.fail("'Past Issues of Renew Magazine' title is not Displaying as per Expected");
			}
		} catch (Exception e) {
			messages.add("'Past Issues of Renew Magazine' title is missing ");
		}
		try {

			// Check summary
			WebElement summary = driver.findElement(By.id("hw-programs-main-content"))
					.findElement(By.className("hw-programs-description"));
			String pageSummary = summary.getText();
			if (!pageSummary.isEmpty()) {
				System.out.println("Summary is - " + pageSummary);
			}
		} catch (Exception e) {
			Assert.fail("'View past issues of Renew mag..' summary is missing.");
		}
	}

	public void Check_Program_Page_Widgets() throws Exception {
		System.out.println("============= Check Widgtes on Program Landing Page  =============");
		try {
			Thread.sleep(7000);

			List<WebElement> RenewWidgets = driver.findElements(By.xpath(
					"//div[@id='hw-programs-main-content']//div[@class='hw-program-content']/div[@class='hw-program-section']"));

			System.out.println("Number of widgets on the page : " + RenewWidgets.size());
			int i = 1;
			for (WebElement Widgets : RenewWidgets) {
				// Check Image
				try {

					WebElement imge = Widgets.findElement(By.className("hw-subprogram-logo"))
							.findElement(By.tagName("img"));
					String src = imge.getAttribute("src");

					((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Widgets);
					verifystatus httpConnection1 = new verifystatus(src);
					if (httpConnection1.testHttpConn() != 200) {
						System.out.println("Widget icon is broken " + src);
					}
				} catch (Exception e) {
					Assert.fail("Widgte is missing ");

				}
				// Check Widget Title
				try {
					WebElement Widgte_txt_element = Widgets.findElement(By.className("hw-program-text"))
							.findElement(By.tagName("h3")).findElement(By.className("hw-program-title"));
					if (Widgte_txt_element.isDisplayed()) {
						System.out.println("Widgte title is: - " + Widgte_txt_element.getText());
					}

				} catch (Exception e) {
					Assert.fail("Widget title is missing");
				}

				// Check description
				try {
					WebElement widget_Desc = Widgets.findElement(By.className("hw-program-text"))
							.findElement(By.className("hw-program-description"));
					String Desc = widget_Desc.getText();
					if (Desc.isEmpty()) {
						messages.add("DESCRIPTION IS MISSING ON THE WIDGET BOX :  " + i);
					} else {
						System.out.println("Widget Description text : " + Desc);
					}
				} catch (Exception e) {
					messages.add("DESCRIPTION IS MISSING ON THE WIDGET BOX " + i);
				}

				// Check CTA link
				try {
					WebElement Widget_link = Widgets.findElement(By.className("hw-program-text"))
							.findElement(By.tagName("a"));
					System.out.println("Widget CTA Button : " + Widget_link.getText());

				} catch (Exception e) {
					messages.add("Widget CTA Button is missing on the widget box :  " + i);
				}

				i++;
				System.out.println("---------------------------------------------------");
			}
		} catch (Exception e) {
			Assert.fail("abc.");
		}
	}

	public void wait_for_the_presence_of_dashboard_body_and_locate_banner() {
		WebElement dashboard_body = new WebDriverWait(driver, 50)
				.until(ExpectedConditions.visibilityOfElementLocated(By.className("hw-hero-container")));

	}

	public void closes_feedback_window() throws Exception {
		Thread.sleep(5000);

		try {
			driver.switchTo().frame("IPerceptionsEmbed");
			System.out.println("Switch works");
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
