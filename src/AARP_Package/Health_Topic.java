package AARP_Package;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Health_Topic {
	WebDriver driver;
	List<String> messages = new ArrayList<String>();
	String dispMessage = "";

	@BeforeTest
	public void setUp() throws Exception {
	 System.setProperty("webdriver.gecko.driver", "D:\\workspace\\AARP_demo\\geckodriver.exe");
	//	System.setProperty("webdriver.chrome.driver", "D:\\workspace\\AARP_demo\\chromedriver.exe");

	//	driver = new ChromeDriver();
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
	public void Check_Health_Topic() throws Exception {

		wait_for_the_presence_of_dashboard_body_and_locate_banner();

		// Check Health Topic Section
		Check_Health_Topic_section();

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
			/*WebElement Check_Box = MainForm.findElement(By.id("remembermydevice"));
			Thread.sleep(2000);
			Check_Box.click();*/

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
			// WebElement Tab_hw = driver.findElement(By.xpath("id(\"healthwellness_3\")"));
			// closes feedback window
			closes_feedback_window();

			Thread.sleep(2000);
			WebElement Tab_hw = new WebDriverWait(driver, 20)
					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@id='healthwellness_4']")));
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


	
	public void Check_Health_Topic_section() throws Exception {
		Thread.sleep(7000);
		System.out.println("============= Check Health Topic Section =============");
		
		try {

			WebElement Health_Topic_element = new WebDriverWait(driver, 20).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[@id='health_topics']")));

			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Health_Topic_element);

			System.out.println("Health Topic section Header : " + Health_Topic_element.getText());

		} catch (Exception e) {
			System.out.println("Health Topic Header is missing");
			
		}
		System.out.println("----------------------------------------");
		
		try {

			WebElement Health_Topic_View_element = new WebDriverWait(driver, 20).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@class='u-color-white']")));

			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Health_Topic_View_element);

			String View_All_SRC = Health_Topic_View_element.getAttribute("href");
			System.out.println("Health Topic View all link is present & redirect to : " + View_All_SRC);

		} catch (Exception e) {
			System.out.println("Health Topic View all text is missing");
			
		}
		System.out.println("----------------------------------------");
		
		try {

		//	List<WebElement> Health_Topic_List = driver.findElements(By.xpath("//div[@class='sub-hero-section']/div"));
			List<WebElement> Health_Topic_List = driver.findElements(By.xpath("//div[@id='health-topics-swiper']/div[@class='hw-carousel__item hw-carousel__item--four']"));
			WebElement Health_Topic_List1 = new WebDriverWait(driver, 20)
					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='health-topics-swiper']/div[1]")));

			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Health_Topic_List1);

			System.out.println("Number of Health Topic container : " + Health_Topic_List.size());
			System.out.println("----------------------------------------");
			
			int i = 1;
			for (WebElement nav : Health_Topic_List) {

				WebElement Health_Topic_List2 = new WebDriverWait(driver, 20).until(ExpectedConditions
						.visibilityOfElementLocated(By.xpath("//div[@id='health-topics-swiper']/div[" + i + "]")));
				try {
					/*
					 * WebElement Sub_Hero_List2 = new WebDriverWait(driver, 20)
					 * .until(ExpectedConditions.visibilityOfElementLocated(By.
					 * xpath("//div[@class='sub-hero-section']/div[contains(@class, 'o-grid__item o-grid__item-12 o-grid__item-4@md ')]"
					 * )));
					 */

					
					WebElement Health_Topic_Img_element = Health_Topic_List2.findElement(By.tagName("article"))
							.findElement(By.tagName("img"));
					
					Dimension Health_Topic_Image_dimension = Health_Topic_Img_element.getSize();

					System.out.println("Health Topic Image height >> " + Health_Topic_Image_dimension.getHeight()
							+ " & width >> " + Health_Topic_Image_dimension.getWidth());
				
					((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Health_Topic_Img_element);
					String src = Health_Topic_Img_element.getAttribute("src");
					verifystatus httpConnection1 = new verifystatus(Health_Topic_Img_element.getAttribute("src"));
					if (httpConnection1.testHttpConn() != 200) {
						
						System.out.println(" Health Topic image  " + i + " is broken " + src);
					}
					System.out.println("Health Topic " + i + " Image Src is - " + src);
				} catch (Exception e) {
				
					System.out.println(" Health Topic  " + i + " image is missing ");
				}

				try {

					WebElement Heading_txt_element = Health_Topic_List2.findElement(By.tagName("article"))
							.findElement(By.tagName("h3"));
					System.out.println("Heading of Health Topic " + i + " is " + Heading_txt_element.getText());
				} catch (Exception e) 
				{
					System.out.println("Heading of Health Topic " + i + " is missing ");
				}
				
				try {
					WebElement description_txt_element = Health_Topic_List2.findElement(By.tagName("article")).findElement(By.tagName("p"));
					System.out.println("Description of Health Topic " + i + "is " + description_txt_element.getText());
				} catch (Exception e) {
					messages.add("Description of Health Topic " + i + " is missing ");
				}
				
				
				
				String src1 = "";
				try {
					WebElement Button_element_CTA = Health_Topic_List2.findElement(By.tagName("article")).findElement(By.className("c-card__footer")).findElement(By.tagName("a"));
					System.out.println("CTA text of Container " + i + " is :" + Button_element_CTA.getText());

					src1 = Button_element_CTA.getAttribute("href");

					System.out.println("CTA link for Container " + i + " is :" + src1);
					verifystatus httpConnection1 = new verifystatus(src1);
					if (httpConnection1.testHttpConn() != 200) {
						messages.add(" CTA link for Container " + i + " is broken " + src1);

					} else {
						driver.navigate().to(src1);
						Thread.sleep(10000);
						WebElement ArticlePage_Element = null;
						try {
							
							driver.switchTo().frame(2);
					
							ArticlePage_Element = new WebDriverWait(driver, 20).until(ExpectedConditions.visibilityOfElementLocated(By.id("HwMain")));
									
							WebElement ArticlePage_Element1 =  ArticlePage_Element.findElement(By.id("HwColumnContent")).findElement(By.id("HwContentWrapper")).findElement(By.id("HwContentTitle"));
													
							((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",
									ArticlePage_Element1);
									
												
							String Title = ArticlePage_Element1.getText();
							System.out.println("Link redirect to the "+ Title + " Page");
							driver.switchTo().defaultContent();
						} catch (Exception e) {
							System.out.println("Page Contents are not loading: " + e.toString());
						}

						driver.navigate().to("https://stage-medicare.uhc.com/retiree/member/health-and-wellness.html");
						Thread.sleep(3000);

					}

				} catch (Exception e) {
					messages.add(" CTA link for container " + i + " is missing " + src1);
				}
				i++;
				System.out.println("---------------------------------------------------");
			}
		} catch (Exception e) {
			messages.add(" Health topics section is missing ");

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
