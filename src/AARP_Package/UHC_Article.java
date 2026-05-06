package AARP_Package;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;

public class UHC_Article {

	WebDriver driver;
	List<String> messages = new ArrayList<String>();
	String dispMessage = "";

	@BeforeTest
	public void setUp() throws Exception {

		// System.setProperty("webdriver.gecko.driver",
		// "D:\\workspace\\AARP_demo\\geckodriver.exe");
		// System.setProperty("webdriver.chrome.driver",
		// "D:\\workspace\\AARP_demo\\chromedriver.exe");

		// driver = new ChromeDriver();
		driver = new FirefoxDriver();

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
	public void Check_for_UHC_Article_Container() throws Exception {

		wait_for_the_presence_of_dashboard_body_and_locate_banner();

		Check_for_UHC_Article();
	}

	@Test(priority = 3)
	public void Check_for_UHC_Result_Page_Contents() throws Exception {

		verifies_title_of_the_resulting_page_is_not_Error_Page();

		verifies_Average_rating_on_Featured_Article_Page();

		verifies_title_on_UHC_Article_Page();

		Check_right_rail_LC_Section();

		Check_right_rail_Widgets();

	}

	public void check_sign_in() throws Exception {

		Thread.sleep(3000);
		// System.out.println("========== Check Sign in form Heading ==========");

		// String random_user = "q2_jun_aarp0070";

		// String random_user = "q2_jun_uhc0006";

		String random_user = "q2_jun_aarp0020";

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
			Thread.sleep(3000);
			SignInButton.click();

		} catch (Exception e) {
			messages.add("SignIn Button is Missing  " + driver.getCurrentUrl());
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

			((JavascriptExecutor) driver).executeScript("window.scrollTo(0," + Continue_button.getLocation().y + ")");
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", Continue_button);

			Continue_button.click();

			// For Chrome

			// Continue_button.submit();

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

			Thread.sleep(10000);
			WebElement Tab_hw = new WebDriverWait(driver, 20)
					.until(ExpectedConditions.visibilityOfElementLocated(By.id("healthwellness_4")));
			String HW_Tab_text = Tab_hw.getText();
			if (HW_Tab_text.equals("HEALTH & WELLNESS")) {
				System.out.println(HW_Tab_text + " tab is Present");
			} else {
				System.out.println("HEALTH & WELLNESS tab is not Present");
			}
			Thread.sleep(5000);
			closes_feedback_window();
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

	public void Check_for_UHC_Article() throws Exception {

		Thread.sleep(7000);
		System.out.println("============= Check for UHC Article =============");
		try {

			WebElement Sub_Hero_List1 = new WebDriverWait(driver, 20)
					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='sub-hero-section']")));

			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Sub_Hero_List1);

			WebElement Sub_Hero_List2 = new WebDriverWait(driver, 20).until(
					ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='sub-hero-section']/div[1]")));

			String src1 = "";
			try {
				WebElement Button_element_CTA = Sub_Hero_List2.findElement(By.tagName("article"))
						.findElement(By.tagName("a"));

				src1 = Button_element_CTA.getAttribute("href");

				verifystatus httpConnection1 = new verifystatus(src1);
				if (httpConnection1.testHttpConn() != 200) {
					messages.add(" CTA link for UHC Container is broken " + src1);

				} else {
					driver.navigate().to(src1);
				}
			} catch (Exception e) {
				messages.add(" CTA link for UHC container 1 is missing " + src1);
			}

		} catch (Exception e) {
			System.out.println(" Sub hero section is missing ");

		}
	}

	public void verifies_title_of_the_resulting_page_is_not_Error_Page() throws Exception {
		String title = driver.getTitle();
		if (title.equals("Error Page") || driver.getTitle().equals("404")) {
			AssertJUnit.fail("UHC PAGE IS SHOWING ERROR PAGE");
		}
	}

	public void verifies_Average_rating_on_Featured_Article_Page() throws Exception {

		System.out.println("=========== Check AVERAGE RATING STARS ===========");
		Thread.sleep(5000);
		// List <WebElement> rating =
		// driver.findElement(By.className("hl-box-rating")).findElement(By.id("hl-rating")).findElements(By.tagName("li"));

		WebElement Sub_Hero_List2 = new WebDriverWait(driver, 20)
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@id='hl-rating']")));
		List<WebElement> rating = driver.findElement(By.className("hl-box-rating")).findElement(By.id("hl-rating"))
				.findElements(By.tagName("li"));

		if (rating.size() != 4) {
			AssertJUnit.fail("AVERATE RATING STARS IS MISSING ON THE FC ARTICLE PAGE OR SOME PROBLEM WITH IT!!!");
		} else {
			System.out.println("Rating Star is displaying");
		}

	}

	public void verifies_title_on_UHC_Article_Page() throws Exception {
		Thread.sleep(3000);
		System.out.println("=========== Check UHC Page Heading ===========");
		WebElement ArticlePage_Element = new WebDriverWait(driver, 20)
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[@class='hw-header-h1']")));

		String title = ArticlePage_Element.getText();
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", ArticlePage_Element);

		System.out.println("UHC Page title is >>> " + title);
		if (title.isEmpty()) {
			AssertJUnit.fail("UHC Page title IS MISSING!!");
		}
	}

	public void Check_right_rail_LC_Section() throws Exception {
		Thread.sleep(3000);
		System.out.println("=========== Check Right Rail LC Section ===========");
		try {
			WebElement Right_rail_LC = new WebDriverWait(driver, 20).until(
					ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='hw-topic-container']")));

			try {
				WebElement LC_title = Right_rail_LC.findElement(By.tagName("h2"));
				System.out.println("Right rail learnig center section title is " + LC_title.getText());
			} catch (Exception e) {
				System.out.println("Right Rail Learnig Center title  is missing " + e.toString());
			}

			try {
				List<WebElement> Right_rail_LC_List = driver
						.findElements(By.xpath("//ul[@class='hw-topic-list-ul']/li"));
				System.out.println("Total " + Right_rail_LC_List.size() + " number of LC links are available  ");
			} catch (Exception e) {
				System.out.println("LC Article links are missing " + e.toString());
			}

			try {
				WebElement Show_ALL_btn_Element = new WebDriverWait(driver, 20).until(ExpectedConditions
						.visibilityOfElementLocated(By.xpath("//button[@class='hw-topic-showAll hw-focus-element']")));
				System.out.println(Show_ALL_btn_Element.getText() + " button is displaying");

			} catch (Exception e) {
				System.out.println("Show All Button is missing " + e.toString());
			}

		} catch (Exception e) {
			System.out.println("Right Rail Learnig Center section is missing " + e.toString());
		}
	}

	public void Check_right_rail_Widgets() throws Exception {
		System.out.println("=========== Check Right Rail Widget ===========");
		try {
			Thread.sleep(3000);
			WebElement entry = new WebDriverWait(driver, 20).until(
					ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='hw-programs-container']")));
			List<WebElement> widgets = entry.findElements(By.className("hw-widget"));
			int i = 1;

			for (WebElement widget : widgets) {
				WebElement title = null;
				try {
					Thread.sleep(3000);
					title = widget.findElement(By.className("hw-widgetTitle"));
					((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", title);
					System.out.println("Widget: " + i + " is : " + title.getText().trim()); // assert on title as well

				} catch (Exception e) {
					messages.add("Title is missing for widget1 -  " + i);
				}

				try {
					WebElement Description = widget.findElement(By.className("hw-widgetDescription"));
					String Desc = Description.getText();
					if (Desc.isEmpty()) {
						messages.add("DESCRIPTION IS MISSING ON THE WIDGET BOX :  " + i);
					} else {
						System.out.println("Widget Description text : " + Desc);
					}
				} catch (Exception e) {
					messages.add("DESCRIPTION IS MISSING ON THE WIDGET BOX " + i);
				}

				try {

					WebElement Image = widget.findElement(By.className("hw-widgetImageContainer"))
							.findElement(By.tagName("img"));
					if (Image.getAttribute("src").isEmpty()) {
						messages.add("IMAGE IS MISSING ON THE WIDGET BOX :  " + i);
					} else {
						System.out.println("IMAGE SRC : " + Image.getAttribute("src"));
					}
				} catch (Exception e) {
					messages.add("IMAGE IS MISSING ON THE WIDGET BOX :  " + i);
				}

				try {
					WebElement a_tag = widget
							.findElement(By.xpath("//div[@class='hw-widget'][" + i + "]//div[@class='hw-widgetLink']"));
					System.out.println("Widget CTA Button : " + a_tag.getText());
				} catch (Exception e) {
					messages.add("Widget CTA Button is missing on the widget box :  " + i);
				}

				// CHECK ON HOVER - REVERSE COLORS
				try {
					WebElement we = widget.findElement(By.className("hw-widgetLink")).findElement(By.tagName("a"));
					System.out.println("Button Background color : " + we.getCssValue("background-color"));
					Actions action = new Actions(driver);
					action.moveToElement(we).perform();
					Thread.sleep(2000);
					String value_Hover = we.getCssValue("background-color");
					System.out.println("'ON HOVER - REVERSE COLORS' IS WORKING COLOR :" + value_Hover);
					if (!value_Hover.equals("rgba(28, 68, 153, 1)") && !value_Hover.equals("rgb(28, 68, 153)")) {
						messages.add("'VIEW ALL' BUTTON COLOR IS NOT CHANGED ON HOVER THE BUTTON " + value_Hover);
					}

				} catch (Exception e) {
					messages.add("CTA button link is missing  ");
				}

				System.out.println("---------------------------------------");
				i++;
			}
		} catch (Exception e) {
			messages.add("Right Rail Program widget is missing.");
		}

		if (messages.size() > 0) {
			for (String msg : messages) {
				dispMessage = dispMessage + msg + "\n";
			}
		}
		AssertJUnit.assertTrue(dispMessage, dispMessage == "");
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
