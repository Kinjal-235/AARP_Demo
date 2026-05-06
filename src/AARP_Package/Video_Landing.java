package AARP_Package;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.AssertJUnit;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Video_Landing {
	
	WebDriver driver;
	List<String> messages = new ArrayList<String>();
	String dispMessage = "";
	 List<WebElement> FV_Container_List;
	    WebElement Videos_For_You;
	    List<WebElement> VFY_Container_List;
	    List<WebElement> Filter_By_Tabs;
	    WebElement GoButton;

	@BeforeTest
	public void setUp() throws Exception {
		 System.setProperty("webdriver.gecko.driver", "D:\\workspace\\AARP_demo\\geckodriver.exe");
		// System.setProperty("webdriver.chrome.driver", "D:\\workspace\\AARP_demo\\chromedriver.exe");

		//driver = new ChromeDriver();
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
	public void Check_Video_Landing_Link_Entry() throws Exception {

		wait_for_the_presence_of_dashboard_body_and_locate_banner();
		//Click on First article from the Sub Hero section.
		Check_Video_Landing_Link();

	}
	@Test(priority = 3)
	public void check_Page_Header() throws Exception
	{
		check_Page_Header_section();
	}
	
	@Test(priority = 4)
	public void check_Featured_Video_Section() throws Exception
	{
		check_Featured_Video_Section_Title_check();
		verify_total_number_of_Videos_present_in_Featured_Video_Section();
		check_presence_of_summary_text_in_Video_widgets_in_Featured_Video_Section();
		check_presence_of_image_src_in_Video_widget_boxes_in_Featured_Video_Section();
		check_presence_of_description_text_in_Video_widget_boxes_in_Featured_Video_Section();
		check_color_change_on_hover_over_in_Video_widget_boxes_in_Featured_Video_Section();
	}
	
	
	@Test(priority = 5)
	public void check_Videos_For_You_Section() throws Exception
	{
		check_Videos_For_You_Section_Title_check();
		check_Videos_For_You_Section_total_number_of_videos_check();
		check_Videos_For_You_Section_check();
		check_Videos_For_You_Section_IMG_SRC_check();
		check_Videos_For_You_Section_DESCRIPTION_TEXT_check();
		check_Videos_For_You_Section_COLOR_CHANGE_ON_HOVER_OVER_BUTTONS_check();
	}
	
	@Test(priority = 6)
	public void check_Filter_By_Section() throws Exception {

		check_presence_of_FILTER_BY_section();
		check_presence_of_Title_of_FILTER_BY_section();
		check_if_5_tabs_are_displaying_in_FILTER_BY_section();
		check_title_for_tabs_are_as_per_expected_in_FILTER_BY_section();
		check_by_default_conditions_tabs_is_selected_in_FILTER_BY_section();
		check_all_the_links_from_the_Conditions_tab_in_FILTER_BY_section();
		FILTER_BY_section_tabs();
	}
	
	@Test(priority = 7)
	public void Check_All_Video_section() throws Exception
	{
		Check_SummaryText_href_thumbnailImage_thumbnailsrc_descriptionText();
		Check_All_Videos_tab_search_section_and_search_label();
		Check_All_Videos_tab_search_section_Go_button();
		Check_AllVideos_Search_Functionality();
	}
	
	@Test(priority = 8)
	public void Check_Right_rail_Widget() throws Exception
	{
		Check_right_rail_Widgets();
	}
		
	@Test(priority = 9)
	public void Check_Disclaimer_section() throws Exception
	{
		check_Disclaimer();
		
	}
	
	
	
	public void check_sign_in() throws Exception {

		Thread.sleep(3000);
		System.out.println("========== Check Sign in form Heading ==========");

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
			WebElement Tab_hw = new WebDriverWait(driver, 20).until(ExpectedConditions.visibilityOfElementLocated(By.id("healthwellness_4")));
			String HW_Tab_text = Tab_hw.getText();
			if (HW_Tab_text.equals("HEALTH & WELLNESS")) {
				System.out.println(HW_Tab_text + " tab is Present");
			} else {
				System.out.println("HEALTH & WELLNESS tab is not Present");
			}
			closes_feedback_window();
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
	
	public void Check_Video_Landing_Link() throws Exception
	{
		try {
			String src2 = "";
			WebElement Health_Videos_List1 = new WebDriverWait(driver, 20).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='health-videos-swiper']/div[1]")));

			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Health_Videos_List1);
				try {
					
					WebElement Button_element_CTA2 = new WebDriverWait(driver, 20).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='health-videos-swiper']/div[2]/p/a")));
					
					src2 = Button_element_CTA2.getAttribute("href");

					System.out.println("CTA link below Container is :" + src2);
					verifystatus httpConnection1 = new verifystatus(src2);
					if (httpConnection1.testHttpConn() != 200) 
					{
						System.out.println(" CTA link below Container is broken " + src2);
					} 
					else 
					{
						driver.navigate().to(src2);
						Thread.sleep(10000);
					}

				} catch (Exception e) {
					System.out.println(" CTA link below Container is missing " + src2);
				}
			
		} catch (Exception e) {
			System.out.println(" Health Videos section is missing ");

		}
	}
	
	public void check_Page_Header_section() throws Exception {
        //Check Page Title
				
        WebElement Page_Title = new WebDriverWait(driver, 50).until(ExpectedConditions.visibilityOfElementLocated(By.className("HwHighlightedVideosTitleText")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Page_Title);
        System.out.println(Page_Title.getText());

        if (!Page_Title.getText().equals("Video Library")) {
            messages.add(" TITLE OF THE PAGE SHOULD BE 'VIDEO LIBRARY', INSTEAD OF :-"+Page_Title.getText() + " URL:- "+driver.getCurrentUrl());
        }

        //Check Short Description Body for Header Section
        try {
            WebElement Short_Description = new WebDriverWait(driver, 50).until(ExpectedConditions.visibilityOfElementLocated(By.className("HwHighlightedVideosSubText")));
            System.out.println(Short_Description.getText());
            if (Short_Description.getText().isEmpty()) {
                messages.add(" FOR PAGE HEADER SECTION, SHORT DESCRIPTION MISSING, URL:- "+driver.getCurrentUrl());
            }
        } catch (Exception e) {
            messages.add(" SHORT DESCRIPTION IS MISSING AT HEADER SECTION, URL:- "+driver.getCurrentUrl());
        }
    }

	public void check_Featured_Video_Section_Title_check() throws Exception {
        //Check Title Featured Videos Section
        try {
            WebElement Featured_Video_Title = new WebDriverWait(driver, 50).until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//div[@class='hw-fc-title']")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Featured_Video_Title);
            System.out.println(Featured_Video_Title.getText());
            if (!Featured_Video_Title.getText().equals("Featured Videos")) {
                messages.add(" TITLE OF THE FEATURED VIDEOS SECTION SHOULD BE 'FEATURED VIDEOS', INSTEAD OF :- "+Featured_Video_Title.getText() + " Video Library Landing Page, URL:- "+driver.getCurrentUrl());
            }
        } catch (Exception e) {
            messages.add(" TITLE FOR 'FEATURED VIDEOS' SECTION MISSING ON VIDEO LIBRARY LANDING PAGE, URL:- "+driver.getCurrentUrl());
        }
    }
	
	
	public void verify_total_number_of_Videos_present_in_Featured_Video_Section() throws Exception {
        try{
        WebElement FV_Conatainer = new WebDriverWait(driver, 50).until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//div[@id='hl-hw-listContent-cms']")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", FV_Conatainer);
        FV_Container_List = FV_Conatainer.findElements(By.className("hw-fc-content"));
        System.out.println(" Featured Videos List Size / Total number of Featured Videos:- "+FV_Container_List.size());
        if(FV_Container_List.size()!=3){
            messages.add(" FEATURED VIDEOS ON VIDEO LIBRARY LANDING PAGE ARE NOT 3 ");
        }
        } catch (Exception e) {
            messages.add(" FEATURED VIDEOS SECTION SHOULD HAVE 3 VIDEOS ONLY, CURRENTLY IT CONTAINS "+FV_Container_List.size() +" Videos, URL:- "+driver.getCurrentUrl());
        }
    }

    public void check_presence_of_summary_text_in_Video_widgets_in_Featured_Video_Section() throws Exception {
        try{
            //Actions action = new Actions(driver);
            for (int i = 0; i < FV_Container_List.size(); i++) {
                //Check Summary text is present or not for Video Widget Box
                WebElement FV_Video_Title = FV_Container_List.get(i).findElement(By.className("hw-fc-summary"));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", FV_Video_Title);
                System.out.println(FV_Video_Title.getText());
                if (FV_Video_Title.getText().isEmpty()) {
                    messages.add(" SUMMARY IS MISSING FOR VIDEO BOX NAMED AS " + FV_Video_Title.getText() + " URL:- " + driver.getCurrentUrl());
                }
            }
        } catch (Exception e) {
            messages.add(" Summary text on Featured Video widgets MISSING ON VIDEO LIBRARY LANDING PAGE, URL:- "+driver.getCurrentUrl());
        }
    }

   
    public void check_presence_of_image_src_in_Video_widget_boxes_in_Featured_Video_Section() throws Exception {
        try{
            for (int i = 0; i < FV_Container_List.size(); i++) {
                //Check Summary text is present or not for Video Widget Box
                WebElement FV_Video_Title = FV_Container_List.get(i).findElement(By.className("hw-fc-summary"));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", FV_Video_Title);
                WebElement image_src = FV_Container_List.get(i).findElement(By.className("hw-bucketImage"));
                String FV_Container_img_src = image_src.getAttribute("src");
                System.out.println(FV_Video_Title.getText() + " " + FV_Container_img_src);
                if (FV_Container_img_src.isEmpty()) {
                    messages.add("Image src missing for Video Box named as " + FV_Video_Title.getText() + " URL:- " + driver.getCurrentUrl());
                }
            }
        } catch (Exception e) {
            messages.add(" PROBLEM WITH IMG SRC IN FEATURED VIDEO SECTION ON VIDEO LIBRARY LANDING PAGE, URL:- "+driver.getCurrentUrl());
        }
    }

   
    public void check_presence_of_description_text_in_Video_widget_boxes_in_Featured_Video_Section() throws Exception {
        try{
            for (int i = 0; i < FV_Container_List.size(); i++) {
                //Check Summary text is present or not for Video Widget Box
                WebElement FV_Video_Title = FV_Container_List.get(i).findElement(By.className("hw-fc-summary"));
                WebElement FV_Video_Description = FV_Container_List.get(i).findElement(By.className("hw-fc-description"));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", FV_Video_Description);
                System.out.println(FV_Video_Description.getText());
                if (FV_Video_Description.getText().isEmpty()) {
                    messages.add(" DESCRIPTION TEXT IS MISSING FOR VIDEO BOX NAMED AS "+FV_Video_Title.getText() +" URL:- "+driver.getCurrentUrl());
                }
            }
        } catch (Exception e) {
            messages.add(" PROBLEM WITH DESCRIPTION TEXT IN FEATURED VIDEO SECTION ON VIDEO LIBRARY LANDING PAGE, URL:- "+driver.getCurrentUrl());
        }
    }

  
    public void check_color_change_on_hover_over_in_Video_widget_boxes_in_Featured_Video_Section() throws Exception {
        try{
            Actions action = new Actions(driver);
            for (int i = 0; i < FV_Container_List.size(); i++) {
                //Check Summary text is present or not for Video Widget Box
                WebElement FV_Video_Title = FV_Container_List.get(i).findElement(By.className("hw-fc-summary"));
                WebElement Button = FV_Container_List.get(i).findElement(By.className("hw-fc-link"));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Button);
                String beforeHover_Color = Button.getCssValue("background-color");
                System.out.println(beforeHover_Color);
                if (!beforeHover_Color.equals("rgba(255, 255, 255, 1)")) {
                    //messages.add("Before Hover Button Color should be 'rgba(255, 255, 255)' instead of :- "+beforeHover_Color +" URL:- "+driver.getCurrentUrl());
                }
                action.moveToElement(Button).perform();
                Thread.sleep(3000);
                String value_Hover = Button.getCssValue("background-color");
                System.out.println("'ON HOVER - REVERSE COLORS' IS WORKING COLOR :" + value_Hover);
                //6/23/2017 -added >> && (!value_Hover.equals("rgba(255, 255, 255, 1)"))))
                if ((!value_Hover.equals("rgba(0, 61, 160, 1)"))) {
                   // messages.add(" Before Hover Button Color should be 'rgba(0, 61, 160, 1)' istead of" + value_Hover+driver.getCurrentUrl());
                }
                Thread.sleep(2000);
            }
        } catch (Exception e) {
            messages.add(" PROBLEM WITH COLOR CHANGE ON HOVERING OVER BUTTONS IN FEATURED VIDEO SECTION ON VIDEO LIBRARY LANDING PAGE, URL:- "+driver.getCurrentUrl());
        }
    }
    
    public void check_Videos_For_You_Section_Title_check() throws Exception {
        Videos_For_You = new WebDriverWait(driver, 50).until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//div[@id='hl-hw-listContent']")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Videos_For_You);
        try {
            String Videos_For_You_Title = Videos_For_You.findElement(By.className("hw-fc-title")).getText();
            System.out.println(Videos_For_You_Title);
            if (!Videos_For_You_Title.equals("Videos for You")) {
                messages.add(" TITLE OF THE VIDEOS FOR YOU SECTION SHOULD BE 'VIDEOS FOR YOU', INSTEAD OF :- " + Videos_For_You_Title + " Video Library Landing Page, URL:- " + driver.getCurrentUrl());
            }
        } catch (Exception e) {
            messages.add(" TITLE FOR 'VIDEOS FOR YOU' SECTION MISSING ON VIDEO LIBRARY LANDING PAGE, URL:- " + driver.getCurrentUrl());
        }
    }

    
    public void check_Videos_For_You_Section_total_number_of_videos_check() throws Exception {
        //Check Total number of Videos present in Videos For You Section
        try {
            VFY_Container_List = Videos_For_You.findElements(By.className("hw-fc-content"));
            System.out.println("Videos For You, Videos List Size:- " + VFY_Container_List.size());

			}catch(Exception e) {
            messages.add(" PROBLEM WITH TOTAL NUMBER OF VIDEOS IN 'Videos For You' section, URL:- " + driver.getCurrentUrl());
        }
    }
  
    
    public void check_Videos_For_You_Section_check() throws Exception {
        //Actions action = new Actions(driver);
        for (int i = 0; i < VFY_Container_List.size(); i++) {
            //Check Summary text is present or not for Video Widget Box
            WebElement VFY_Video_Title = VFY_Container_List.get(i).findElement(By.className("hw-fc-summary"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", VFY_Video_Title);
            System.out.println(VFY_Video_Title.getText());
            if (VFY_Video_Title.getText().isEmpty()) {
                messages.add(" SUMMARY IS MISSING FOR VIDEO BOX NAMED AS " + VFY_Video_Title.getText() + " URL:- " + driver.getCurrentUrl());
            }
        }
    }
    
    
    public void check_Videos_For_You_Section_IMG_SRC_check() throws Exception {

        for (int i = 0; i < VFY_Container_List.size(); i++) {
            WebElement VFY_Video_Title = VFY_Container_List.get(i).findElement(By.className("hw-fc-summary"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", VFY_Video_Title);
            WebElement VFY_image_src = VFY_Container_List.get(i).findElement(By.className("hw-bucketImage"));
            //Check presence of Video Widget Box image src
            String VFY_Container_img_src = VFY_image_src.getAttribute("src");
            System.out.println(VFY_Video_Title.getText() + " " + VFY_Container_img_src);
            if (VFY_Container_img_src.isEmpty()) {
                messages.add(" IMAGE SRC MISSING FOR VIDEO BOX NAMED AS " + VFY_Video_Title.getText() + " URL:- " + driver.getCurrentUrl());
            }
        }
    }
   
    public void check_Videos_For_You_Section_DESCRIPTION_TEXT_check() throws Exception {
        for (int i = 0; i < VFY_Container_List.size(); i++) {
            WebElement VFY_Video_Title = VFY_Container_List.get(i).findElement(By.className("hw-fc-summary"));
            //Check Description Text is present or not For Video Widget Box.
            WebElement VFY_Video_Description = VFY_Container_List.get(i).findElement(By.className("hw-fc-description"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", VFY_Video_Description);
            System.out.println(VFY_Video_Description.getText());
            if (VFY_Video_Description.getText().isEmpty()) {
                messages.add("Description is missing for Video Box named as " + VFY_Video_Title.getText() + " URL:- " + driver.getCurrentUrl());
            }
        }
    }

   
    public void check_Videos_For_You_Section_COLOR_CHANGE_ON_HOVER_OVER_BUTTONS_check() throws Exception {
        Actions action = new Actions(driver);
        for (int i = 0; i < VFY_Container_List.size(); i++) {
            WebElement VFY_Video_Title = VFY_Container_List.get(i).findElement(By.className("hw-fc-summary"));
            // CHECK ON HOVER - REVERSE COLORS
            WebElement VFY_Button = VFY_Container_List.get(i).findElement(By.className("hw-fc-link"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", VFY_Button);
            String VFY_beforeHover_Color = VFY_Button.getCssValue("background-color");
            System.out.println(VFY_beforeHover_Color);
            if (!VFY_beforeHover_Color.equals("rgba(255, 255, 255, 1)")) {
              //  messages.add("Before Hover Button Color should be 'rgba(255, 255, 255, 1)' istead of :- "+VFY_beforeHover_Color +" URL:- "+driver.getCurrentUrl());
            }
            action.moveToElement(VFY_Button).perform();
            Thread.sleep(2000);
            String VFY_value_Hover = VFY_Button.getCssValue("background-color");
            System.out.println("'ON HOVER - REVERSE COLORS' IS WORKING COLOR :" + VFY_value_Hover);
            if (!VFY_value_Hover.equals("rgba(0, 61, 160, 1)")) {
              //  messages.add("Before Hover Button Color should be 'rgba(0, 61, 160, 1)' istead of" + VFY_value_Hover+driver.getCurrentUrl());
            }
            Thread.sleep(2000);

        }
    }
    
    public void check_presence_of_FILTER_BY_section() throws Exception {
        try {
            //Check Presence of Filter By Section on Page
            WebElement Filter_By_Section = new WebDriverWait(driver, 50).until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//iframe[@id='FileFrame']")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Filter_By_Section);
            driver.switchTo().frame(Filter_By_Section);
            System.out.println("Switching to Frame");
        } catch (Exception e) {
            messages.add(" PROBLEM WITH PRESENCE OF FILTER BY SECTION" + driver.getCurrentUrl());
        }
    }

    
    public void check_presence_of_Title_of_FILTER_BY_section() throws Exception {
        try {
            //Check Filter By Title is present or not
            WebElement FilterBy_Title = new WebDriverWait(driver, 50).until(ExpectedConditions.visibilityOfElementLocated(By.id("HwFilterByText")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", FilterBy_Title);
            System.out.println(FilterBy_Title.getText());

            if (!FilterBy_Title.getText().contains("FILTER BY:")) {
                messages.add("Title Should be 'FILTER BY: ' for Filter By section URL:- "+driver.getCurrentUrl());
            }
        } catch (Exception e) {
            messages.add(" PROBLEM WITH PRESENCE OF  Title of FILTER BY SECTION" + driver.getCurrentUrl());
        }
    }

    public void check_if_5_tabs_are_displaying_in_FILTER_BY_section() throws Exception {
        try {
            //Check 5 Tabs are displaying or not in Filter By Section
        	System.out.println("=================================");
            Filter_By_Tabs = driver.findElements(By.xpath(".//div[@class='HwVideoLibraryFilterBarContainer']/ul/li"));
            System.out.println(Filter_By_Tabs.size());
            if (Filter_By_Tabs.size() !=5) 
            {
                messages.add("Should display 5 tabs in Filter By Section, instead of "+ Filter_By_Tabs.size()+" URL "+driver.getCurrentUrl());
            }
        } catch (Exception e) {
            messages.add(" PROBLEM WITH PRESENCE OF  Title of FILTER BY SECTION" + driver.getCurrentUrl());
        }
    }

   
    public void check_title_for_tabs_are_as_per_expected_in_FILTER_BY_section() throws Exception {
        //Check Title For Tabs are as per the expected
    	System.out.println("=================================");
        String[] Expected_Filter_BY_Tabs_Title = { "Conditions","Wellness & Family","Tests & Treatments","Patient Support","All Videos" };
        for (int i = 0; i < Filter_By_Tabs.size(); i++)
        {
            WebElement FB_Title_List = Filter_By_Tabs.get(i).findElement(By.tagName("a"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", FB_Title_List);
            String Tab_Title_Text = FB_Title_List.getText();
            System.out.println(i+1+" "+Tab_Title_Text);
            if (!Tab_Title_Text.equals(Expected_Filter_BY_Tabs_Title[i]))
            {
                messages.add("For Filter By Tabs "+" Title should be '"+Expected_Filter_BY_Tabs_Title[i]+"', Instead of :- "+Tab_Title_Text +" URL:- "+driver.getCurrentUrl());
            }
        }
    }

   
    public void check_by_default_conditions_tabs_is_selected_in_FILTER_BY_section() throws Exception {
    	System.out.println("=================================");
        //Check By default Conditions tab should be selected
        WebElement By_Default_Selected = driver.findElement(By.xpath(".//div[@class='HwVideoLibraryFilterBarContainer']/ul/li[@class='HwVideoBarSelected']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", By_Default_Selected);
        String Expected_Selected_Tab = "Conditions";
        System.out.println("By Default selected tab is:- "+By_Default_Selected.getText());
        if (!By_Default_Selected.getText().equals(Expected_Selected_Tab)) {
            messages.add(" BY DEFAULT SELECTED TAB SHOULD BE 'CONDITIONS' INSTEAD OF "+By_Default_Selected.getText());
        }
    }

    
    public void check_all_the_links_from_the_Conditions_tab_in_FILTER_BY_section() throws Exception {
    	System.out.println("=================================");
        //Get All the links from Conditions Tab.
        List<WebElement> ConditionsTab_Link = driver.findElements(By.xpath(".//div[@class='HwCategoryListContent']/ul/li"));
        System.out.println(ConditionsTab_Link.size());
        for (int i = 0; i < ConditionsTab_Link.size(); i++) {
            WebElement links_Text = ConditionsTab_Link.get(i).findElement(By.tagName("a"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", links_Text);
            
            String Link_href = links_Text.getAttribute("href");
            
            if (Link_href.isEmpty()) {
                messages.add(" href IS NOT PRESENT FOR LINK TITLE " + links_Text.getText() + " URL " + driver.getCurrentUrl());
            } 
            else 
            {
                verifystatus httpConnection1 = new verifystatus(Link_href);
                int status = httpConnection1.testHttpConn();
                System.out.println(i + 1 + " " + links_Text.getText() + " " + Link_href + " Status of URL:- " + status);
                
                if (httpConnection1.getStatus() != 200) {
                    
                    System.out.println(" for Link " + links_Text.getText() + " STATUS SHOULD BE 200, INSTEAD OF " + status);
                }
            }
        }
    }

   
    public void FILTER_BY_section_tabs() throws Exception {
    	System.out.println("=================================");
        List<String> Tab_Links = new ArrayList<String>();
        
        List<WebElement> Filter_Tab_List = driver.findElements(By.xpath(".//div[@class='HwVideoLibraryFilterBarContainer']/ul/li[not(@class ='HwVideoBarSelected')]"));
        
        System.out.println(Filter_Tab_List.size());
        if (Filter_Tab_List.size() !=4) {
            messages.add(" SHOULD DISPLAY 4 TABS IN FILTER BY SECTION, INSTEAD OF "+ Filter_Tab_List.size()+" URL "+driver.getCurrentUrl());
        }
        for (int i = 0; i < Filter_Tab_List.size(); i++)
        {
            WebElement FB_Title_List11 = Filter_Tab_List.get(i).findElement(By.tagName("a"));
            String Tab_Title_Text11 = FB_Title_List11.getText();
            String Filter_By_section_href = FB_Title_List11.getAttribute("href");
            System.out.println(i+1+" "+Tab_Title_Text11+ Filter_By_section_href);
            if(Filter_By_section_href.isEmpty())
            {
                messages.add(" HREF IS NOT PRESENT FOR TAB TITLE "+Tab_Title_Text11 +" URL "+driver.getCurrentUrl());
            }
            else
            {
              
                verifystatus httpConnection1 = new verifystatus(Filter_By_section_href);
                int status = httpConnection1.testHttpConn();
                System.out.println(i+1+" "+Tab_Title_Text11+" "+Filter_By_section_href+" Status of URL:- "+status);
                //Check Status of Terms of Use Link
                if (httpConnection1.getStatus() != 200)
                {
                    messages.add(" for Link "+Tab_Title_Text11 +" STATUS SHOULD BE 200, INSTEAD OF "+ status);
                }
            }
            Tab_Links.add(Filter_By_section_href);
        }

        for (int i = 0; i < Tab_Links.size()-1; i++) {
            Thread.sleep(2000);
            driver.get(Tab_Links.get(i));
            System.out.println(driver.getCurrentUrl());

            WebElement Filter_By_Section = new WebDriverWait(driver, 50).until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//iframe[@id='FileFrame']")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Filter_By_Section);
            driver.switchTo().frame(Filter_By_Section);
            System.out.println("Switching to Frame");

            //Get All the links from Tab.
            Thread.sleep(5000);
            List<WebElement> Category_List_Link = driver.findElements(By.xpath(".//div[@class='HwCategoryListContent']/ul/li"));
            System.out.println("Category Links size= "+Category_List_Link.size());
            for (int j = 0; j < Category_List_Link.size(); j++)
            {
                WebElement links_Text = Category_List_Link.get(j).findElement(By.tagName("a"));
               
                String Link_href = links_Text.getAttribute("href");
               
                if(Link_href.isEmpty())
                {
                    messages.add(" HREF IS NOT PRESENT FOR LINK TITLE "+links_Text.getText() +" URL "+driver.getCurrentUrl());
                }
                else
                {
                   
                    verifystatus httpConnection1 = new verifystatus(Link_href);
                    int status = httpConnection1.testHttpConn();
                    System.out.println(j+1+" "+links_Text.getText()+" "+Link_href+" Status of URL:- "+status);
                    //Check Status of Terms of Use Link
                    if (httpConnection1.getStatus() != 200)
                    {
                        messages.add(" FOR LINK "+links_Text.getText() +" STATUS SHOULD BE 200, INSTEAD OF "+ status + driver.getCurrentUrl());
                    }
                }
            }
        }
    	//driver.switchTo().defaultContent();
    }



	public void wait_for_the_presence_of_dashboard_body_and_locate_banner() {
		WebElement dashboard_body = new WebDriverWait(driver, 20)
				.until(ExpectedConditions.visibilityOfElementLocated(By.className("hw-hero-container")));

	}
	
	public void closes_feedback_window() throws Exception {
		Thread.sleep(5000);
		
		try {
			driver.switchTo().frame("IPerceptionsEmbed");
			WebElement auto = new WebDriverWait(driver, 40).until(ExpectedConditions.visibilityOfElementLocated(By.id("header")));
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
	
	 public void switch_to_frame() throws Exception {
	        //code necessary if directly go to All Videos tab
	        WebElement Filter_By_Section = new WebDriverWait(driver, 50).until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//iframe[@id='FileFrame']")));
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Filter_By_Section);
	        driver.switchTo().frame(Filter_By_Section);
	        System.out.println("Switching to Frame");
	    }

	        
	    public void Check_SummaryText_href_thumbnailImage_thumbnailsrc_descriptionText() throws Exception {
	    	WebElement ab = driver.findElement(By.xpath(".//div[@class='HwVideoLibraryFilterBarContainer']/ul/li[5]"));
	    	WebElement Vdo_all = ab.findElement(By.tagName("a"));
	    	
	    	 String Video_tab_href = Vdo_all.getAttribute("href");
	    	
	    	driver.get(Video_tab_href);
	    	switch_to_frame();
	            // Get All the videos
	    	Thread.sleep(5000);
	        List<WebElement> All_Videos = driver.findElements(By.xpath(".//div[@class='HwCategoryList']/div[@class='HwVideosFrameBlock HwVideosBlockShow']"));
	        int size = All_Videos.size();
	        System.out.println(" Total Videos Present:- "+size);

	        for (int i = 0; i < All_Videos.size(); i++) {
	            //Check title
	            WebElement title = All_Videos.get(i).findElement(By.tagName("a"));
	            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", title);
	            System.out.println(i+1+" "+title.getText());
	            if (title.getText().isEmpty()) {
	                messages.add(" SUMMARY TEXT MISSING FOR VIDEO:- ");
	            }

	            // Check href for all videos
	            String video_href = title.getAttribute("href");
	            if (video_href.isEmpty()) {
	                messages.add(" HREF IS MISSING FOR VIDEO:- "+title.getText()+" url "+driver.getCurrentUrl());
	            }
	            else {
	               
	                verifystatus httpConnection1 = new verifystatus(video_href);
	                int status = httpConnection1.testHttpConn();
	             
	                //Check Status of Terms of Use Link
	                if (httpConnection1.getStatus() != 200)
	                {
	                    messages.add(" FOR VIDEO TITLE "+title.getText() +" Status should be 200, Instead of "+ status + driver.getCurrentUrl());
	                }
	            }

	            //Check Thumbnail image
	            String ImageFile_src = title.findElement(By.tagName("img")).getAttribute("src");
	            System.out.println(ImageFile_src);

	            //Check Thumnail source is missing or not
	            if (ImageFile_src.isEmpty()) {
	                messages.add(" IMAGE SOURCE MISSING FOR VIDEO TITLED AS:- "+title.getText());
	            }
	            //Check status of image src
	            else {
	               
	                verifystatus httpConnection1 = new verifystatus(ImageFile_src);
	                int status = httpConnection1.testHttpConn();
	                System.out.println(i+1+" "+title.getText()+" "+ImageFile_src+" Status of URL:- "+status);
	                //Check Status of Terms of Use Link
	                if (httpConnection1.getStatus() != 200)
	                {
	                    messages.add(" FOR LINK "+title.getText() +" STATUS SHOULD BE 200, INSTEAD OF "+ status + driver.getCurrentUrl());
	                }
	            }

	            //Check Description text for videos
	            WebElement Description = All_Videos.get(i).findElement(By.className("HwVideoFrameAbstract"));
	            System.out.println(title.getText()+" "+Description.getText());

	            if (Description.getText().isEmpty()) {
	                messages.add(" DESCRIPTION MISSING FOR VIDEO:- "+title.getText()+" URL "+driver.getCurrentUrl());
	            }

	        }
	    }
	   
	    public void Check_All_Videos_tab_search_section_and_search_label() throws Exception {
	    	
	    	

	        try {
	            //Check Search Section Present or not
	        
	            WebElement Search_Section = new WebDriverWait(driver, 50).until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//*[@id='HwVideoSearchBarInputTextBox']")));

	            //Check Search Label Text
	        
	            WebElement Search_Lable = driver.findElement(By.xpath(".//*[@id='HwVideoSearchBar']/div/div/div[1]"));

	            //Check Search Label Text is empty or not
	            if (Search_Lable.getText().isEmpty()) {
	                messages.add(" SEARCH LABEL TEXT SHOULDN'T BE EMPTY, IN SEARCH SECTION " + driver.getCurrentUrl());
	            }

	            System.out.println(Search_Lable.getText());

	            //Check Search Label Text is as per expected or not
	            if (!Search_Lable.getText().equals("Search videos:")) {
	                messages.add(" SEARCH SECTION LABLE SOULD BE 'SEARCH VIDEOS:' INSTEAD OF:- " + Search_Lable.getText() + " On All Videos Page:- " + driver.getCurrentUrl());
	            }
	        }catch (Exception e) {
	            messages.add(" PROBLEM WITH SEARCH SECTION IN 'ALL VIDEOS' >> "+driver.getCurrentUrl());
	        }
	    }

	
	    public void Check_All_Videos_tab_search_section_Go_button() throws Exception {
	        try {
	            GoButton = driver.findElement(By.xpath(".//button[@id='HwVideoSearchBarInputGoButton']"));

	            String GoButton_Text = GoButton.getText();
	            if (GoButton_Text.isEmpty()) {
	                messages.add(" TEXT MISSING IN GO BUTTON:- "+driver.getCurrentUrl());
	            }
	            System.out.println(GoButton_Text);

	            if (!GoButton_Text.equals("Go")) {
	                messages.add(" GO BUTTON SOULD BE LABELED AS 'GO' INSTEAD OF:- "+GoButton_Text+" ON ALL VIDEOS PAGE:- "+driver.getCurrentUrl());
	            }
	        }catch (Exception e) {
	            messages.add(" PROBLEM WITH GO button in the SEARCH SECTION IN 'ALL VIDEOS' >> "+driver.getCurrentUrl());
	        }
	    }

	   
	    public void Check_AllVideos_Search_Functionality() throws Exception {
	        //Check Search Functionality
	        WebElement Search_Box = new WebDriverWait(driver, 50).until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//div[@class='HwVideoSearchBarInputTextWrapper']/input")));
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Search_Box);
	        String send_String = "COPD";
	        Search_Box.sendKeys(send_String);

	        //Click on Go Button
	        GoButton.click();

	        Thread.sleep(5000);
	        //List<WebElement> Search_result_List = driver.findElements(By.className("HwVideoBlockTagged"));
	        List<WebElement> Search_result_List = driver.findElements(By.className("HwVideosFrameBlock"));
	        System.out.println(Search_result_List.size());

	        if (Search_result_List.size()<1) {
	            messages.add("Should Display at least one result for Search, Url:- "+driver.getCurrentUrl());
	        }

	        for (int i = 0; i < Search_result_List.size(); i++) {
	            WebElement Widget_Titles = Search_result_List.get(i).findElement(By.className("HwVideosFrameBlockTitle"));
	            System.out.println(i+1 +" "+Widget_Titles.getText());
	        }

	        //Check search result is related to the searched term
	        WebElement First_Widget_Title = Search_result_List.get(0).findElement(By.className("HwVideosFrameBlockTitle"));

	        List <WebElement> Title = driver.findElements(By.xpath("//*[contains(text(),'"+ send_String +"')]"));
	        System.out.println("Title Size >> "+Title.size());
	        if(Title.size()>1)
	        {
	            System.out.println("Results displaying are related to "+ send_String);
	        }

	        else
	        {
	            messages.add(" SHOULD DISPLAY RESULT RELATED TO "+send_String +" On Video PageURL:- "+driver.getCurrentUrl());
	        }
	        driver.get("https://stage-medicare.uhc.com/wellness/health/uhcvideolandingpage");

	    }
	
	   
	    public void check_Disclaimer() throws InterruptedException {
	        try {
	            Thread.sleep(2000);
	            //Check presence of disclaimer section.
	                      
	            WebElement Desclaimer_Container = new WebDriverWait(driver, 50).until(ExpectedConditions.visibilityOfElementLocated(By.className("disclaimer-container")));
	            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Desclaimer_Container);
	            System.out.println("Disclaimer container present on page");

	            //Disclaimer title
	            WebElement Desclaimer_Title = Desclaimer_Container.findElement(By.className("disclaimer"));
	            System.out.println(Desclaimer_Title.getText());

	            // Disclaimer title is empty or not
	            if (Desclaimer_Title.getText().isEmpty()) {
	                messages.add("Desclaimer Title missing on Page:- " + driver.getCurrentUrl());
	            }
	            // Disclaimer title should be Disclaimer:
	            if (!Desclaimer_Title.getText().equals("Disclaimer:")) {
	                messages.add("Desclaimer Title should be 'Disclaimer:' on Page:- " + driver.getCurrentUrl());
	            }

	            WebElement Desclaimer_Body_text = Desclaimer_Container.findElement(By.className("hw-media-dialog-meta"));
	            System.out.println(Desclaimer_Body_text.getText());

	            if (Desclaimer_Body_text.getText().isEmpty()) {
	                messages.add("Desclaimer Body Text missing on Page:- " + driver.getCurrentUrl());
	            }
	        }catch(Exception e) {
	        messages.add(" PROBLEM WITH DISCLAIMER section, URL:- " + driver.getCurrentUrl());
	        }
	    }
	  
	    public void check_Terms_of_use() throws InterruptedException {
	        try {
	            WebElement Terms_Use = driver.findElement(By.xpath(".//a[@class='HwLinkExternal']"));
	            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Terms_Use);
	            String Terms_Use_href = Terms_Use.getAttribute("href");
	            if (Terms_Use_href.isEmpty()) {
	                messages.add("href missing for Terms of Use Link on page "+driver.getCurrentUrl());
	            }
	            else {
	               
	                verifystatus httpConnection1 = new verifystatus(Terms_Use_href);
	                int status = httpConnection1.testHttpConn();
	                System.out.println("Terms of Use link Status:- "+status);
	                //Check Status of Terms of Use Link
	                if (httpConnection1.getStatus() != 200)
	                {
	                    messages.add(" FOR LINK TERMS OF USE, STATUS SHOULD BE 200, INSTEAD OF "+ status + driver.getCurrentUrl());
	                }
	            }
	        }catch(Exception e) {
	            messages.add(" PROBLEM WITH Terms of use, URL:- " + driver.getCurrentUrl());
	        }
	    }

	   
	    public void check_how_we_develop_link() throws InterruptedException {
	            try {
	                WebElement How_We_Devlope = driver.findElement(By.xpath(".//div[@class='hw-media-dialog-meta']/a[@target='_blank']"));
	                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", How_We_Devlope);
	                String How_We_Devlope_href = How_We_Devlope.getAttribute("href");
	                if (How_We_Devlope_href.isEmpty()) {
	                    messages.add(" href MISSING FOR 'LEARN HOW WE DEVELOP OUR CONTENT' LINK ON PAGE " + driver.getCurrentUrl());
	                } else {
	                    
	                    verifystatus httpConnection1 = new verifystatus(How_We_Devlope_href);
	                    int status = httpConnection1.testHttpConn();
	                    System.out.println("Learn How we develop our content link Status:- " + status);
	                    //Check Status of Terms of Use Link
	                    if (httpConnection1.getStatus() != 200) {
	                        messages.add(" FOR LINK LEARN HOW WE DEVELOP OUR CONTENT, STATUS SHOULD BE 200, INSTEAD OF " + status + driver.getCurrentUrl());
	                    }
	                }
	            } catch (Exception e) {
	                messages.add(" LEARN HOW WE DEVELOP OUR CONTENT LINK NOT PRESENT ON PAGE " + driver.getCurrentUrl());
	            }
	        }
	
	    public void Check_right_rail_Widgets() throws Exception {
	    	System.out.println("=========== Check Right Rail Widget ===========");
	    	
	    	Thread.sleep(3000);
		  	WebElement entry = new WebDriverWait(driver, 20).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='hw-programs-container']")));
	    	List<WebElement> widgets = entry.findElements(By.className("hw-widget"));
	       
	        int i = 1;
	        for (WebElement widget : widgets) 
	        {
	            WebElement title = widget.findElement(By.className("hw-widgetTitle"));
	            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", title);
	            System.out.println("Widget: " + i + " is : " + title.getText().trim()); //assert on title as well
	            
	            WebElement Description  = widget.findElement(By.className("hw-widgetDescription"));
	            String Desc = Description.getText();
	            
	            if (Desc.isEmpty()) {
	            	messages.add("DESCRIPTION IS MISSING ON THE WIDGET BOX :  " + i);
				}
	            else
	            {
	            System.out.println("Widget Description text : " + Desc);
	            }
	            WebElement Image = widget.findElement(By.className("hw-widgetImageContainer")).findElement(By.tagName("img"));
	            if (Image.getAttribute("src").isEmpty()) 
	            {
	                messages.add("IMAGE IS MISSING ON THE WIDGET BOX :  " + i);
	            }
	            else
	            {
	            	System.out.println("IMAGE SRC : " + Image.getAttribute("src"));
	            }
	            
	            WebElement a_tag = widget.findElement(By.xpath("//div[@class='hw-widget']["+i+"]//div[@class='hw-widgetLink']"));
	       
	            // CHECK ON HOVER - REVERSE COLORS
	           
	            WebElement we = widget.findElement(By.className("hw-widgetLink")).findElement(By.tagName("a"));
	            System.out.println("Button Background color : "+ we.getCssValue("background-color"));
	           
	            Actions action = new Actions(driver);
	            action.moveToElement(we).perform();
	            Thread.sleep(2000);
	            String value_Hover = we.getCssValue("background-color");
	            System.out.println("'ON HOVER - REVERSE COLORS' IS WORKING COLOR :" + value_Hover);
	            if (!value_Hover.equals("rgba(28, 68, 153, 1)") && !value_Hover.equals("rgb(28, 68, 153)")) 
	            {
	                messages.add("'VIEW ALL' BUTTON COLOR IS NOT CHANGED ON HOVER THE BUTTON "+ value_Hover);
	            }
	            System.out.println("---------------------------------------");
	            i++;
	                  
	        }
	        
	        if (messages.size() > 0) 
	    	{
	      	      for (String msg : messages) 
	      	      {
	      	        dispMessage = dispMessage + msg + "\n";
	      	      }
	      	}
	      	    AssertJUnit.assertTrue(dispMessage, dispMessage == "");	
	    
	    }
	    

}
