package AARP_Package;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import javax.swing.tree.ExpandVetoException;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Right_Rail {
	

	WebDriver driver;
	List<String> messages = new ArrayList<String>();
	String dispMessage = "";

	
	@BeforeTest
	public void setUp() throws Exception {
	 //System.setProperty("webdriver.gecko.driver", "D:\\workspace\\AARP_demo\\geckodriver.exe");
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
	public void Check_Right_Rail() throws Exception {

		wait_for_the_presence_of_dashboard_body_and_locate_banner();

		// Check Sub Hero Section
		Check_Right_Rail_section();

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

		//String random_user = "q2_jun_aarp0070";
		String random_user = "q4_RTO_10027";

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

			//((JavascriptExecutor) driver).executeScript("window.scrollTo(0," + Continue_button.getLocation().y + ")");
			//((JavascriptExecutor) driver).executeScript("arguments[0].click();", Continue_button);

			//Continue_button.click();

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
			else
			{
			System.out.println("Page Redirected to Currect URL : " + H_W_url);
			}
		} catch (Exception e) {
			messages.add("Page Redirected to Wrong URL");
		}
	}

	
	public void Check_Right_Rail_section() throws Exception {
		
		Thread.sleep(7000);
		System.out.println("============= Check Right Rail Section =============");
		try {
			
			Cookie Memberhasreward = driver.manage().getCookieNamed("MemberHasRewards");
			System.out.println("Member has Rewards Value: " + Memberhasreward.getValue());
			String rewardhas = Memberhasreward.getValue();
			
						List<WebElement> Right_rail_List = new WebDriverWait(driver, 20)
					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='o-grid__item-12 o-grid__item-3@lg hw-hero-container__aside u-d-none u-d-block@lg']"))).findElements(By.tagName("article"));

			System.out.println("Number of right rail Articles : " + Right_rail_List.size());
			int i = 1;
 
		// MemberHasNovu=yes
					
		for(WebElement nav : Right_rail_List) {
				Thread.sleep(3000);
				/*WebElement Right_rail_List1 = driver.findElement(By.xpath(
						"//div[@class='o-grid__item-12 o-grid__item-3@lg hw-hero-container__aside u-d-none u-d-block@lg']/article["+i+"]"));*/
				
				WebElement Right_rail_List1 = new WebDriverWait(driver, 20)
						.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
								"//div[@class='o-grid__item-12 o-grid__item-3@lg hw-hero-container__aside u-d-none u-d-block@lg']/article["+i+"]")));
				
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Right_rail_List1);
					
		     	if( rewardhas.equals("Y"))
				{
				try {
					WebElement Heading_img_element = Right_rail_List1.findElement(By.tagName("img"));
					
					String src = Heading_img_element.getAttribute("src");
					verifystatus httpConnection1 = new verifystatus(Heading_img_element.getAttribute("src"));
					if (httpConnection1.testHttpConn() != 200) {
						System.out.println(" Reward Widget Image  is broken " + src);
					}
					else
					{
					System.out.println(" Reward Widget Image Src is - " + src);
					}
					
					rewardhas = "N";								
				} catch (Exception e) {
					System.out.println("Reward Widget is missing for reward user");
				}
				}
				
				
		     try {
					WebElement Heading_txt_element = Right_rail_List1.findElement(By.tagName("h3"));
					System.out.println("Heading of Right Rail section - " + i + Heading_txt_element.getText());
				} catch (Exception e) {
					messages.add("Right Rail section " + i + " Heading is missing");
				}
				try {
					WebElement description_txt_element = Right_rail_List1.findElement(By.tagName("p"));
					System.out.println("Description of Right Rail - " + description_txt_element.getText());
				} catch (Exception e) {
					messages.add("Right Rail section " + i + " description is missing");
				}
				try {
					WebElement Button_element_CTA = Right_rail_List1.findElement(By.tagName("a"));
					System.out.println("CTA text is : " + Button_element_CTA.getText());

					String src1 = Button_element_CTA.getAttribute("href");

					System.out.println("CTA link : " + src1);
					verifystatus httpConnection1 = new verifystatus(src1);
					if (httpConnection1.testHttpConn() != 200) {
										
						System.out.println(" CTA link is broken " + src1);
					}
					else
					{
						
						driver.navigate().to(src1);
						Thread.sleep(4000);
						WebElement ArticlePage_Element = null;
						closes_feedback_window();
						try {
										
							ArticlePage_Element = new WebDriverWait(driver, 20).until(ExpectedConditions
									.visibilityOfElementLocated(By.xpath("//h1[@class='hw-header-h1']")));
							
							((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",
									ArticlePage_Element);
							System.out.println("Article page contents are loading and title text is : "
									+ ArticlePage_Element.getText());
						} catch (Exception e) {
							System.out.println("Page Contents are missing : " + e.toString());
						}

						driver.navigate().back();
						Thread.sleep(3000);

					}
					
					
				} catch (Exception e) {
					
					System.out.println("Right Rail section " + i + " CTA is missing" );
				}
				i++;
				System.out.println("---------------------------------------------------");
			}

		} catch (Exception e) {
			
			System.out.println("Right Rail section is missing" + e.toString());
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
