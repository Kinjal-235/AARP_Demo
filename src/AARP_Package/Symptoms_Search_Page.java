package AARP_Package;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.server.handler.FindElement;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
public class Symptoms_Search_Page {
	public WebDriver driver;
	  String URL = "https://healthtools-stage.aarp.org/health-centers#/symptoms";
	  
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
		public void TestPageTitleConditionT() throws Exception{
			List<String> messages = new ArrayList<String>();
			String dispMessage = "";
		    //driver.get("http://healthtools-stage.aarp.org/v2/aarp/dashboard#/conditionstreatments");
		   // driver.manage().window().maximize();
		    try{
		    	Thread.sleep(5000);
		    	//driver.navigate().refresh();
		    	WebElement title=driver.findElement(By.className("ht_title_sub"));
		    	System.out.println(title.getText());
		    	try{
		        	//String titleFirst=driver.findElement(By.xpath(".//h2[@class='ht_title_sub']/div/*[@class='ht_title_static ng-binding']")).getText();
		        	String titleFirst=driver.findElement(By.xpath(".//h2[@class='ht_title_sub']/div//*[@class='ht_title_static']")).getText();
		        	
		        	System.out.println(titleFirst);
		        	if(!titleFirst.equals("Health Tools")){
		    			messages.add("Health Tools text is missing inside Title on "+driver.getCurrentUrl());
		    		}
		    		try{
		    			String style =  driver.findElement(By.xpath(".//h2[@class='ht_title_sub']/div/*[@class='ht_title_static ng-binding']")).getCssValue("font-size");
		    			if(!style.equals("45px")){
		    				messages.add("Font size of Health Tools text should be 45px. It should be Not "+style+" on "+driver.getCurrentUrl());
		    			}
		    			System.out.println("Size of Font is: "+style);
		    		}catch(Exception e){
		    			
		    		}
		    	}
		    	catch(Exception e) {
		    		messages.add("Health Tools text is missing inside Title on " +driver.getCurrentUrl());
		    	}
		    	
		    	
		    	//Check For Title Symptoms
		    	try {
		    		String titleSecond=driver.findElement(By.xpath(".//h2[@class='ht_title_sub']/span[@class='ht_bold_text ht_title_dynamic hidden-xs ng-binding']")).getText();
		    		System.out.println(titleSecond);
		    		if(!titleSecond.equals("Symptoms")){
		    			messages.add("Symptoms text is missing inside Title on "+driver.getCurrentUrl());
		    		}
		    		//Check style of font
		    		try {
		    			String style1 =  driver.findElement(By.xpath(".//h2[@class='ht_title_sub']/span[@class='ht_bold_text ht_title_dynamic hidden-xs ng-binding']")).getCssValue("font-size");
		    			if(!style1.equals("45px")){
		    				messages.add("Font size of Symptoms text should be 45px. It should be Not "+style1 + " on "+driver.getCurrentUrl());
		    			}
		    			System.out.println("Size of Font is: "+style1);
		    			
		    			String textWeight = driver.findElement(By.xpath(".//h2[@class='ht_title_sub']/span[@class='ht_bold_text ht_title_dynamic hidden-xs ng-binding']")).getCssValue("font-weight");
		    			if(!textWeight.equals("700")){
		    				messages.add("Font weight of Symptoms text should be 700. It should not be "+textWeight +" on "+driver.getCurrentUrl());
		    			}
		    			System.out.println(textWeight);
		    		} catch (Exception e) {
						e.printStackTrace();
					}
					
				} catch (Exception e) {
					messages.add("Symptoms text is missing inside Title on "+driver.getCurrentUrl());
				}
		    
		    }catch (Exception e) {
		    	messages.add("Title is missing on "+driver.getCurrentUrl());
			}
		   
		    if (messages.size() > 0) {
		      for (String msg : messages) {
		        dispMessage = dispMessage + msg + "\n";
		                  }
		                }
		    AssertJUnit.assertTrue(dispMessage, dispMessage == "");  
		       
		}
	  
	  
		@Test(priority=2)
		public void TestSearchByTabConditionT() throws IOException, InterruptedException{
			List<String> messages = new ArrayList<String>();
			String dispMessage = "";
			//driver.get("http://healthtools-stage.aarp.org/v2/aarp/dashboard#/conditionstreatments");
			Thread.sleep(5000);
			try{
			List<WebElement> tabs =  driver.findElements(By.xpath(".//div[@class='ht_content col-lg-12']/ul[@id='htTabs']/li"));
			System.out.println(tabs.size());
			try {
		    	if(!tabs.get(0).getText().equals("Diseases & Conditions")){
		    		messages.add("1st TAB is not Diseases & Conditions on "+driver.getCurrentUrl());
		    	}
		    	if(!tabs.get(1).getText().equals("Symptoms")){
		    		messages.add("2nd TAB is not Symptoms on "+driver.getCurrentUrl());
		    	}
		    	if(!tabs.get(2).getText().equals("Drugs")){
		    		messages.add("3rd TAB is not Drugs on "+driver.getCurrentUrl());
		    	} 
		    	if(!tabs.get(3).getText().equals("Health Articles")){
		    		messages.add("4th TAB is not Health Articles on "+driver.getCurrentUrl());
		    	} 
			} catch (Exception e) {
				// TODO: handle exception
			}
			//Check size of font for Title of Tags
			try {
				String CandT =  tabs.get(0).getCssValue("font-size");
					if(!CandT.equals("16px"))
					{
						messages.add("Font size of Diseases & Conditions text should be 16px. It should be Not "+CandT+" on "+driver.getCurrentUrl());
					}
						System.out.println("Size of Font is: "+CandT);
					} catch (Exception e) {
						e.printStackTrace();
				}
			
			//Check Active Tab
			try{
				driver.navigate().refresh();
			    	Thread.sleep(3000);
			  		if(driver.findElement(By.id("htTabs")).findElements(By.tagName("li")).get(1).getAttribute("class").indexOf("ht_active_tab")!=-1){
					
					}
					else
					{
			    		messages.add("Symptoms TAB is not Highlighted on page load on "+driver.getCurrentUrl());
					}
			    }
				catch(Exception e)
				{	
						e.printStackTrace();
				}
			}
			catch(Exception e){
				messages.add("TABs are missing on "+driver.getCurrentUrl());
			}
			if (messages.size() > 0) {
				for (String msg : messages) {
					dispMessage = dispMessage + msg + "\n";
				}
			}
			AssertJUnit.assertTrue(dispMessage, dispMessage == "");
		}

		
		@Test(priority=3)
		public void TestSearchBoxConditionT() throws Exception{
			List<String> messages = new ArrayList<String>();
			String dispMessage = "";
			
		    // driver.get("http://healthtools-stage.aarp.org/v2/aarp/dashboard#/conditionstreatments");
			 
		    try{
		    	WebElement searchSection = new WebDriverWait(driver, 20).until(ExpectedConditions.visibilityOfElementLocated(By.className("ht_search_section")));
		    	
		    	try{
		    		
		    		WebElement searchBox = searchSection.findElement(By.id("ht_symptom_txt"));
		    	
		    		String placeHolder=searchBox.getAttribute("placeholder");
		    		if(!placeHolder.equals("Enter symptom")){
		    			messages.add("Placeholder text inside the Search text box should be 'Enter symptom' on "+driver.getCurrentUrl());
		    		}
		    		searchBox.clear();
		    		searchBox.sendKeys("abdo");
		    		String textColor=searchBox.getCssValue("color");
		    		System.out.println(textColor);
		    		
		    		if(!textColor.equals("rgba(85, 85, 85, 1)") && !textColor.equals("rgb(85, 85, 85)")){
		    			messages.add("Color of text inside Search text box should be rgba(85, 85, 85, 1) "+driver.getCurrentUrl());
		    		}
		    			    		
		    		
		    		List<WebElement> typeahead = searchSection.findElement(By.className("typeahead")).findElements(By.tagName("li"));
		    	    System.out.println(typeahead.size()+ " " + typeahead.get(4).getText());
		    	
		    	    typeahead.get(4).findElement(By.tagName("a")).click();
		    	    Thread.sleep(3000);
		    	   }
		    	catch (Exception e) 
		    	{
		    	    	messages.add("Search text box missing on "+driver.getCurrentUrl());
				}
		    	    
		    	
		    	try{
		    		
		    		System.out.println("hello");
		    		WebElement searchBoxWrapper = searchSection.findElement(By.xpath("//div[@class='ht_search_wrapper input-group']"));
		    		
		    		
		    		WebElement SrchButton = searchBoxWrapper.findElement(By.className("ht_searchbtn_wrapper"));
		    		
		    		String backColor=SrchButton.getCssValue("background-color");
		    		System.out.println("Search button color : "+ backColor);
		    		if(!backColor.equals("rgba(255, 0, 0, 1)"))
		    		{
		    			messages.add("Search button wrapper background color should be #F00 on "+driver.getCurrentUrl());
		    		}
		    		WebElement searchBtn = searchBoxWrapper.findElement(By.className("ht_search_btn")); 
		    			    		
		    		String glassIcon = searchBtn.findElement(By.className("glyphicon-search")).getCssValue("content");
		    		String glassIconSize = searchBtn.findElement(By.className("glyphicon-search")).getCssValue("font-size");
		    		String glassIconColor = searchBtn.findElement(By.className("glyphicon-search")).getCssValue("color");
		    		System.out.println("glass icon ---> "+glassIcon+"  "+glassIconSize+"  "+glassIconColor);
		    		if(!glassIconSize.equals("25px"))
		    		{
		    			messages.add("Font size of magnifier icon inside search button should be 25px on "+driver.getCurrentUrl());
		    		}
		    		if(!glassIconColor.equals("rgba(255, 255, 255, 1)"))
		    		{
		    			messages.add("Font color of magnifier icon inside search button should be rgba(255, 255, 255, 1) on "+driver.getCurrentUrl());
		    		}
		    		//Thread.sleep(2000);
		    		//searchBtn.click();
		   	try{
		    			Thread.sleep(5000);
		    			
		    			//WebElement searchResult=  new WebDriverWait(driver, 20).until(ExpectedConditions.visibilityOfElementLocated(By.className("ht_content_wrapper"))).findElement(By.className("ht_content ")).findElement(By.className("ht_main_panel")).findElement(By.className("ht_panel_content_wrapper")).findElement(By.className("ht_tab_content_wrapper")).findElement(By.className("ht_tab_content_wrapper")).findElement(By.className("ht_tab_content")).findElement(By.id("htConditionAndTreatment")).findElement(By.className("ht_condition_result_section")).findElement(By.className("ht_conditions_container")).findElement(By.className("resultwrapper")).findElement(By.id("lc-overview")).findElement(By.className("ng-scope")).findElement(By.className("ng-binding")).findElement(By.tagName("p"));
		    	
		    		   WebElement overviewSection =  new WebDriverWait(driver, 20).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='symptomsCauses']/div")));
		    		
		    			 
		    			 System.out.println(overviewSection.getText());
		    			if(overviewSection.getText().trim().isEmpty()){
		    				messages.add("Overview section empty on "+ driver.getCurrentUrl());
		    			}
		    			
		    			driver.navigate().back();
		    		}catch (Exception e) {
						messages.add("Search Result missing on "+driver.getCurrentUrl()+e.toString());
					}
		    	}catch (Exception e) {
					messages.add("Search button with magnifier icon missing on "+driver.getCurrentUrl());
				}
		       }catch (Exception e) {
				messages.add("Search section is missing on "+driver.getCurrentUrl());
			}
		    if (messages.size() > 0) {
				for (String msg : messages) {
					dispMessage = dispMessage + msg + "\n";
				}
			}
			AssertJUnit.assertTrue(dispMessage, dispMessage == "");
		}
		
		@Test(priority=4)
		public void TestTalixLogoConditionT() throws Exception{
			List<String> messages = new ArrayList<String>();
			String dispMessage = "";
		    //driver.get("http://healthtools-stage.aarp.org/v2/aarp/dashboard#/conditionstreatments");
		    try{
		    	WebElement logo=driver.findElement(By.className("ht_healthline_logo"));
		    	String bgImage=logo.getCssValue("background");
		    	System.out.println(bgImage);
		    	if(!bgImage.equals("rgba(0, 0, 0, 0) url(\"https://healthtools-stage.aarp.org/partner/aarp/images/new/Talix-Logo-Powered-by.png\") no-repeat scroll 0% 0% / auto padding-box border-box")){
		    		messages.add("Talix Logo image is missing on "+driver.getCurrentUrl());
		    		
		    	}
		    }catch (Exception e) {
				messages.add("Talix Logo is missing on "+driver.getCurrentUrl());
			}
		    if (messages.size() > 0) {
				for (String msg : messages) {
					dispMessage = dispMessage + msg + "\n";
				}
			}
			AssertJUnit.assertTrue(dispMessage, dispMessage == "");
		}
		
		@Test(priority=5)
		public void TopSymptomsSectionConditionT() throws  IOException, InterruptedException
		{
			List<String> messages = new ArrayList<String>();
			String dispMessage = "";
			
		    // driver.get("http://healthtools-stage.aarp.org/v2/aarp/dashboard#/conditionstreatments");
			Thread.sleep(5000); 
		    try{
		    	WebElement Tp_symptm = driver.findElement(By.xpath("//h2[@class='col-lg-12']"));
				Tp_symptm.getText();
				if (!Tp_symptm.getText().equals("Top Symptoms")) {
					messages.add("Top Symptoms is not displayed "+driver.getCurrentUrl());
				}
				//Check size of font for Title FL center
				try {
					String Tp_symptmTextSize = Tp_symptm.getCssValue("font-size");
					if(!Tp_symptmTextSize.equals("30px")){
						messages.add("Font size Top Symptoms text should be 30px. It should be Not "+Tp_symptm.getCssValue("font-size")+" on "+driver.getCurrentUrl());
					}
							System.out.println("Size of Font is: "+Tp_symptmTextSize);
							System.out.println();
						} catch (Exception e) {
							e.printStackTrace();
					}
				//Check weight of the text "Featured Learning Centers"
				try {
					String Tp_symptmTextWeight = Tp_symptm.getCssValue("font-weight");
					if(!Tp_symptmTextWeight.equals("500")){
						messages.add("Font Weight Top Symptoms text should be 500. It should be Not "+Tp_symptm.getCssValue("font-weight")+" on "+driver.getCurrentUrl());
					}
							System.out.println("Weight of Font is: "+Tp_symptmTextWeight);
						
						} catch (Exception e) {
							e.printStackTrace();
					}
				//Check LC info Text
				try {
					WebElement infoText= driver.findElement(By.xpath("//div[@class='ht_text']"));
					if(!infoText.getText().equals("What's causing your ankles to swell or that ache in your forearms? Enter your symptom(s) or choose from symptoms below to find out possible causes.")){
						messages.add("Unexpected Text "+infoText.getText()+" on "+driver.getCurrentUrl());
					}
				
				} catch (Exception e) {
					messages.add("Info Text is not is not availble"+driver.getCurrentUrl());
				}
				// Check availability of LC list
				try {
					List<WebElement> syptm_list =  driver.findElements(By.xpath("//html//div[@class='ht_symptoms_items row']/div"));
					
					System.out.println(syptm_list.size());
					for(WebElement e : syptm_list) 
					{
						System.out.println(e.getText());
					}
				} catch (Exception e) {  
					// TODO: handle exception
				}
			} catch (Exception e)
		    {
				messages.add("Top Symptoms is not displayed "+driver.getCurrentUrl());
			}
		    if (messages.size() > 0) {
				for (String msg : messages) {
					dispMessage = dispMessage + msg + "\n";
				}
			}
			AssertJUnit.assertTrue(dispMessage, dispMessage == "");
		}
		   
		
}
