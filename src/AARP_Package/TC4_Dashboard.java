package AARP_Package;
import static org.testng.AssertJUnit.assertTrue;
import org.openqa.selenium.*;
import org.openqa.selenium.By.ByXPath;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import AARP_Package.verifystatus;
import org.testng.annotations.Test;


public class TC4_Dashboard {

	  WebDriver driver;
	   // protected WebDriverWait wait = new WebDriverWait(driver, 90);
	    List<String> messages = new ArrayList<String>();
	    String dispMessage = null;
	    WebElement list_Dashboard;
	    String title_LearningCenter;
	    protected WebElement Banner_Dashboard;
	    WebElement LC_Title ;
	    String URL = "https://stage-medicare.uhc.com/?testharness=true";
	   
		
		@BeforeTest
		public void setUp()throws Exception
		{
			//System.setProperty("webdriver.gecko.driver", "D:\\workspace\\AARP_demo\\geckodriver.exe");
			System.setProperty("webdriver.chrome.driver", "D:\\workspace\\AARP_demo\\chromedriver.exe");
	         
			driver = new ChromeDriver();	
		   //driver = new FirefoxDriver();

		   driver.manage().window().maximize();
					
			 driver.get(URL);
		}

		
		@Test(priority=1)
		public void Check_Login_Process() throws Exception
		{
			// check Page Title
			Check_Page_Title();
			
			// Sign in
			Sign_in();
			
			// click HW tab
			click_HW_tab();
								
			//check health and wellness page url
			check_health_and_wellness_page_url(); 		           
		}
		
		 @Test(priority = 2)
			public void Learning_Center_Section()throws Throwable
			{
								
				System.out.println("Scenario:Dashboard Page - Learning Centers");
				
				// Wait for the presence of dashboard body and locate banner
				wait_for_the_presence_of_dashboard_body_and_locate_banner();
				
				//check Title of the "LearningCenter" on Dashboard Page
				check_Title_of_the_LearningCenter_on_Dashboard_Page();
				
				//check Title, Link, Description, font color,font family, font size for Headline and font color, font family, font size for Body text for Learning Centers on Dashboard Page "BLayer"
				check_Title_Link_Description_font_color_font_family_font_size_for_Headline_and_font_color_font_family_font_size_for_Body_text_for_Learning_Centers_on_Dashboard_Page_BLayer();
				
				//Final Assertion
				Final_Assertion();
			}

		
		  public void Final_Assertion()
		  {
		        if (messages.size() > 0) {
		            for (String msg : messages) {
		                dispMessage = dispMessage + msg + "\n";
		            }
		        }
		        assertTrue(dispMessage, dispMessage == null);
		  }
		  
		 public void wait_for_the_presence_of_dashboard_body_and_locate_banner() {
		        WebElement dashboard_body = new WebDriverWait(driver, 20)
		                .until(ExpectedConditions.visibilityOfElementLocated(By
		                        .id("hl-div-threecol-body")));
		        Banner_Dashboard = driver.findElement(By.id("hl-div-threecol-body"))
		                .findElement(By.id("hl-div-threecol-lc"));

		    }
		 public void Check_Page_Title() throws Exception
		 {
				
			 System.out.println("__________User is on Digital 2.0 Login Page__________");
			 System.out.println("========== Check Login Page Title ==========");
				 
				 String expectedPageTitle = "Sign In";
				 String actualPageTitle =  driver.getTitle();
				 System.out.println(actualPageTitle);
				 if (expectedPageTitle.equals(actualPageTitle))
				    {
				        System.out.println(actualPageTitle +" title is displayed on the web page.");
				    }
				 else
				    {
				        System.out.println("Verification Failed - Title should be 'Sign In' instead of " + actualPageTitle);
					}
		}
		   public void Sign_in() throws InterruptedException
			{
			
				Thread.sleep(3000);
			   System.out.println("========== Check Sign in form Heading ==========");
					
		       System.out.println("Login Process Start");
			   WebElement Username = driver.findElement(By.id("username"));	
			   Username.clear();
			   Username.sendKeys("q1_aarp_feb448");

		       WebElement Password = driver.findElement(By.id("password"));
		       Password.clear();
		       Password.sendKeys("Password@1");
		       
		      // WebElement SignInButton = driver.findElement(By.id("sign-in-btn"));
		       
		       	 
		       try 
				{
		   	   WebElement SignInButton = new WebDriverWait(driver, 20).until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-in-btn")));
		       String Signin_button = SignInButton.getText();
		       if(Signin_button.equals("SIGN IN"))
		       {
		       System.out.println("Button text is :"+ Signin_button);
		       }
		       else 
		       {
		       System.out.println("Button text should be 'SIGN IN' instead of :"+ Signin_button);
		       }
		       Thread.sleep(3000);
		       SignInButton.click();
		       Thread.sleep(8000);
		   	//closes feedback window
				closes_feedback_window();
				}
		   	catch (Exception e) 
				{
					messages.add(" SignIn Button is Missing  " + driver.getCurrentUrl());
				}	     		
			}
		    
			public void click_HW_tab() throws InterruptedException
			{
			    try 
						{
				Thread.sleep(8000);
				
				System.out.println("========== Check Health and Wellness tab ==========");
				//WebElement Tab_hw = driver.findElement(By.xpath("id(\"healthwellness_3\")"));
				
				 WebElement Tab_hw = new WebDriverWait(driver, 20).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("id(\"healthwellness_3\")")));
				String HW_Tab_text = Tab_hw.getText();
				if(HW_Tab_text.equals("HEALTH & WELLNESS"))
				{
				System.out.println(HW_Tab_text + " tab is Present");
				}
				else 
				{
				System.out.println("Health & Wellness tab is not Present");	
				}
				Thread.sleep(5000);
				Tab_hw.click();
				}
			  	catch (Exception e) 
						{
							messages.add("Health & Wellness tab is not Present ");
						}	
				}
			
			public void check_health_and_wellness_page_url() throws InterruptedException
			{
				 try 
					{
				Thread.sleep(3000);
				String H_W_url = driver.getCurrentUrl();
				String Expected_url = "https://stage-medicare.uhc.com/aarp/member/health-and-wellness.html";
				
				 if (Expected_url.equals(H_W_url))
				    {
				       System.out.println("Page Redirected to Expected URL : " + H_W_url);
				    }
				 else
				 	{
					 System.out.println("Page Redirected to Wrong URL.");
				 	}
				 
					closes_feedback_window();
				 }
				 catch (Exception e) 
					{
						messages.add("Page Redirected to Wrong URL");
					}	
			}
			
			public void closes_feedback_window() throws Exception
		    {
		        Actions action1 = new Actions(driver);
		        action1.sendKeys(Keys.ESCAPE).build().perform();

		        try {
		            WebElement auto = new WebDriverWait(driver, 40).until(ExpectedConditions.visibilityOfElementLocated(By.id("IPEinvL")));
		            WebElement close = driver.findElement(By.id("IPEinvL")).findElement(By.tagName("map")).findElements(By.tagName("area")).get(1);
		            System.out.println("Feedback Window Found!");
		            close.click();
		            System.out.println("Feedback Window closed!");
		        } catch (Exception e) {
		            System.out.println("THE FEEDBACK WINDOW WAS NOT FOUND!!!");
		        }
		    }
			
			public void check_Title_of_the_LearningCenter_on_Dashboard_Page() throws InterruptedException,IOException
			{

				try {

					Thread.sleep(3000);
					
					LC_Title = driver.findElement(By.className("hw-lc-header"));

					((JavascriptExecutor) driver).executeScript(
							"arguments[0].scrollIntoView(true);", LC_Title);
					
					System.out.println("Contents present  for LC section on Dashboard page  ");

					System.out.println(LC_Title.getText());

					String LC_Title_text = LC_Title.getText();
					System.out.println("Title on Page:- " + LC_Title_text);

					if (!LC_Title_text.equals("LEARNING CENTERS")) {
						messages.add("Title on Page should be 'LEARNING CENTERS', istead of:- "
								+ LC_Title_text
								+ " page url:- "
								+ driver.getCurrentUrl());
					}

				} catch (Exception e) {
					messages.add("LC  Title not present on Dashboard Page, URL:- "
							+ driver.getCurrentUrl());
					driver.switchTo().defaultContent();
				}
			}
			
			
			// For Dashboard Page - Learning Centers
			public void check_Title_Link_Description_font_color_font_family_font_size_for_Headline_and_font_color_font_family_font_size_for_Body_text_for_Learning_Centers_on_Dashboard_Page_BLayer()
					throws InterruptedException , IOException {
				try {
				WebElement LC_Contents_list = new WebDriverWait(driver, 50)
						.until(ExpectedConditions.visibilityOfElementLocated(By
								.xpath(".//div[@class='hl-hw-listContent-lc']")));

				List<WebElement> lclist = LC_Contents_list.findElements(By
						.className("hw-lc-content"));

				System.out.println("Size of the LC list >> " + lclist.size()); // size

				for (int i = 0; i < lclist.size(); i++) {
					WebElement lc = lclist.get(i);
					String Body_text = lc.findElement(By.className("hw-lc-text"))
							.getText();

					System.out.println(Body_text);

					if (Body_text.isEmpty()) {
						messages.add("DESCRIPTION IS MISSING FOR LC BLOCK");
					}

					// CHECK FONT TYPE AND COLOUR FOR HEADLINE

					WebElement Headline = lc.findElement(By.className("hw-lc-title"))
							.findElement(By.tagName("a"));
					System.out.println(Headline.getText());

					String fontColor_Headline = Headline.getCssValue("color");
					System.out.println(fontColor_Headline);

					if (!fontColor_Headline.equals("rgb(0, 61, 161)") && !fontColor_Headline.equals("rgba(0, 61, 161, 1)")) {
						messages.add("FONT COLOUR FOR HEADLINE SHOULD BE ##003DA1" + fontColor_Headline);
					}

					String fontfamily_Headline = Headline.getCssValue("font-family");

					System.out.println(fontfamily_Headline);

					if (!fontfamily_Headline.equals("UHCSansBold"))
					{
						messages.add("FONT FAMILY FOR HEADLINE SHOULD BE 'UHCSansBold' "
								+ fontfamily_Headline);
					}

					String fontsize_Headline = Headline.getCssValue("font-size");

					System.out.println(fontsize_Headline);

					if (!fontsize_Headline.equals("18px")) {
						messages.add("FONT SIZE FOR HEADLINE SHOULD BE '18px' "
								+ fontsize_Headline);

					}
					// CHECK FONT TYPE AND COLOUR FOR BODY
					WebElement description = lc.findElement(By.className("hw-lc-text"));

					System.out.println(description.getText());
					String fontColor = description.getCssValue("color");
					System.out.println(fontColor);

					if (!fontColor.equals("rgb(68, 68, 68)") && !fontColor.equals("rgba(68, 68, 68, 1)")) 
					{
						messages.add("FONT COLOUR FOR BODYTEXT SHOULD BE #444"
								+ fontColor);
					}

					String fontfamily = description.getCssValue("font-family");
					System.out.println(fontfamily);

					if (!fontfamily.equals("UHCSansMedium")) 
					{
						messages.add("FONT FAMILY FOR BODYTEXT SHOULD BE 'UHCSansMedium' "
								+ fontfamily);
					}
					String fontsize = description.getCssValue("font-size");

					System.out.println(fontsize);
					if (!fontsize.equals("16px")) 
					{
						messages.add("FONT SIZE FOR BODYTEXT SHOULD BE '16px' "
								+ fontsize);
					}

						}

			} catch (Exception e) {
				messages.add("LC  Context not Display on Dashboard Page, URL:- "
						+ driver.getCurrentUrl());
				driver.switchTo().defaultContent();
			}}	


}
