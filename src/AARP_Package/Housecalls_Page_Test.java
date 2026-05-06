package AARP_Package;

import org.testng.Assert;
import org.testng.AssertJUnit;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.gargoylesoftware.htmlunit.javascript.host.media.webkitMediaStream;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import AARP_Package.verifystatus;
import AARP_Package.common;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.TimeUnit;

public class Housecalls_Page_Test {
	WebDriver driver;
	// WebElement email_invite;
	// Set Handles;
	// Set Handles_1;
	List<WebElement> icon;
	String URL = "https://www.uhchousecalls.com";
	List<String> messages = new ArrayList<String>();

	String dispMessage = "";

	@BeforeTest

	public void setUp() throws Exception {

		System.setProperty("webdriver.chrome.driver", "D:\\workspace\\AARP_demo\\chromedriver.exe");

		driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get(URL);

	}

	@Test(priority = 1)
	public void Test_Housecalls_Page() throws Exception {
		User_goes_to_the_housecall_URL();
		Check_housecalls_header_section();
		Check_Hero_Image();
		Check_Say_hello_to_HouseCalls();
	}

	@Test(priority = 2)
	public void Test_Center_Content() throws Exception {

		Yearly_Checkup_container();
		Check_easy_steps_section();
		Check_Title_All_in_the_convenience_of_your_own_home();
		Check_Content_of_All_in_the_convenience();
		Check_Ready_to_open_the_door_section();
		Check_Less_travel_time_section();
		Check_Meet_our_medical_staff_section();
		Check_Schedule_today_section();
		Check_feedback_section();
		Check_content_below_feedback_section();
	}

	@Test(priority = 3)
	public void Test_Footer_Content() throws Exception {
		Check_Footer_links();
		Check_Top_Button();
	}

	public void User_goes_to_the_housecall_URL() throws Exception {
		try {

			String Redirect_url = "https://www.uhchousecalls.com/content/house-calls/en/UHCHouseCalls.html";
			String Housecall_url = driver.getCurrentUrl();

			if (Housecall_url.equals(Redirect_url)) {
				System.out.println("Page Redirected to Currect URL : " + Housecall_url);
			} else {
				Assert.fail("Page Redirected to wrong URL : " + Housecall_url);
			}
		} catch (Exception e) {
			messages.add("Page Redirected to Wrong URL");
		}
		System.out.println("------------------");
	}

	public void Check_housecalls_header_section() throws Exception {
		try {

			WebElement header = driver.findElement(By.id("pageHeader")).findElement(By.className("navbar-fixed-top"));

			// check UHC logo from Header
			try {
				WebElement logo = header.findElement(By.className("container"))
						.findElement(By.className("navbar__logo"));
				if (logo.isDisplayed()) {
					System.out.println("UHC Logo is displayed in Header.");
				}

			} catch (Exception e) {
				Assert.fail("UHC Logo is missing in Header");
			}
			// check FAQs Link from Header
			try {
				WebElement faqLink = header.findElement(By.className("container"))
						.findElement(By.className("nav-link"));
				if (faqLink.isDisplayed()) {
					System.out.println("FAQs Link is displayed in Header.");

					String href = faqLink.getAttribute("href");
					verifystatus httpConnection1 = new verifystatus(href);
					int status = httpConnection1.testHttpConn();
					if (httpConnection1.testHttpConn() != 200) {
						messages.add("FAQs Link is broken " + href);
					}

				}
			} catch (Exception e) {
				Assert.fail("FAQs Link is missing in Header");
			}
		} catch (Exception e) {
			Assert.fail("Header is missing on Housecall Page.");
		}
		System.out.println("------------------");
	}

	public void Check_Hero_Image() throws Exception {
		try {
			WebElement heroimage = driver.findElement(By.id("mainContent")).findElement(By.className("hero"))
					.findElement(By.id("hero"));
			if (heroimage.isDisplayed()) {
				System.out.println("Hero image is displayed on Housecall Page.");
			}

		} catch (Exception e) {
			Assert.fail("Hero image is missing on Housecall Page");
		}
		System.out.println("------------------");
	}

	public void Check_Say_hello_to_HouseCalls() throws Exception {
		try {
			WebElement SayHello = driver.findElement(By.id("mainContent"))
					.findElement(By.className("backgroundContainerV2")).findElement(By.tagName("h2"));
			String sayHello = SayHello.getText();
			if (sayHello.equals("Say hello to HouseCalls")) {
				System.out.println("Below hero image " + sayHello + " title is displayed.");
			} else {
				Assert.fail("Below Hero image 'Say hello to HouseCalls' title is not Displaying as per Expected");
			}
		} catch (Exception e) {
			Assert.fail("'Say hello to HouseCalls' title is missing");
		}
		System.out.println("------------------");
	}

	public void Yearly_Checkup_container() throws Exception {
		try {
			List<WebElement> containers = driver.findElement(By.className("column-control-responsive"))
					.findElement(By.className("container")).findElement(By.className("row"))
					.findElements(By.className("col-sm-6"));

			// Yearly Checkup Information
			try {
				WebElement checkhup = containers.get(0).findElement(By.className("column0"))
						.findElement(By.className("section-header__wrapper"));
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", checkhup);
				// Thread.sleep(3000);
				if (checkhup.isDisplayed()) {
					System.out.println("Checkup information is displayed on Housecall Page.");
				}
			} catch (Exception e) {
				Assert.fail("Checkup information is missing on Housecall Page");
			}

			// Video Section
			try {
				WebElement videoSection = containers.get(1).findElement(By.className("column1"))
						.findElement(By.className("video__media"));
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", videoSection);
				// Thread.sleep(3000);
				if (videoSection.isDisplayed()) {
					System.out.println("Video Container is displayed on Housecall Page.");
				}
				// Check '2:00 | See what to expect from a HouseCalls visit' text below the
				// video
				try {
					WebElement description_txt_element = videoSection.findElement(By.className("video__drawer"));
					System.out.println("Text below the video is: - " + description_txt_element.getText());
				} catch (Exception e) {
					Assert.fail("Text below the video is missing.");
				}
				// Check Show Transcript
				try {
					WebElement Show_description_link = videoSection.findElement(By.className("toggle-showTranscript"));
					System.out.println("'Show Transcript' link is displayed");
					Show_description_link.click();
					WebElement TranscriptContent = driver
							.findElement(By.className("video__content__transcript--content"));
					if (TranscriptContent.isDisplayed()) {
						System.out.println("'Show Transcript' link is clickable and transcript is displayed");
					}
				} catch (Exception e) {
					Assert.fail("'Show Transcript' link is missing.");
				}
			} catch (Exception e) {
				Assert.fail("Video Container is missing on Housecall Page");
			}

		} catch (Exception e) {
			Assert.fail("Checkup information & Video Container sections are missing on Housecall Page");
		}
		System.out.println("------------------");
	}

	public void Check_easy_steps_section() throws Exception {
		try {
			WebElement easySteps = driver.findElement(By.className("benefits-wrapper"))
					.findElement(By.className("hc-flex__flex-1"));
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", easySteps);
			// Check '3 easy steps' title
			try {
				WebElement easyTitle = easySteps.findElement(By.className("benefits__heading"))
						.findElement(By.tagName("h2"));

				if (easyTitle.isDisplayed()) {
					System.out.println("Section title is: - " + easyTitle.getText());
				}
			} catch (Exception e) {
				Assert.fail("'3 easy steps' title is missing");
			}

			// Check '3 easy steps' section icon, title and summary
			try {
				List<WebElement> containers = easySteps.findElement(By.className("hc-flex__row"))
						.findElements(By.className("benefits__tile"));
				System.out.println("Number of widgets in '3 easy steps' section : " + containers.size());
				int i = 1;
				for (WebElement widgets : containers) {
					try {
						WebElement Heading_txt_element = widgets.findElement(By.className("hc-flex__column"))
								.findElement(By.tagName("h4"));
						System.out.println("Title of widget - " + Heading_txt_element.getText());
					} catch (Exception e) {
						Assert.fail("Widget title is missing");
					}
					try {
						WebElement description_txt_element = widgets.findElement(By.className("benefits__body"));
						System.out.println("Description of widget - " + description_txt_element.getText());
					} catch (Exception e) {
						messages.add("Widget description is missing");
					}
					try {
						String src = widgets.findElement(By.className("benefits__icon--container"))
								.findElement(By.tagName("img")).getAttribute("src");
						verifystatus httpConnection1 = new verifystatus(src);
						if (httpConnection1.testHttpConn() != 200) {
							System.out.println("Widget icon is broken " + src);
						}

					} catch (Exception e) {
						Assert.fail("Widget icon is missing");
					}
					i++;
					System.out.println("---------------------------------------------------");
				}

			} catch (Exception e) {
				Assert.fail("Checkup information is missing on Housecall Page");
			}
		} catch (Exception e) {
			Assert.fail("'3 easy steps' section is missing");
		}
		System.out.println("------------------");
	}

	public void Check_Title_All_in_the_convenience_of_your_own_home() throws Exception {
		try {
			WebElement richtext = driver.findElement(By.id("mainContent")).findElement(By.id("par-richtext"))
					.findElement(By.tagName("h2"));
			if (richtext.isDisplayed()) {
				System.out.println("Title of section is - " + richtext.getText());
			}

		} catch (Exception e) {
			Assert.fail("'All in the convenience of your own home' title is missing.");
		}
		System.out.println("------------------");
	}

	public void Check_Content_of_All_in_the_convenience() throws Exception {
		try {
			WebElement convenienceSection = driver.findElement(By.id("mainContent"))
					.findElement(By.className("flex_image_promo"));
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", convenienceSection);

			// Check Image from the section
			try {
				WebElement promoImage = convenienceSection.findElement(By.className("flex-image-promo__image"));

				if (promoImage.isDisplayed()) {
					System.out.println("Image is displayed in 'All in the convenience of your own home' section.");
				}
			} catch (Exception e) {
				Assert.fail("Image missing in 'All in the convenience of your own home' section.");
			}

			// Check List content from the section
			try {
				WebElement listContent = convenienceSection.findElement(By.id("par-flex_image_promo"));
				String list = listContent.getText();
				if (!list.isEmpty()) {
					System.out.println("Content list is displayed >>> " + list);

				}
			} catch (Exception e) {
				Assert.fail("Content list is missing in 'All in the convenience of your own home' section.");
			}
			// Check contact info from the section
			try {
				WebElement contactInfo = driver.findElement(By.className("click_to_call"))
						.findElement(By.className("click-to-call__mobile"));
				String info = contactInfo.getText();
				if (!info.isEmpty()) {
					System.out.println("Contact info is displayed >>> " + info);

				}
			} catch (Exception e) {
				Assert.fail("Contact info is missing in 'All in the convenience of your own home' section.");
			}
		} catch (Exception e) {
			Assert.fail("'All in the convenience of your own home' section content is missing.");
		}
		System.out.println("------------------");
	}

	public void Check_Ready_to_open_the_door_section() throws Exception {
		// Check title
		try {
			WebElement richtext1 = driver.findElement(By.id("mainContent")).findElement(By.id("bg-parsys-richtext"))
					.findElement(By.tagName("h2"));
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", richtext1);
			if (richtext1.isDisplayed()) {
				System.out.println("Title of section is - " + richtext1.getText());
			}

		} catch (Exception e) {
			Assert.fail("'Ready to open the door to better health?' title is missing.");
		}
		// Check summary
		try {
			WebElement summary = driver.findElement(By.id("bg-parsys-richtext_665673734"));
			if (summary.isDisplayed()) {
				System.out.println("Summary below the title is - " + summary.getText());
			}

		} catch (Exception e) {
			Assert.fail("summary missing below title.");
		}
		// Check 1st Section
		try {
			WebElement FirstsectionContent = driver.findElement(By.xpath(
					"//div[@id='bg-container-/content/house-calls/en/UHCHouseCalls/jcr:content/par/backgroundcontainer']//div[@class='column-control-responsive section']/div[@class='container']/div[@class='row']/div[1]//h3"));
			if (FirstsectionContent.isDisplayed()) {
				System.out.println("1st Section displayed with title - " + FirstsectionContent.getText());
			}
		} catch (Exception e) {
			Assert.fail("1st Section and title is missing");
		}
		// Check 2nd Section
		try {
			WebElement SecondsectionContent = driver.findElement(By.xpath(
					"//div[@id='bg-container-/content/house-calls/en/UHCHouseCalls/jcr:content/par/backgroundcontainer']//div[@class='column-control-responsive section']/div[@class='container']/div[@class='row']/div[2]//h3"));
			if (SecondsectionContent.isDisplayed()) {
				System.out.println("2nd Section displayed with title - " + SecondsectionContent.getText());
			}
		} catch (Exception e) {
			Assert.fail("2nd Section and title is missing.");
		}
		System.out.println("------------------");
	}

	public void Check_Less_travel_time_section() throws Exception {
		try {
			WebElement LessTravelSection = driver.findElement(By.xpath(
					"//main[@id='mainContent']/div[17]/div[@class='bgContainer']//section//div[@class='row']/div//h2"));
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", LessTravelSection);
			if (LessTravelSection.isDisplayed()) {

				System.out.println("Section is displayed with title - " + LessTravelSection.getText());
			}

		} catch (Exception e) {
			Assert.fail("'Less travel time. More face time.' section is missing");
		}
		System.out.println("------------------");
	}

	public void Check_Meet_our_medical_staff_section() throws Exception {
		try {
			WebElement MedicalstaffSection = driver.findElement(By.className("carousel-single"))
					.findElement(By.tagName("h2"));
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", MedicalstaffSection);
			if (MedicalstaffSection.isDisplayed()) {
				System.out.println("Section is displayed with title - " + MedicalstaffSection.getText());
			}

		} catch (Exception e) {
			Assert.fail("'Meet our medical staff' section is missing");
		}
		System.out.println("------------------");
	}

	public void Check_Schedule_today_section() throws Exception {
		try {
			WebElement ScheduletodaySection = driver.findElement(By.xpath(
					"//main[@id='mainContent']/div[21]/div[@class='bgContainer']/div[@class='parsys']//section//div[@class='row']/div"));
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", ScheduletodaySection);
			if (ScheduletodaySection.isDisplayed()) {
				System.out.println("'Schedule today' section is displayed");
			}

		} catch (Exception e) {
			Assert.fail("'Schedule today' section is missing");
		}
		System.out.println("------------------");
	}

	public void Check_feedback_section() throws Exception {
		try {
			WebElement FeedbackSection = driver.findElement(By.id("SiteFeedback"));
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", FeedbackSection);
			if (FeedbackSection.isDisplayed()) {
				System.out.println("Feedback Section is displayed ");
			}

		} catch (Exception e) {
			Assert.fail("Feedback section is missing");
		}
		System.out.println("------------------");
	}

	public void Check_content_below_feedback_section() throws Exception {
		try {
			WebElement contentbelowFeedbackSection = driver.findElement(By.id("par-richtext_659268689"));
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",
					contentbelowFeedbackSection);
			if (contentbelowFeedbackSection.isDisplayed()) {
				System.out.println("Content below Feedback Section is - " + contentbelowFeedbackSection.getText());
			}

		} catch (Exception e) {
			Assert.fail("Content below Feedback section is missing");
		}
		System.out.println("------------------");
	}

	public void Check_Footer_links() throws Exception {
		try {
			List<WebElement> LinkList = driver.findElements(By.xpath(
					"//div[@class='ng-scope']/div//div[@class='legal-bar ng-scope']//ul[@class='footer-links']//li//a"));

			System.out.println("Total no of footer links = " + LinkList.size());
			System.out.println("------------------");
			for (WebElement e : LinkList) {
				String links = e.getAttribute("href");
				verifystatus httpConnection = new verifystatus(links);
				if (httpConnection.testHttpConn() != 200) {
					messages.add("Links are broken from footer " + links);
				}
				System.out.println(e.getText());
			}

		} catch (Exception e) {
			Assert.fail("Footer links are missing on " + driver.getCurrentUrl());
		}
		System.out.println("------------------");
	}

	public void Check_Top_Button() throws Exception {
		try {
			WebElement topbtn = driver.findElement(By.className("footer--global")).findElement(By.className("col-xs-2"))
					.findElement(By.id("footer-button-div"));
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", topbtn);
			if (topbtn.isDisplayed()) {
				topbtn.click();
				System.out.println("'Top' button is clickable and user reached to top of the page.");
			} else {
				Assert.fail("'Top' button is not clicable from footer");
			}
		} catch (Exception e) {
			Assert.fail("'Top' button missing from footer");
		}
		System.out.println("------------------");
	}

}