package AARP_Package;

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
import org.testng.AssertJUnit;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LC_Landing {
	WebDriver driver;
	List<String> messages = new ArrayList<String>();
	String dispMessage = "";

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
	public void Check_Sub_Hero() throws Exception {

		wait_for_the_presence_of_dashboard_body_and_locate_banner();
		//Click on First article from the Sub Hero section.
	    Click_on_First_article_from_the_Sub_Hero_section();

	}
	
	@Test(priority = 3)
	public void click_on_Show_All_button_from_right_rail() throws Exception {

		
		// click on Show All button from right rail section
		click_on_Show_All_button_from_right_rail_section();

	}
	
	@Test(priority = 4)
	public void Check_LC_Page_Contents() throws Exception {

	// Check the Page Contents are present or not
		check_LC_title();

	}
	
	@Test(priority = 5)
	public void Check_Right_rail_Widget() throws Exception {

	// click on Show All button from right rail section
		Check_Right_rail_Widget_Image_Title_and_Link();

	}
	
	@Test(priority = 6)
	public void check_Top_Learning_Centers_Total_links_check_link_hover() throws Exception {

	// check Top Learning Centers Total link links check link_hover
		check_Top_Learning_Centers_Total_link_links_check_link_hover();

	}
	
	@Test(priority = 7)
	public void Check_0_9_links() throws Exception {

	// Check 0_9
		Check0_9();

	}
	
	@Test(priority = 8)
	public void Chec_A_Z_Listing_Tab() throws Exception {

	// Click on A To Z Listing Tab
		CheckAToZSection();

	}
	public void check_sign_in() throws Exception {

		Thread.sleep(3000);
		System.out.println("========== Check Sign in form Heading ==========");

		String random_user = "q2_jun_ship0166";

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

	
	public void  Click_on_First_article_from_the_Sub_Hero_section() throws Exception {
		
		Thread.sleep(7000);
		System.out.println("============= Check for UHC Article =============");
		try {

		WebElement Sub_Hero_List1 = new WebDriverWait(driver, 20).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='sub-hero-section']")));

			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Sub_Hero_List1);

			WebElement Sub_Hero_List2 = new WebDriverWait(driver, 20).until(ExpectedConditions
						.visibilityOfElementLocated(By.xpath("//div[@class='sub-hero-section']/div[1]")));
				
			String src1 = "";
				try {
					WebElement Button_element_CTA = Sub_Hero_List2.findElement(By.tagName("article")).findElement(By.tagName("a"));
				
					src1 = Button_element_CTA.getAttribute("href");
	
					verifystatus httpConnection1 = new verifystatus(src1);
					if (httpConnection1.testHttpConn() != 200) 
					{
						messages.add(" CTA link for UHC Container is broken " + src1);

					} else 
					{
						driver.navigate().to(src1);
					}
				} catch (Exception e) {
					messages.add(" CTA link for UHC container 1 is missing " + src1);
				}
			
		} catch (Exception e) {
			System.out.println(" Sub hero section is missing ");

		}	
	}
	
	public void click_on_Show_All_button_from_right_rail_section () throws Exception
	{
							Thread.sleep(3000);
						WebElement ArticlePage_Element = null;
						try {
							ArticlePage_Element = new WebDriverWait(driver, 20).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[@class='hw-header-h1']")));
							((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", ArticlePage_Element);
						
							
							// Check LC Right rail
							try 
							{
				
							WebElement Right_rail_LC = new WebDriverWait(driver, 20).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='hw-topic-container']")));
											
							try
							{
							WebElement Show_ALL_btn_Element =  new WebDriverWait(driver, 20).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@class='hw-topic-showAll hw-focus-element']")));
							System.out.println( Show_ALL_btn_Element.getText() + " button is displaying");
							Show_ALL_btn_Element.click();
							}catch (Exception e) {
								System.out.println("Show All Button is missing " + e.toString());
							}
									
							} catch (Exception e) {
								System.out.println("Right Rail Learnig Center section is missing " + e.toString());
							}
										
						} catch (Exception e) {
							System.out.println("Page Contents are missing : " + e.toString());
						}
		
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

	
	// LC Code 
	
public void check_LC_title() throws InterruptedException{
			
	Thread.sleep(7000);
	String LC_URL = driver.getCurrentUrl();
	
	if (LC_URL.indexOf("health/health-centers") != -1)
	{
		System.out.println("Link redirected to Learing Center Landing page");		
	
	
	System.out.println("=== Check Page Title ===");
	        
			WebElement	entry_1 = driver.findElement(By.xpath(".//div[@id='hl-div-twocol-body']/div[@class='col-xs-12 col-sm-12 col-lg-9']"));
			String title = entry_1.findElement(By.tagName("h1")).getText();
			System.out.println("Title is:"+title);
			//Check Page Title
			
	        if (!title.equals("Learning Centers")) {
	            messages.add("LC LANDING PAGE HAS TITLE: 'Learning Centers' AND IS SHOWING: " + title+" On Learning Center Landing Page, URL:- "+driver.getCurrentUrl());
	        }
	        System.out.println("=== Check Tabs on LC Landing page ===");
	        //Check Tabs on LC Landing page
	        WebElement tabs = entry_1.findElement(By.id("topicTabs")).findElement(By.tagName("ul"));
	        WebElement tab_1_TopLearningCenters = tabs.findElements(By.tagName("li")).get(0);
	        WebElement tab_2_AToZListing = tabs.findElements(By.tagName("li")).get(1);
	        //Check Top Learning Center Tab is selected By default
	       
	        String value = tab_1_TopLearningCenters.getAttribute("class");
	       
	        if (value.equals("selected ")) {
	            System.out.println("'Top Learning Centers' is selected by-default, as expected");
	        } else {
	            messages.add("'Top Learning Centers' should be selected by default:-" + value+ " on Learning Center Landing Page, URL:- "+driver.getCurrentUrl());
	        }
	       
	        System.out.println("=== Check tabs on LC page and their names ===");
	        //Check Tab names
	        if (!(tab_1_TopLearningCenters.getText()).equals("Top Learning Centers") && !(tab_2_AToZListing.getText()).equals("A to Z Listing")) {
	            messages.add("Should display 2 tabs, named as 'Top Learning Centers' AND 'A to Z Listing' as expected"+ " on Learning Center Landing Page, URL:- "+driver.getCurrentUrl());
	        }
	        else
	        {
	        	System.out.println("Tab 1 Name is "+ tab_1_TopLearningCenters.getText() );
	 	        System.out.println("Tab 2 Name is "+ tab_2_AToZListing.getText() );
	        }
	        
	        System.out.println("=== Check Presence of  En Español link ===");
	      //Check Presence of En Espa ol link
	      		try {
	      			WebElement Spanish = new WebDriverWait(driver, 50).until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//a[@id='lcLang-hw']")));
	      			System.out.println("Spanish link name: "+ Spanish.getText());
	      			
	      		
	                  Thread.sleep(2000);
	                  Spanish.click();
	      			
	      			Thread.sleep(5000);
	      			WebElement English = new WebDriverWait(driver, 50).until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//a[@id='lcLang-hw']")));
	      			System.out.println("Link after Click:- "+English.getText());
	      			Thread.sleep(5000);
	      			if(!English.getText().equals("In English")){
	      				messages.add("After Click link should be 'In English' instead of "+ English.getText() +" url "+ driver.getCurrentUrl());
	      			}
	      			
	      			English.click();
	      			Thread.sleep(5000);
	      			WebElement Spanish2 = new WebDriverWait(driver, 50).until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//a[@id='lcLang-hw']")));
	      			System.out.println("Link after Clicking on English Link :- "+Spanish2.getText());
	      			if(!Spanish2.getText().equals("En Español")){
	      				messages.add("After Clicking on Enlish link, link should be 'En Espa ol' instead of "+ Spanish2.getText() +" url "+ driver.getCurrentUrl());
	      			}
	      			
	      		} catch (Exception e) {
	      			messages.add("Spanish link is missing at right rail, URL:- "+driver.getCurrentUrl());
	      		}
	  }

else 
{
	System.out.println("Link redirected to Wrong page");
}	
        if (messages.size() > 0) {
  	      for (String msg : messages) {
  	        dispMessage = dispMessage + msg + "\n";
  	                  }
  	                }
  	    AssertJUnit.assertTrue(dispMessage, dispMessage == "");
}

public void Check_Right_rail_Widget_Image_Title_and_Link() throws Exception{
	
	 System.out.println("=== Check Right rail Widget Image, Title and Link ===");
	WebElement entry = driver.findElement(By.id("hl-div-twocol-body")).findElement(By.id("hl-div-twocol-rc"));
	List<WebElement> widgets = entry.findElements(By.className("hl-icon-box"));
    
    int i = 0;
    for (WebElement widget : widgets) 
    {
        WebElement title = widget.findElement(By.className("title"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", title);
        System.out.println("Widget: " + (i + 1) + " is : " + title.getText().trim()); //assert on title as well
        WebElement Image = widget.findElement(By.className("hl-icon-box-content")).findElement(By.tagName("img"));
        if (Image.getAttribute("src").isEmpty()) 
        {
            messages.add("IMAGE IS MISSING ON THE WIDGET BOX :  " + (i + 1));
        }
        String link = widget.findElement(By.tagName("a")).getAttribute("href");
        if (link.isEmpty()) 
        {
            messages.add("LINK IS BROKEN IN THE WIDGET BOX :  " + (i + 1));
        }
        // CHECK ON HOVER - REVERSE COLORS
        System.out.println("=== Check On HOVER -REVERSE COLORS of widget button ===");
        
        Actions action = new Actions(driver);
        WebElement we = widget.findElement(By.tagName("a"));
        System.out.println(we.getCssValue("background-color"));
        System.out.println("aaaaa");
        action.moveToElement(we).perform();
        Thread.sleep(2000);
        String value_Hover = we.getCssValue("background-color");
        System.out.println("'ON HOVER - REVERSE COLORS' IS WORKING COLOR :" + value_Hover);
        if (!value_Hover.equals("rgba(28, 68, 153, 1)") && !value_Hover.equals("rgb(28, 68, 153)")) 
        {
            messages.add("'VIEW ALL' BUTTON COLOR IS NOT CHANGED ON HOVER THE BUTTON "+ value_Hover);
        }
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


public void check_Top_Learning_Centers_Total_link_links_check_link_hover() throws Exception
{
	WebElement LCs = driver.findElement(By.xpath(".//div[@class='HwCategoryListContent']"));
	//Check Column 1
	WebElement column1 = LCs.findElement(By.className("HwCategoryColumn"));
  
    //Check Column 1 List
    List<WebElement> column1List = column1.findElements(By.tagName("li"));

	
    int Column1size = column1List.size();
   
    
    System.out.println("Total number of links are : " + Column1size );
   
    for (int i = 0; i < Column1size; i++) {
    	//Get Article name
		String a1 =  column1List.get(i).getText();
		//System.out.println(a);
		WebElement lc1 = column1List.get(i).findElement(By.tagName("a"));
		System.out.println(lc1.getText());
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", lc1);
        String lc_href = lc1.getAttribute("href");
        //Check href is empty or not
        if (lc_href.isEmpty()) {
            messages.add("LC LINK HAS 'href' TAG MISSING AND LC NAME IS: " + lc1.getText());
        } 
        //Check broken url
        else {
          
        }
        //Check url contains /channel or not
        if (lc_href.contains("/channel")) {
			messages.add("LC Articles should not contain Channel wise article"+ "Article Name:- "+a1 + "URL:- "+ lc_href);
		}
   
    }
   
    if (messages.size() > 0) {
	      for (String msg : messages) {
	        dispMessage = dispMessage + msg + "\n";
	                  }
	                }
	    AssertJUnit.assertTrue(dispMessage, dispMessage == "");
}


public void Check0_9() throws Exception {
	System.out.println("=== Check 0_9 ===");
	
	List<String> messages = new ArrayList<String>();
	String dispMessage = "";
	Thread.sleep(2000);
	List<WebElement> tablist=driver.findElement(By.className("yui-nav-1")).findElements(By.tagName("li"));
	tablist.get(1).click();
	Thread.sleep(2000);
	List<WebElement> mnlist = driver.findElements(By.xpath(".//div[@class='HwListIndexInner']/ol/li/a"));
	mnlist.get(25).click();
	Thread.sleep(4000);
	System.out.println(driver.getCurrentUrl());		
	List<WebElement> ContainerList = driver.findElement(By.className("HwListSection")).findElements(By.tagName("li"));
	System.out.println(ContainerList.size());
	
	for (int i = 0; i< ContainerList.size(); i++) {
		String ContainerLink_Href = ContainerList.get(i).findElement(By.tagName("a")).getAttribute("href");
		System.out.println(ContainerLink_Href);
		
		if(ContainerLink_Href.isEmpty()){
			messages.add("href is not present for Container Link Index : "+ContainerList.get(i).findElement(By.tagName("a")).getText());
		}
		
		//Check url contains /Healthwise or not
        if (!ContainerLink_Href.contains("/healthwise/")) {
			messages.add("Not Healthwise Artcile"+ "Article Name:- "+ContainerList.get(i).findElement(By.tagName("a")).getText() + "URL:- "+ ContainerLink_Href);
		}
   	}
		
	if (messages.size() > 0) {
  	      for (String msg : messages) {
  	        dispMessage = dispMessage + msg + "\n";
  	                  }
  	                }
  	    AssertJUnit.assertTrue(dispMessage, dispMessage == "");
	}

public void CheckAToZSection() throws Exception {
	
			driver.navigate().to("https://stage-medicare.uhc.com/wellness/health/health-centers");
	
	
	Thread.sleep(2000);
	List<String> messages = new ArrayList<String>();
	List<String> SubIndexLinks = new ArrayList<String>();
	List<String> IndexLink = new ArrayList<String>();
	String dispMessage = "";
	Thread.sleep(10000);
	List<WebElement> tablist = driver.findElement(By.className("yui-nav-1")).findElements(By.tagName("li"));
	System.out.println("=== Click on A To Z Listing Tab ===");
	//Click on A To Z Listing Tab
	tablist.get(1).click();
	Thread.sleep(5000);
	List<WebElement> mainlist = driver.findElements(By.xpath(".//div[@class='HwListIndexInner']/ol/li[not (@class='HwIndexItemCurrentToken')]"));
	
		for (int k =0; k <mainlist.size(); k++) {
		String Link1_Href = mainlist.get(k).findElement(By.tagName("a")).getAttribute("href");
		System.out.println(Link1_Href);
		//check href of Index Alphabets 
		if(Link1_Href.isEmpty()){
			messages.add("href is not present for Index Alphabate: "+mainlist.get(k).findElement(By.tagName("a")).getText());
		}
		else{
			  IndexLink.add(Link1_Href);
			
		}
		
	}
	for (int i = 0; i < (IndexLink.size()-1); i++) 
	{
		Thread.sleep(2000);
		//Click on Index A To Z link
		driver.get(IndexLink.get(i));
		//System.out.println(lcLinks.get(i));
        Thread.sleep(5000);
		List<WebElement> sublist=driver.findElement(By.id("HwListSubIndex")).findElements(By.tagName("a"));
		for (int j = 0; j < sublist.size(); j++) 
		{
			String sub_Href =sublist.get(j).getAttribute("href");
			//check href of Sub Index Alphabets 
			 System.out.println("2nd ---  "+sub_Href);
			 if(sub_Href.isEmpty())
			 {
					messages.add("href is not present for Sub Index Alphabate: "+sublist.get(j).getText());
			  }
			 else
			 {
				 
			 SubIndexLinks.add(sub_Href);
			 }
		}        
	}
	for (int k = 0; k < (SubIndexLinks.size()); k++) 
	{
		
		driver.get(SubIndexLinks.get(k));
		 Thread.sleep(2000);
		 //Click on Sub Index Alphabets 
		System.out.println(SubIndexLinks.get(k));
		
	
		Thread.sleep(5000);
		List<WebElement> Containerlsts= driver.findElement(By.xpath(".//div[starts-with(@class,'HwListSection')]")).findElements(By.tagName("li"));
		
		for (int l = 0; l < Containerlsts.size(); l++) 
		{
			String ContainerLists_Href = Containerlsts.get(l).findElement(By.tagName("a")).getAttribute("href");
			//Check href oh Container Article link
			System.out.println(ContainerLists_Href);
			if(ContainerLists_Href.isEmpty())
			 {
					messages.add("href is not present for Container Article List: "+Containerlsts.get(l).findElement(By.tagName("a")).getText());
			  }
			
			
			//Check url contains /Healthwise or not
            if (!ContainerLists_Href.contains("/healthwise/")) {
				messages.add("Not Healthwise Artcile"+ "Article Name:- "+Containerlsts.get(l).findElement(By.tagName("a")).getText() + "URL:- "+ ContainerLists_Href);
			}
			
		}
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
