package AARP_Package;

import static org.testng.AssertJUnit.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TC3_Dashboard {

	WebDriver driver;
	   // protected WebDriverWait wait = new WebDriverWait(driver, 90);
	    List<String> messages = new ArrayList<String>();
	    String dispMessage = null;
	    protected WebElement Banner_Dashboard;
	    WebElement Bucket_Dashboard;
	    String title_FeaturedContent;
	    List<WebElement> fclist;
	    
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
			public void H_W_Dashboard_Page_Featured_Content() throws Throwable
			{

			 	//	Wait for the presence of dashboard body and locate banner
			 	wait_for_the_presence_of_dashboard_body_and_locate_banner();
			 
				// Then check Title of the "FeaturedContent" on Dashboard Page
				check_Title_of_the_FeaturedContent_on_Dashboard_Page();
			
				// Then check size, images, links, Description, font type and color for Body and Headline of the Featured content on Dashboard Page "BLayer"	
				check_size_images_links_Description_font_type_and_color_for_Body_and_Headline_of_the_Featured_content_on_Dashboard_Page_BLayer();
			
				// Final Assertion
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

		        try 
		        {
		            WebElement auto = new WebDriverWait(driver, 40).until(ExpectedConditions.visibilityOfElementLocated(By.id("IPEinvL")));
		            WebElement close = driver.findElement(By.id("IPEinvL")).findElement(By.tagName("map")).findElements(By.tagName("area")).get(1);
		            System.out.println("Feedback Window Found!");
		            close.click();
		            System.out.println("Feedback Window closed!");
		        } catch (Exception e)
		        {
		            System.out.println("THE FEEDBACK WINDOW WAS NOT FOUND!!!");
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
													
													WebElement Article_Heading = new WebDriverWait(driver, 20)
											                .until(ExpectedConditions.visibilityOfElementLocated(By
											                        .id("HwContentTitle")));
													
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
				
}
