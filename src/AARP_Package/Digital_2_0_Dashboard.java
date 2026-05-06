package AARP_Package;

import static org.testng.AssertJUnit.assertTrue;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import AARP_Package.verifystatus;
import org.testng.annotations.Test;


public class Digital_2_0_Dashboard {

	  WebDriver driver;
	   // protected WebDriverWait wait = new WebDriverWait(driver, 90);
	    List<String> messages = new ArrayList<String>();
	    String dispMessage = null;
	    protected WebElement Banner_Dashboard;
	    protected WebElement Banner_Dashboard_link;
	    WebElement Bucket_Dashboard;
	    List<WebElement> Unauth_Buck;
	    WebElement list_Dashboard;
	    String title_FeaturedContent;
	    String title_LearningCenter;
	    List<WebElement> fclist;
	    
	    WebElement LC_Title ;
	    String URL = "https://stage-medicare.uhc.com/?testharness=true";
	    // WebElement Banner = driver.findElement(By.id("hl-div-threecol-body")).findElement(By.id("hl-div-threecol-lc"));
	    // WebElement Banner_link = Banner.findElement(By.id("hl-hw-banner")).findElement(By.tagName("a"));

		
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
		public void Check_Login_Process() throws InterruptedException
		{
			//Check Sign in
			check_sign_in();
			
			// Check home page
			check_home_page();
			
			//check health and wellness page url
			check_health_and_wellness_page_url();
		          		           
		}
		
	
				    
	   // @Test(priority = 2)
		   	public void  H_W_Dashboard_Page_Top_Banner_Testing()throws InterruptedException, IOException 
		   	{
		    	
		   		//a User goes to the Unauth BLayer Dashboard URL
		    	wait_for_the_presence_of_dashboard_body_and_locate_banner();
		   		
		    	//check top banner dimension
		    	check_top_banner_dimension();
		    	
		    	//And check banner link
		    	check_banner_link();
		    	
		    	//And check Banner Image
		    	check_banner_image();
		    	
		    	// Final Assertion 	
		    	Final_Assertion(); 	    	
		   	}
		
		 @Test(priority = 3)
		 public void Check_if_H_W_Dashboard_Page_is_good()throws InterruptedException, IOException 
			{
								
				//wait for the presence of dashboard body and locate banner
				wait_for_the_presence_of_dashboard_body_and_locate_banner();
				
				//check Background Image for Renew Buckets "ULayer"
				check_Background_Image_for_Renew_Buckets();
				
				// Less than 2 buckets should appear on Dashboard Page
			      less_than_2_buckets_should_appear_on_Dashboard_Page();
				
			    // Lifestyle bucket should appear on Dashboard Page 
				Lifestyle_bucket_should_appear_on_Dashboard_Page();
				
				//Final Assertion
				Final_Assertion();
				
			}
		 
		 @Test(priority = 4)
			public void H_W_Dashboard_Page_Featured_Content() throws Throwable
			{

				// Then check Title of the "FeaturedContent" on Dashboard Page
				check_Title_of_the_FeaturedContent_on_Dashboard_Page();
			
				// Then check size, images, links, Description, font type and color for Body and Headline of the Featured content on Dashboard Page "BLayer"	
				check_size_images_links_Description_font_type_and_color_for_Body_and_Headline_of_the_Featured_content_on_Dashboard_Page_BLayer();
			
				//Final Assertion
				Final_Assertion();
			}
		    
		 @Test(priority = 5)
			public void Learning_Center_Section()throws Throwable
			{
								
				System.out.println("Scenario:Unauthenticated Dashboard Page - Learning Centers");
				//check Title of the "LearningCenter" on Dashboard Page
				check_Title_of_the_LearningCenter_on_Dashboard_Page();
				
				//check Title, Link, Description, font color,font family, font size for Headline and font color, font family, font size for Body text for Learning Centers on Dashboard Page "BLayer"
				check_Title_Link_Description_font_color_font_family_font_size_for_Headline_and_font_color_font_family_font_size_for_Body_text_for_Learning_Centers_on_Dashboard_Page_BLayer();
				
				//Final Assertion
				Final_Assertion();
			}
		 
		 @Test(priority = 6)
			
			public void H_W_Dashboard_Page_Show_All_button()  throws Throwable
			
			{
				
			System.out.println("Scenario: Dashboard Page - Show All button - Font style and color button click");
			System.out.println("Then wait for the presence of dashboard body and locate banner");
			
			check_font_family_font_size__font_color_and_color_overr_hovering_for_Show_All_button_on_Dashboard_Page();
			
		    Final_Assertion();
			
			}
		 
		 
		 @Test(priority = 7)
		    public void H_W_Dashboard_Page_Bottom_Banner_check() throws  Throwable {
				
			System.out.println(" Scenario:H & W Dashboard Page - Bottom Banner check");
		       // System.out.println("Unauthenticated_Dashboard_Page_Bottom_Banner_check");
			
				wait_for_the_presence_of_dashboard_body_and_locate_banner();
			//Check_Bottom_Banner_on_Dashboard_Page
		        check_Bottom_Banner_on_Dashboard_Page();
		        		        
		      //Final Assertion
		        Final_Assertion();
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
	
	    public void check_sign_in() throws InterruptedException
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
	    
		public void check_home_page() throws InterruptedException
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
			       System.out.println("Page Redirected to Currect URL : " + H_W_url);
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
			
	    
	   public void wait_for_the_presence_of_dashboard_body_and_locate_banner() {
	        WebElement dashboard_body = new WebDriverWait(driver, 20)
	                .until(ExpectedConditions.visibilityOfElementLocated(By
	                        .id("hl-div-threecol-body")));
	        Banner_Dashboard = driver.findElement(By.id("hl-div-threecol-body"))
	                .findElement(By.id("hl-div-threecol-lc"));

	    }

	    
	    public void check_top_banner_dimension() {
	        System.out.println("DIMENSIONS OF THE TOP BANNER "
	                + Banner_Dashboard.findElement(By.xpath("id(\"hl-hw-banner\")/a[1]/img[1]")).getSize());
	        Dimension p1 = Banner_Dashboard.findElement(By.xpath("id(\"hl-hw-banner\")/a[1]/img[1]")).getSize();
	        System.out.println("height >> " + p1.getHeight() + " width >> " + p1.getWidth());
	    	         if (p1.getHeight() != 150 || p1.getWidth() != 924) {
	            messages.add(" >> BANNER DIMENSIONS ARE WRONG " + p1.toString());
	        }
	    }
	    
	   
	    public void check_banner_link() throws InterruptedException,IOException {
	      
	       Banner_Dashboard_link = Banner_Dashboard.findElement(By.id("hl-hw-banner"))
	                .findElement(By.tagName("a"));
	   
	        WebElement Banner_Dashboard_link2 = Banner_Dashboard.findElement(By.id("hl-hw-banner"))
	                .findElement(By.tagName("img"));
	        String src = Banner_Dashboard_link2.getAttribute("src");
	        if (src==null) 
	        {
	            messages.add("SRC IS  MISSING >> "+src);
	        } 
	
	    }

	   
	    public void check_banner_image() throws InterruptedException, IOException 
	    {
	        WebElement Banner_link = Banner_Dashboard.findElement(By.id("hl-hw-banner"))
	                .findElement(By.tagName("a"));
	        String Banner_Image = Banner_link.findElement(By.tagName("img"))
	                .getAttribute("src");
	        System.out.println(Banner_Image);
	        
	        if (Banner_Image.isEmpty()) 
	        {
	            messages.add("BANNER IMAGE HAS 'src' IS MISSING " + Banner_Image);
	        }
	    }
	      
	
	    public void Final_Assertion() {
	        if (messages.size() > 0) {
	            for (String msg : messages) {
	                dispMessage = dispMessage + msg + "\n";
	            }
	        }
	        assertTrue(dispMessage, dispMessage == null);
	    }
	    
	    
	    public void check_Background_Image_for_Renew_Buckets() throws  IOException {
	    	try {
	        Bucket_Dashboard = driver.findElement(By.id("hl-div-threecol-body")).findElement(By.id("hl-div-threecol-lc"));
	        String Background_Image = Bucket_Dashboard.findElement(By.className("hw-bucket-container")).getAttribute("style");
	        System.out.println("style contains the background image block >> " + Background_Image);
	      		           
	          //  if (!Background_Image.contains("/uhccmsresource/924x590_Dashboard_Background_5.jpg")) {
	        	//if (!Background_Image.contains("/uhccmsresource/Tile_Background_Image.jpg")) {
	        if (!Background_Image.contains("/uhccmsresource/Tile_Background_Image.jpg")) {
	        		        	messages.add("BACKGROUND IMAGE IS MISSING IN BUCKET BLOCK " + Background_Image);
	            }
	        	
	    }catch (Exception e) {
		
			messages.add("Backgound image is not Present");
		}
	    }
	    
	    
	   public void less_than_2_buckets_should_appear_on_Dashboard_Page() {
	        Unauth_Buck = Bucket_Dashboard.findElement(
	                By.className("hw-bucket-container")).findElements(
	                By.className("hw-bucket"));
	        System.out.println(Unauth_Buck.size());
	        if (Unauth_Buck.size() > 2) {
	            messages.add("MORE THAN TWO BUCKETS WIDGETS ARE APPEARING ON DASHBOARD PAGE" + Unauth_Buck.size());
	        }
	    }
	    
		    public void Lifestyle_bucket_should_appear_on_Dashboard_Page() throws InterruptedException {

			try {
	    
	    	
	    	WebElement buck_Lifestyle = Bucket_Dashboard.findElement(
	                By.className("hw-bucket-container")).findElements(
	                By.className("hw-bucket")).get(0).findElement(By.tagName("a"));
	    	
	    		    	
	        String src = buck_Lifestyle.findElement(By.className("hw-bucketImage")).getAttribute("src");
	       
	            if (src.isEmpty() || !src.contains("/uhccmsresource/Tile_Renew_Lifestyle_Auth.jpg")) {  //"DashboardBucket_Lifestyle-B-03_1.jpg for BLayer
	                messages.add("LIFESTYLE BUCKET IMAGE IS MISSING ON DASHBOARD PAGE FOR ULAYER " + src);
	            }

//		 buck_Lifestyle.click();
	            JavascriptExecutor executor = (JavascriptExecutor)driver;
		    	executor.executeScript("arguments[0].click();", buck_Lifestyle);
		    Thread.sleep(15000);

	        
	        String title1 = driver.getCurrentUrl();
	    	        
	        System.out.println("LIFESTYLE bucket link URL " +title1);
	   
	        driver.navigate().back();
	        Thread.sleep(2000);

			} catch (Exception e) {
				// TODO: handle exception

				messages.add("Lifestyle bucket not appear on Dashboard page");

			}
		}
	    
		    public void check_Title_of_the_FeaturedContent_on_Dashboard_Page() throws InterruptedException{
				try {
					// Featured Content Section present or not
				Thread.sleep(5000);
					System.out.println("Featured Content Section available 1");
					WebElement Feature_Content_Section = new WebDriverWait(driver, 50)
							.until(ExpectedConditions.visibilityOfElementLocated(By
									.id("hw-featuredContent")));
					((JavascriptExecutor) driver).executeScript(
							"arguments[0].scrollIntoView(true);",
							Feature_Content_Section);
					System.out.println("Featured Content Section available ");
				
				
				// Check Featured Content Title
							try {
								WebElement FC_Title = Feature_Content_Section.findElement(By
										.className("hw-fc-header"));
								System.out
								          .println("Title section for Featured Article Section Present  on Dashboard page");
								if (FC_Title.getText().isEmpty()) {
									messages.add("Title is missing for Featured content section on HW Dashboard Page, url:- "
											+ driver.getCurrentUrl());
								} else {
									System.out
											.println("Title is Present for Featured content section on HW Dashboard Page");
								}

								if (FC_Title.getText().equals("FEATURED CONTENT")) {
									System.out.println("Title for Featured Content is:- "
											+ FC_Title.getText() + " as expected");
								} else {
									messages.add("Title of Featured content section should be 'FEATURED CONTENT', instead of "
											+ FC_Title.getText()
											+ " On HW Dashboard Page, url:- "
											+ driver.getCurrentUrl());
								}

							} catch (Exception e) {
								messages.add("Title section for Featured Article Section missing on Dashboard page, "
										+ driver.getCurrentUrl());
							}
							
				} catch (Exception e) {
								messages.add("contents are not present in FEATURED CONTENT section, url:- "
										+ driver.getCurrentUrl());
							}
				} 

			
			
			public void check_size_images_links_Description_font_type_and_color_for_Body_and_Headline_of_the_Featured_content_on_Dashboard_Page_BLayer() throws InterruptedException
			{
				
				// Check Contents in Featured content Section
								try {
									WebElement FC_Contents_list = new WebDriverWait(driver, 50)
											.until(ExpectedConditions.visibilityOfElementLocated(By
													.xpath(".//div[@class='hw-fc-list']")));
									((JavascriptExecutor) driver).executeScript(
											"arguments[0].scrollIntoView(true);", FC_Contents_list);
									System.out
											.println("contents are present in FEATURED CONTENT section");

									List<WebElement> fclist = FC_Contents_list.findElements(By
											.className("hw-fc-content"));

									System.out.println("Size of the FC list >> " + fclist.size()); 
									for (int i = 0; i < fclist.size(); i++) {
										WebElement fc = fclist.get(i);
										WebElement FC_Article_Title = fc.findElement(
												By.className("hw-fc-text")).findElement(
												By.tagName("a"));
										try {
											// Check Image for FC Article Link
											String Imag_src = fc
													.findElement(By.className("hw-fc-image"))
													.findElement(By.tagName("img"))
													.getAttribute("src");
											if (Imag_src.isEmpty()) {
												messages.add("Image src missing FC Link:- "
														+ FC_Article_Title.getText());
											} else {
												verifystatus httpConnection1 = new verifystatus(
														Imag_src);
												int status = httpConnection1.testHttpConn();
												if (status != 200) {
													messages.add("Image src link is broken for FC Article Title "
															+ FC_Article_Title.getText()
															+ " and status of image src is "
															+ status);
												}
											}
										} catch (Exception e) {
											e.printStackTrace();
										}

										try {
											// CHECK FONT TYPE AND COLOUR FOR BODY
											WebElement FC_description = fc.findElement(
													By.className("hw-fc-text")).findElement(
													By.className("hw-fc-description"));
											System.out.println(FC_Article_Title.getText() + " "
													+ FC_description.getText());

											String FC_description_fontColor = FC_description
													.getCssValue("color");
											if (!FC_description_fontColor.equals("rgb(68, 68, 68)") && !FC_description_fontColor.equals("rgba(68, 68, 68, 1)")) {
												messages.add("Font color for description text should be 'rgb(68, 68, 68)', instead of "
														+ FC_description_fontColor
														+ " current page url:- "
														+ driver.getCurrentUrl());
											} else {
												System.out.println(FC_description_fontColor);
											}

											String FC_description_fontfamily = FC_description
													.getCssValue("font-family");
											if (!FC_description_fontfamily.equals("UHCSansMedium")) {
												messages.add("Font Family for description text should be 'UHCSansMedium', instead of "
														+ FC_description_fontfamily
														+ " For article link "
														+ FC_Article_Title.getText());
											} else {
												System.out.println(FC_description_fontfamily);
											}

											String FC_description_fontsize = FC_description
													.getCssValue("font-size");
											if (!FC_description_fontsize.equals("16px")) {
												messages.add("Font size for description text should be'16px', instead of "
														+ FC_description_fontsize
														+ " for Article title "
														+ FC_Article_Title.getText());
											} else {
												System.out.println(FC_description_fontsize);
											}

										} catch (Exception e) {
											messages.add("Description not present for FC Articles, url:-"
													+ driver.getCurrentUrl());
										}

										try {
											// CHECK FONT TYPE AND COLOUR FOR FC Article Link
											if (FC_Article_Title.getText().isEmpty()) {
												messages.add("Title missing for Featured article link on HW Dashboard page "
														+ driver.getCurrentUrl());
											} else {
												System.out.println(i + 1 + " "
														+ FC_Article_Title.getText());

												String fontColor_FC_Article_Link = FC_Article_Title
														.getCssValue("color");
												if (!fontColor_FC_Article_Link
														.equals("rgb(0, 61, 161)") && !fontColor_FC_Article_Link
														.equals("rgba(0, 61, 161, 1)")) {
													messages.add("Font color for FC Article Title should be 'rgb(0, 61, 161)', Instead of:- "
															+ fontColor_FC_Article_Link);
												} else {
													System.out.println(fontColor_FC_Article_Link);
												}

												String fontfamily_FC_Article_Link = FC_Article_Title
														.getCssValue("font-family");
												if (!fontfamily_FC_Article_Link
														.equals("UHCSansRegular")) {
													messages.add("Font Family for FC Article should be'UHCSansRegular', Instead of "
															+ fontfamily_FC_Article_Link);
												} else {
													System.out.println(fontfamily_FC_Article_Link);
												}
												String fontsize_FC_Article_Link = FC_Article_Title
														.getCssValue("font-size");
												if (!fontsize_FC_Article_Link.equals("24px")) {
													messages.add("Font size for FC Article should be '24px' "
															+ fontsize_FC_Article_Link);
												} else {
													System.out.println(fontsize_FC_Article_Link);
												}

												// CLick on FC Article Link
												FC_Article_Title.click();
												Thread.sleep(10000);
												System.out.println("brings user to the URL >> "
														+ driver.getCurrentUrl());

											
												
												Thread.sleep(15000);
												driver.switchTo().frame(
														driver.findElement(By.id("FileFrame")));

					
											    Thread.sleep(12000);
												
												WebElement Article_Heading = driver.findElement(By
														.id(("HwContentTitle")));
												
												((JavascriptExecutor) driver).executeScript(
														"arguments[0].scrollIntoView(true)",
														Article_Heading);

												System.out.println("HEADING is >> >> "
														+ Article_Heading.getText());
												
												
												if (Article_Heading.getText().isEmpty()) {
													messages.add("FC ARTICLE LINK HEADING MISSING , NEED MANUAL CHECK FOR THIS LINK "
															+ FC_Article_Title.getText());
													
												}

												driver.switchTo().defaultContent();

												// Now Go to HW Dashboard page again
												driver.navigate().back();
																
												Thread.sleep(6000);
												List<WebElement> fc_new = driver.findElements(By.xpath(".//*[@id='hw-featuredContent']/div/div[2]/div[@class='hw-fc-content']"));
												fclist = fc_new;
											
												
											}
										} catch (Exception e) {
											e.printStackTrace();
										}

									}

								} catch (Exception e) {
								messages.add("Featured Content Section missing "
										+ driver.getCurrentUrl());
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
			
			
			// For Unauthenticated Dashboard Page - Learning Centers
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
						messages.add("FONT COLOUR FOR HEADLINE SHOULD BE ##003DA1"
								+ fontColor_Headline);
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

			public void check_font_family_font_size__font_color_and_color_overr_hovering_for_Show_All_button_on_Dashboard_Page() throws InterruptedException, IOException {
		     
		        WebElement list_Dashboard = driver.findElement(By.id("hl-div-threecol-body"))
		                .findElement(By.id("hl-div-threecol-lc"))
		                .findElement(By.className("hl-hw-listContent"));
		   
		        WebElement showall = driver.findElement(By.xpath(".//*[@id='hw-learningCenter']/div/div[3]/button"));
		        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", showall);
		        // CHECK FONT STYLE AND COLOR
		        String fontfamily = showall.getCssValue("font-family");
		        if (!fontfamily.equals("UHCSansSemiBold")) {
		            messages.add("FONTFAMILY FOR 'SHOW ALL' BUTTON SHOULD BE 'UHCSansSemiBold' "
		                    + fontfamily);
		        }
		        String fontsize = showall.getCssValue("font-size");
		        if (!fontsize.equals("18px")) {
		            messages.add("FONTSIZE FOR 'SHOW ALL' BUTTON SHOULD BE '18px' "
		                    + fontsize);
		        }
		        String fontcolor = showall.getCssValue("color");
		        if (!fontcolor.equals("rgba(28, 68, 153, 1)") && !fontcolor.equals("rgb(28, 68, 153)")) {
		            messages.add("FONTCOLOR FOR 'SHOW ALL' BUTTON SHOULD BE '#1C4499' "
		                    + fontsize);
		        }
		        // CHECK ON HOVER - REVERSE COLORS
		        Actions action = new Actions(driver);
		        WebElement we = showall;
		        action.moveToElement(we).perform();
		        String value = we.getCssValue("background-color");
		        System.out.println("'On hovering over the Show All button, the color is changing. The color on hovering over the button is : "
		                + value);
		        if (!value.equals("rgba(28, 68, 153, 1)") && !fontcolor.equals("rgb(28, 68, 153)")) {
		            messages.add("'SHOW ALL' ELEMENT COLOR IS NOT CHANGED ON HOVERING OVER THE BUTTON"
		                    + value);
		        }

		        // Click on button
		       // showall.click();
		                //     buck_Lifestyle.click();
		        JavascriptExecutor executor = (JavascriptExecutor)driver;
		        executor.executeScript("arguments[0].click();", showall);

		        String winHandleBefore = driver.getWindowHandle();
		        for (String winHandle : driver.getWindowHandles()) {
		            driver.switchTo().window(winHandle);
		        }

		        Thread.sleep(5000);
		        String title = driver.getCurrentUrl();
		        System.out.println("clicking on 'Show All' button has URL >> "+title); //URL is >> https://www.awe-stage-aarpmedicareplans.uhc.com/health-centers

		        if (!title.contains("health-centers")) {
		            messages.add("SHOW ALL BUTTON SHOULD BE LINKED TO HEALTH-CENTERS DIRECTORY PAGE");
		        }
		        //driver.close();
		       // driver.switchTo().window(winHandleBefore);
		        driver.navigate().back();

		    }
			
			
			public void check_Bottom_Banner_on_Dashboard_Page() throws InterruptedException, IOException {
				
				Thread.sleep(5000);
		        WebElement Bottom = driver.findElement(By.id("hl-div-threecol-body"))
		                .findElement(By.className("hl-hw-subscribe"));
		        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Bottom);
		        
		        /*WebElement Bottom_link = Bottom.findElement(By.tagName("a"));*/
		        WebElement Bottom_link1 = driver.findElement(By.xpath("id(\"hl-hw-subscribe\")/a[1]"));
		        
		        WebElement Banner_link1 = Banner_Dashboard.findElement(By.id("hl-hw-banner"))
		                .findElement(By.tagName("a"));
		        String Banner_Image = Banner_link1.findElement(By.tagName("img"))
		                .getAttribute("src");
		             

		        // Check Banner Image
		        String Bottom_Image = Bottom_link1.findElement(By.tagName("img"))
		                .getAttribute("src");

		        System.out.println(Bottom_Image);
		        if (Bottom_Image.isEmpty()) {
		            messages.add("BOTTOM IMAGE >> 'src' IS MISSING " + Bottom_Image);
		        }
		    }
	    
	}


