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

public class Health_Videos {

	WebDriver driver;
	List<String> messages = new ArrayList<String>();
	String dispMessage = "";
	
	@BeforeTest
	public void setUp() throws Exception {
		 System.setProperty("webdriver.gecko.driver", "D:\\workspace\\AARP_demo\\geckodriver.exe");
		 driver = new FirefoxDriver();
		 //	System.setProperty("webdriver.chrome.driver", "D:\\workspace\\AARP_demo\\chromedriver.exe");
		 // driver = new ChromeDriver();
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
	public void Check_Health_Videos() throws Exception {

		wait_for_the_presence_of_dashboard_body_and_locate_banner();

		// Check Health Videos Section
		Check_Health_Videos_section();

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

		String random_user = "q2_jun_aarp0070";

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

	
	public void wait_for_the_presence_of_dashboard_body_and_locate_banner() {
		WebElement dashboard_body = new WebDriverWait(driver, 20)
				.until(ExpectedConditions.visibilityOfElementLocated(By.className("hw-hero-container")));

	}
	
	public void Check_Health_Videos_section() throws Exception {
		Thread.sleep(7000);
		System.out.println("============= Check Health Videos Section =============");
		
		try {

			WebElement Health_Videos_element = new WebDriverWait(driver, 20).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[contains(text(),'Health Videos')]")));

			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Health_Videos_element);

			System.out.println("Health Videos section Header : " + Health_Videos_element.getText());

		} catch (Exception e) {
			System.out.println("Health Videos Header is missing");
			
		}
		
		
		try {

			List<WebElement> Health_Videos_List = driver.findElements(By.xpath("//div[@id='health-videos-swiper']/div[@class='hw-carousel__item u-d-flex u-f-wrap']"));
			WebElement Health_Videos_List1 = new WebDriverWait(driver, 20)
					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='health-videos-swiper']/div[1]")));

			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Health_Videos_List1);

			System.out.println("Number of Health Videos container : " + Health_Videos_List.size());
			int i = 1;
			for (WebElement nav : Health_Videos_List) {

				WebElement Health_Videos_List2 = new WebDriverWait(driver, 20).until(ExpectedConditions
						.visibilityOfElementLocated(By.xpath("//div[@id='health-videos-swiper']/div[" + i + "]")));
				try {
					
					WebElement Health_Videos_Img_element = Health_Videos_List2.findElement(By.tagName("article")).findElement(By.className("c-card__img")).findElement(By.tagName("img"));
					
					Dimension Health_Videos_Image_dimension = Health_Videos_Img_element.getSize();

					System.out.println("Health Videos Image height >> " + Health_Videos_Image_dimension.getHeight()
							+ " & width >> " + Health_Videos_Image_dimension.getWidth());
				
					((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Health_Videos_Img_element);
					String src = Health_Videos_Img_element.getAttribute("src");
					verifystatus httpConnection1 = new verifystatus(Health_Videos_Img_element.getAttribute("src"));
					if (httpConnection1.testHttpConn() != 200) {
					System.out.println(" Health Videos image  " + i + " is broken " + src);
					}
					System.out.println("Health Videos " + i + " Image Src is - " + src);
				} catch (Exception e) {
				
					System.out.println(" Health Videos  " + i + " image is missing ");
				}

				try {

					WebElement Heading_txt_element = Health_Videos_List2.findElement(By.tagName("article")).findElement(By.className("c-card__body")).findElement(By.tagName("h3"));
					System.out.println("Heading of Health Videos " + i + " is " + Heading_txt_element.getText());
				} catch (Exception e) 
				{
					System.out.println("Heading of Health Videos " + i + " is missing ");
				}
				
				try {
					WebElement description_txt_element = Health_Videos_List2.findElement(By.tagName("article")).findElement(By.className("c-card__body")).findElement(By.tagName("p"));
					System.out.println("Description of Health Videos " + i + "is " + description_txt_element.getText());
				} catch (Exception e) {
					messages.add("Description of Health Videos " + i + " is missing ");
				}
				
				
				
				String src1 = "";
				try {
					WebElement Button_element_CTA = Health_Videos_List2.findElement(By.tagName("article")).findElement(By.className("c-card__footer")).findElement(By.tagName("a"));
					System.out.println("CTA text of Container " + i + " is :" + Button_element_CTA.getText());

					src1 = Button_element_CTA.getAttribute("href");

					System.out.println("CTA link for Container " + i + " is :" + src1);
					verifystatus httpConnection1 = new verifystatus(src1);
					if (httpConnection1.testHttpConn() != 200) {
						messages.add(" CTA link for Container " + i + " is broken " + src1);

					} else {
						driver.navigate().to(src1);
						Thread.sleep(10000);
						
						try {
							
							WebElement ArticlePage_Element1 =  driver.findElement(By.xpath("//h1[@class='hw-header']"));
													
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
				
				String src2 = "";
				try {
					System.out.println("----------Check CTA below container----------");
					WebElement Button_element_CTA2 = new WebDriverWait(driver, 20).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='health-videos-swiper']/div["+i+"]/p/a")));
					
					System.out.println("CTA2 text below Container " + i + " is :" + Button_element_CTA2.getText());

					src2 = Button_element_CTA2.getAttribute("href");

					System.out.println("CTA link below Container " + i + " is :" + src2);
					verifystatus httpConnection1 = new verifystatus(src2);
					if (httpConnection1.testHttpConn() != 200) {
						messages.add(" CTA link below Container " + i + " is broken " + src2);

					} else {
						driver.navigate().to(src2);
						Thread.sleep(10000);
						
						try {
							
						System.out.println("Link redirect to "+driver.getTitle()+" page");
						} catch (Exception e) {
							System.out.println("Page Contents are not loading: " + e.toString());
						}

						driver.navigate().to("https://stage-medicare.uhc.com/retiree/member/health-and-wellness.html");
						Thread.sleep(3000);

					}

				} catch (Exception e) {
					messages.add(" CTA link below Container " + i + " is missing " + src2);
				}
				
				i++;
				System.out.println("---------------------------------------------------");
			}
		} catch (Exception e) {
			messages.add(" Health Videos section is missing ");

		}
	}
	

	public void closes_feedback_window() throws Exception {
		Thread.sleep(5000);
		
		try {
			driver.switchTo().frame("IPerceptionsEmbed");
			System.out.println("Switch works");
			WebElement auto = new WebDriverWait(driver, 40)
					.until(ExpectedConditions.visibilityOfElementLocated(By.id("header")));
		
			System.out.println(auto);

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
