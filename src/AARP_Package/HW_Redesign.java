package AARP_Package;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import javax.swing.tree.ExpandVetoException;
import javax.xml.xpath.XPath;
import org.openqa.selenium.By;
import org.openqa.selenium.By.ByTagName;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Navigation;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.server.handler.SwitchToFrame;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class HW_Redesign {

	WebDriver driver;
	List<String> messages = new ArrayList<String>();
	String dispMessage = "";

	@BeforeTest
	public void setUp() throws Exception {
		// System.setProperty("webdriver.gecko.driver", "D:\\workspace\\AARP_demo\\geckodriver.exe");
		System.setProperty("webdriver.chrome.driver", "D:\\workspace\\AARP_demo\\chromedriver.exe");

		 driver = new ChromeDriver();
		//driver = new FirefoxDriver();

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
	public void check_Header_section() throws Exception {

		wait_for_the_presence_of_dashboard_body_and_locate_banner();
		// Check Header section
		Check_Header_section();

	}

//	@Test(priority = 3)
	public void check_Hero_Image() throws Exception {

		wait_for_the_presence_of_dashboard_body_and_locate_banner();

		// Check Hero Image Section
		Check_HeroImage_section();
	}

//	@Test(priority = 4)
	public void check_right_rail() throws Exception {

		wait_for_the_presence_of_dashboard_body_and_locate_banner();

		// Check Right Rail Section
		Check_right_rail_section();

	}

	//@Test(priority = 5)
	public void Check_Sub_Hero() throws Exception {

		wait_for_the_presence_of_dashboard_body_and_locate_banner();

		// Check Sub Hero Section
		Check_Sub_Hero_section();

	}

	@Test(priority = 3)
	public void Check_Quick_Link() throws Exception {

		wait_for_the_presence_of_dashboard_body_and_locate_banner();

		// Check Sub Hero Section
		Check_Quick_Link_section();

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
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", Continue_button);

			Continue_button.click();*/

			// For Chrome

			 Continue_button.submit();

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

	public void Check_HeroImage_section() throws Exception

	{

		Thread.sleep(7000);
		System.out.println("============= Check Hero-Image Section =============");
		try {
			WebElement Hero_Section = new WebDriverWait(driver, 20)
					.until(ExpectedConditions.visibilityOfElementLocated(By.className("hw-hero")));

			try {
				WebElement Hero_Image_element = new WebDriverWait(driver, 20)
						.until(ExpectedConditions.visibilityOfElementLocated(
								By.xpath("//div[@class='hw-hero']/div[@class='hw-hero__img']/img")));

				Dimension Hero_Image_dimension = Hero_Image_element.getSize();

				System.out.println("Hero Image height >> " + Hero_Image_dimension.getHeight() + " & width >> "
						+ Hero_Image_dimension.getWidth());

				if (Hero_Image_dimension.getHeight() != 602 || Hero_Image_dimension.getWidth() != 340) {
					messages.add(" >> HERO IMAGE DIMENSIONS ARE WRONG " + Hero_Image_dimension.toString());
				}

				String src = Hero_Image_element.getAttribute("src");
				verifystatus httpConnection1 = new verifystatus(src);
				if (httpConnection1.testHttpConn() != 200) {
					messages.add("Hero image is broken " + src);
				}
			} catch (Exception e) {
				messages.add("HERO IMAGE is missing");
			}

			// Check the C - Card
			try {

				WebElement C_Card_element = new WebDriverWait(driver, 20)
						.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='c-card']")));
				try {
					WebElement C_Card_Header = new WebDriverWait(driver, 20).until(ExpectedConditions
							.visibilityOfElementLocated(By.xpath("//h3[@id='heroImageContainer_0']")));
					System.out.println("Card Heading text is : " + C_Card_Header.getText());
				} catch (Exception e) {
					messages.add("Crad Heading text is missing");
				}
				try {
					WebElement C_Card_Description = C_Card_element.findElement(By.tagName("p"));
					System.out.println("Description text is: " + C_Card_Description.getText());
				} catch (Exception e) {
					messages.add("Card Description text is missing");
				}
				try {
					WebElement C_Card_Button = new WebDriverWait(driver, 20)
							.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@class='c-button']")));
					System.out.println("Button text is :" + C_Card_Button.getText());

					String src = C_Card_Button.getAttribute("href");

					System.out.println("Button link : " + src);
					verifystatus httpConnection1 = new verifystatus(src);
					if (httpConnection1.testHttpConn() != 200) {
						messages.add(" C- Card Button link is broken " + src);

					}
				} catch (Exception e) {
					messages.add("C- Card button is missing");
				}
			} catch (Exception e) {
				messages.add("Crad inside HERO IMAGE section is missing");
			}

		} catch (Exception e) {
			messages.add("HERO IMAGE section is missing");
		}

	}

	public void Check_right_rail_section() throws Exception

	{

		Thread.sleep(7000);
		System.out.println("============= Check Right Rail Section =============");
		try {
			List<WebElement> Right_rail_List = driver.findElement(By.xpath(
					"//div[@class='o-grid__item-12 o-grid__item-3@lg hw-hero-container__aside u-d-none u-d-block@lg']"))
					.findElements(By.tagName("article"));

			System.out.println("Number of right rail Articles : " + Right_rail_List.size());
			int i = 1;
			for (WebElement nav : Right_rail_List) {
				try {
					WebElement Heading_txt_element = nav.findElement(By.tagName("h3"));
					System.out.println("Heading of Right Rail section - " + i + Heading_txt_element.getText());
				} catch (Exception e) {
					messages.add("Right Rail section " + i + " Heading is missing");
				}
				try {
					WebElement description_txt_element = nav.findElement(By.tagName("p"));
					System.out.println("Description of Right Rail - " + description_txt_element.getText());
				} catch (Exception e) {
					messages.add("Right Rail section " + i + " description is missing");
				}
				try {
					WebElement Button_element_CTA = nav.findElement(By.tagName("a"));
					System.out.println("CTA text is : " + Button_element_CTA.getText());

					String src1 = Button_element_CTA.getAttribute("href");

					System.out.println("CTA link : " + src1);
					verifystatus httpConnection1 = new verifystatus(src1);
					if (httpConnection1.testHttpConn() != 200) {
						messages.add(" CTA link is broken " + src1);

					}
				} catch (Exception e) {
					messages.add("Right Rail section " + i + " CTA is missing");
				}
				i++;
				System.out.println("---------------------------------------------------");
			}

		} catch (Exception e) {
			messages.add("Right Rail section is missing");
		}

	}

	public void Check_Sub_Hero_section() throws Exception

	{

		Thread.sleep(7000);
		System.out.println("============= Check Sub Hero Section =============");
		try {
			List<WebElement> Sub_Hero_List = driver.findElements(By.xpath("//div[@class='sub-hero-section']/div"));
			
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Sub_Hero_List);
			
			System.out.println("Number of Sub Hero container : " + Sub_Hero_List.size());
			int i = 1;
			for (WebElement nav : Sub_Hero_List) {

				try {
					WebElement Sub_Hero_Img_element = nav.findElement(By.tagName("article"))
							.findElement(By.tagName("img"));
					String src = Sub_Hero_Img_element.getAttribute("src");
					verifystatus httpConnection1 = new verifystatus(Sub_Hero_Img_element.getAttribute("src"));
					if (httpConnection1.testHttpConn() != 200) {
						messages.add(" Sub hero image  " + i + "is broken " + src);
					}
					System.out.println("Sub Hero " + i + " Image Src is - " + src);
				} catch (Exception e) {
					messages.add(" Sub hero  " + i + "image is missing ");

				}

				try {

					WebElement Heading_txt_element = nav.findElement(By.tagName("article"))
							.findElement(By.tagName("h3"));
					System.out.println("Heading of Sub Hero " + i + "is " + Heading_txt_element.getText());
				} catch (Exception e) {
					messages.add("Heading of Sub hero " + i + " is missing ");

				}
				try {
					WebElement description_txt_element = nav.findElement(By.tagName("article"))
							.findElement(By.tagName("p"));
					System.out.println("Description of Sub Hero " + i + "is " + description_txt_element.getText());
				} catch (Exception e) {
					messages.add("Description of Sub hero " + i + " is missing ");
				}
				String src1 = "";
				try {
					WebElement Button_element_CTA = nav.findElement(By.tagName("article")).findElement(By.tagName("a"));
					System.out.println("CTA text of Container " + i + " is :" + Button_element_CTA.getText());

					src1 = Button_element_CTA.getAttribute("href");

					System.out.println("CTA link for Container " + i + " is :" + src1);
					verifystatus httpConnection1 = new verifystatus(src1);
					if (httpConnection1.testHttpConn() != 200) {
						messages.add(" CTA link for Container " + i + " is broken " + src1);

					}

				} catch (Exception e) {
					messages.add(" CTA link for container " + i + " is missing " + src1);
				}
				i++;
				System.out.println("---------------------------------------------------");
			}
		} catch (Exception e) {
			messages.add(" Sub hero section is missing ");

		}
	}
	public void Check_Quick_Link_section() throws Exception

	{

		Thread.sleep(7000);
		System.out.println("============= Check Quick Link Section =============");
		try {
			
			
			try {
			
				WebElement Quick_Header_element = new WebDriverWait(driver, 20)
						.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h3[@class='unity-type-h3 u-text-bold u-m-b u-text-sentence']")));

			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Quick_Header_element);

		
			System.out.println("Quick Link section Header : " + Quick_Header_element.getText());
			
			}
			catch (Exception e) {
				messages.add("Quick Link Header is missing");
			}
			
			List<WebElement> Quick_Link_List = driver.findElements(By.xpath("//div[contains(@class, 'hw-quicklinks__item u-bg-blue-light o-cover-link')]"));
			
			
		/*	WebElement Quick_Link_section = driver.findElement(By.xpath("//div[@id='quick-links']"));
			
			List<WebElement> Quick_Link_List = Quick_Link_section.findElements(By.xpath("//div[contains(@class, '//div[@class='hw-quicklinks__item u-bg-blue-light o-cover-link')"));
			*/
						System.out.println("Number of Quick Link container : " + Quick_Link_List.size());
			int i = 1;
			for (WebElement nav : Quick_Link_List) {

				try {
					
				/*	WebElement Quick_Link_Img_element = new WebDriverWait(driver, 20)
							.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("article"))).findElement(By.tagName("span"))
							.findElement(By.tagName("img"));
					*/
					Thread.sleep(4000);
					WebElement Quick_Header_element = new WebDriverWait(driver, 20)
							.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h3[@class='unity-type-h3 u-text-bold u-m-b u-text-sentence']")));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Quick_Header_element);
					WebElement Quick_Link_Img_element = driver.findElement(By.xpath("//div[@class='swiper-wrapper']//div["+i+"]/article/div/a/span/img"));
					
				
					
					/*WebElement Quick_Link_Img_element = nav.findElement(By.tagName("article")).findElement(By.tagName("span"))
							.findElement(By.tagName("img"));
					*/
					Dimension Quick_Link_Image_dimension = Quick_Link_Img_element.getSize();
					
					System.out.println("Quick Link Image height >> " + Quick_Link_Image_dimension.getHeight() + " & width >> "
							+ Quick_Link_Image_dimension.getWidth());

					if (Quick_Link_Image_dimension.getHeight() != 32 || Quick_Link_Image_dimension.getWidth() != 32) {
						messages.add(" >> Quick Link Icon DIMENSIONS ARE WRONG " + Quick_Link_Image_dimension.toString());
					}
										
					String src = Quick_Link_Img_element.getAttribute("src");
					verifystatus httpConnection1 = new verifystatus(Quick_Link_Img_element.getAttribute("src"));
					if (httpConnection1.testHttpConn() != 200) {
						messages.add(" Quick Link Icon  " + i + "is broken " + src);
					}
					else
					{
					System.out.println("Quick Link " + i + " Icon Src is - " + src);
					}
				} catch (Exception e) {
					messages.add(" Quick Link " + i + "image is missing ");

				}

				try {

				//	WebElement Heading_txt_element = nav.findElement(By.tagName("article")).findElement(By.tagName("div")).findElement(By.tagName("a"));
					
					WebElement Heading_txt_element = driver.findElement(By.xpath("//div[@class='swiper-wrapper']//div["+i+"]/article/div/a"));
								
					System.out.println("Quick link " + i + "Heading is : " + Heading_txt_element.getText());
					
				
				} catch (Exception e) {
					messages.add("Heading of Quick link " + i + " is missing ");

				}
				
				String src1 = "";
				try {
					WebElement QuickLink_element_Recirect = driver.findElement(By.xpath("//div[@class='swiper-wrapper']//div["+i+"]/article/div/a"));
					
					src1 = QuickLink_element_Recirect.getAttribute("href");

					System.out.println("Quick link for Container redirect link " + i + " is :" + src1);
					verifystatus httpConnection1 = new verifystatus(src1);
					if (httpConnection1.testHttpConn() != 200) {
						messages.add(" CTA link for Container " + i + " is broken " + src1);
															
					}
					else 
						
					{
						
						if (src1.indexOf("Healthlineu/health/health-wellness-programs-pastissues-renew") == 31) 
						{
										
							System.out.println("Pass Renew page");
							driver.navigate().to(src1);
							Thread.sleep(3000);
							try
							{
							WebElement ArticlePage_Element = new WebDriverWait(driver, 20)
									.until(ExpectedConditions.visibilityOfElementLocated(By.id("hl-hw-subscribe")));
							
							((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", ArticlePage_Element);
							System.out.println("Article page contents are loading");				
							driver.navigate().back();
							Thread.sleep(3000);
							
							
							}
							catch (Exception e) {
								messages.add("Article page contents are missing");
							}
							
							
						} 
						else if (src1.indexOf("Healthlineu/health/health-wellness-programs-quicktipslibrary") == 31) 
						{
						
							System.out.println("Library");
							
							driver.navigate().to(src1);
							Thread.sleep(3000);
							try
							{
											
								WebElement ArticlePage_Element = new WebDriverWait(driver, 20)
										.until(ExpectedConditions.visibilityOfElementLocated(By.id("hl-hw-subscribe")));
								
								((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", ArticlePage_Element);
								System.out.println("Article page contents are loading");				
								driver.navigate().back();
								Thread.sleep(3000);
							
							}
							catch (Exception e) {
								messages.add("Article page contents are missing");
							}
													
						}
						
						else if (src1.indexOf("/health-and-wellness.html?srclink=roadtripreunion") == 35) 
						{
							
							System.out.println("Road trip");
							driver.navigate().to(src1);
							Thread.sleep(3000);
							try
							{
						   System.out.println("Page Redirect to Brain game page");
							driver.navigate().to("https://stage-medicare.uhc.com/retiree/member/health-and-wellness.html");
							Thread.sleep(3000);
							
							
							}
							catch (Exception e) {
								messages.add("Article page contents are missing");
							}
								
							
							
						}
						
						else if (src1.indexOf("Healthlineu/health/health-wellness-programs-recipes-renew") == 31) 
						{
						
							System.out.println("Recipe renew ");
							
							driver.navigate().to(src1);
							Thread.sleep(3000);
							try
							{
							WebElement ArticlePage_Element = new WebDriverWait(driver, 20)
									.until(ExpectedConditions.visibilityOfElementLocated(By.id("hl-hw-subscribe")));
							
							((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", ArticlePage_Element);
							System.out.println("Article page contents are loading");				
							driver.navigate().back();
							Thread.sleep(3000);
							
							
							}
							catch (Exception e) {
								messages.add("Article page contents are missing");
							}
							
						}
						
						else if (src1.indexOf("Healthlineu/health/health-wellness-programs-dryouvideos") == 31) 
						{
							
							System.out.println("Dry video");
							driver.navigate().to(src1);
							Thread.sleep(3000);
							try
							{
							WebElement ArticlePage_Element = new WebDriverWait(driver, 20)
									.until(ExpectedConditions.visibilityOfElementLocated(By.id("hl-hw-subscribe")));
							
							((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", ArticlePage_Element);
							System.out.println("Article page contents are loading");				
							driver.navigate().back();
							Thread.sleep(3000);
							
							
							}
							catch (Exception e) {
								messages.add("Article page contents are missing");
							}
							
							
						}
												
						else if (src1.indexOf("http://renewpositivity.com") == 0) 
						{
							
							System.out.println("Renew Positivity");
							driver.navigate().to(src1);
							Thread.sleep(3000);
							try
							{
							System.out.println("Redirect to " + driver.getTitle()+ " site");
							
							driver.navigate().to("https://stage-medicare.uhc.com/retiree/member/health-and-wellness.html");
							}
							catch (Exception e) {
								messages.add("Article page contents are missing");
							}
							
						}
						
						else if (src1.indexOf("Healthlineu/health/health-wellness-programs-lessons") == 31) 
						{
							
							System.out.println("Program Lesson");
							driver.navigate().to(src1);
							Thread.sleep(3000);
							try
							{
							WebElement ArticlePage_Element = new WebDriverWait(driver, 20)
									.until(ExpectedConditions.visibilityOfElementLocated(By.id("hl-hw-subscribe")));
							
							((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", ArticlePage_Element);
							System.out.println("Article page contents are loading");				
							driver.navigate().back();
							Thread.sleep(3000);
							
							
							}
							catch (Exception e) {
								messages.add("Article page contents are missing");
							}
							
						}
						
						else if (src1.indexOf("Healthlineu/health/healthy-living") == 31) 
						{
							System.out.println("Health Living");
							driver.navigate().to(src1);
							Thread.sleep(3000);
							try
							{
							WebElement ArticlePage_Element = new WebDriverWait(driver, 20)
									.until(ExpectedConditions.visibilityOfElementLocated(By.id("hl-hw-subscribe")));
							
							((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", ArticlePage_Element);
							System.out.println("Article page contents are loading");				
							driver.navigate().back();
							Thread.sleep(3000);
							
							
							}
							catch (Exception e) {
								messages.add("Article page contents are missing");
							}
							
						}	
																		
					}

				} catch (Exception e) {
					messages.add(" CTA link for container " + i + " is missing " + src1);
				}
				i++;
				System.out.println("---------------------------------------------------");
			}
		} catch (Exception e) {
			messages.add(" Quick section is missing ");

		}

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
