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
public class Drug_a_z_tool {

	public WebDriver driver;
	  String URL = "https://healthtools-stage.aarp.org/health-centers#/drug-directory";
	//@BeforeMethod
	//public void clearDriver() {
//	    driver.manage().deleteAllCookies();
	//  }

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
	
	public void TestPageTitleDrugs() throws IOException{
		List<String> messages = new ArrayList<String>();
		String dispMessage = null;
	    //driver.get("http://healthtools-stage.aarp.org/aarp/dashboard");
	    
	    driver.get(URL);
	   // driver.manage().window().maximize();
	    try{
	    	Thread.sleep(5000);
	    	driver.navigate().refresh();
	    	WebElement title=driver.findElement(By.className("ht_title_sub"));
	    	System.out.println(title.getText());
//	    	if(!title.getText().equals("Health Tools")){
//	    		messages.add("Proper title is missing");
//	    	}
	    
	    }catch (Exception e) {
	    	messages.add("Title is missing");
		}
	    if (messages.size() > 0) {
			for (String msg : messages) {
				dispMessage = dispMessage + msg + "\n";
			}
		}
		AssertJUnit.assertTrue(dispMessage, dispMessage == null);
	}


	@Test(priority=2)
	
	public void TestSearchByTabDrugs() throws IOException{
		List<String> messages = new ArrayList<String>();
		String dispMessage = "";
		//driver.get("http://healthtools-stage.aarp.org/v2/aarp/dashboard#/conditionstreatments");
	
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
		}try {
			String CandT =  tabs.get(2).getCssValue("font-size");
			if(!CandT.equals("16px"))
			{
				messages.add("Font size of Drugs text should be 16px. It should be Not "+CandT+" on "+driver.getCurrentUrl());
			}
				System.out.println("Size of Font is: "+ CandT);
			} catch (Exception e) {
				e.printStackTrace();
		}
	
	//Check Active Tab
	try{
		driver.navigate().refresh();
	    	Thread.sleep(3000);
	  		if(driver.findElement(By.id("htTabs")).findElements(By.tagName("li")).get(2).getAttribute("class").indexOf("ht_active_tab")!=-1){
			
			}
			else
			{
	    		messages.add("Drugs TAB is not Highlighted after clicking Drugs TAB "+driver.getCurrentUrl());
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
	public void TestDrugRadioBtns() throws IOException{
		List<String> messages = new ArrayList<String>();
		String dispMessage = null;
	    // driver.get("http://healthtools-stage.aarp.org/aarp/dashboard");
		
		driver.get(URL);
	    
		
	    try{
	    	/*Thread.sleep(5000);*/
	    	//driver.navigate().refresh();
	    	/*List<WebElement> tabs=driver.findElement(By.id("htTabs")).findElements(By.tagName("li"));
	    	tabs.get(2).click();*/
	    	
	    	try{
	    	Thread.sleep(5000);
	    		
	    	List<WebElement> btns=driver.findElements(By.className("ht_radio"));
	    	System.out.println("Total Button :"+ btns.size());
	    	String[] ss={"Drug A-Z","Drug Interactions","Drug Comparison","Pill Identifier"};
	    	for(int i=0;i<btns.size();i++){
	    		System.out.println(btns.get(i).getAttribute("value"));
	    		if(btns.get(i).getAttribute("value").indexOf(ss[i])!=-1){
	        		
	        	}else{                                 
	        		messages.add("Drugs radio Buttons are not arranged in expected order");
	        	}
	    	}
	    	}catch (Exception e) {
	    		messages.add("Radio Buttons are missing");
			}
	       	                                                                                                                            
	    }catch (Exception e) {
	    	messages.add("Drug radiobutton are missing" +e.toString());                                                                                         
	    			
		}
	    if (messages.size() > 0) {
			for (String msg : messages) {
				dispMessage = dispMessage + msg + "\n";
			}
		}
		AssertJUnit.assertTrue(dispMessage, dispMessage == null);
	}

	@Test(priority=4)
		public void DrugAtoZ(){
			List<String> messages = new ArrayList<String>();
			String dispMessage = null;
		//	driver.get("http://healthtools-stage.aarp.org/aarp/dashboard");
			//driver.manage().window().maximize();
			try {
				//driver.navigate().refresh();
				List<WebElement> drugs2 =driver.findElement(By.id("htTabs")).findElements(By.tagName("li"));
				Thread.sleep(3000);
				drugs2.get(2).click();
				System.out.println(drugs2.get(2).getText());
				Thread.sleep(3000);
				WebElement txtbox=driver.findElement(By.id("drugName"));
			    txtbox.sendKeys("Abacavir");
				Thread.sleep(3000);
				WebElement search= driver.findElement(By.id("ht_drug_a_to_z")).findElement(By.className("ht_search_wrapper")).findElement(By.className("ht_searchbtn_wrapper")).findElement(By.className("ht_search_btn"));
				
				System.out.println(driver.findElement(By.className("ht_search_wrapper")).findElement(By.className("typeahead")).findElements(By.className("ng-scope")).get(0).findElement(By.tagName("a")).getText());
				
				driver.findElement(By.className("ht_search_wrapper")).findElement(By.className("typeahead")).findElements(By.className("ng-scope")).get(0).findElement(By.tagName("a")).click();
				
				search.submit();
				
				Thread.sleep(2000);
				System.out.println(driver.getCurrentUrl());
				driver.navigate().back();
			} catch (Exception e) {
				messages.add("Drug A-Z is not working");
			}
			
			if (messages.size() > 0) {
				for (String msg : messages) {
					dispMessage = dispMessage + msg + "\n";
				}
			}
			AssertJUnit.assertTrue(dispMessage, dispMessage == null);	
			}

	@Test(priority=5)
	
	public void druginteraction(){
		
		List<String> messages = new ArrayList<String>();
		String dispMessage = null;
	//	driver.get("http://healthtools-stage.aarp.org/aarp/dashboard");
		//driver.manage().window().maximize();
		
		try {
			Thread.sleep(3000);
			
			/*List<WebElement> drugs =driver.findElement(By.id("htTabs")).findElements(By.tagName("li"));
			
			drugs.get(2).click();
			System.out.println(drugs.get(2).getText());
			Thread.sleep(3000);*/
			//WebElement Druginteraction=driver.findElement(By.xpath("//*[@id='htDrugview']/div[1]/label[2]/input"));
			try{
			/*driver.navigate().refresh();*/
			List<WebElement> druginteraction= driver.findElement(By.id("htDrugview")).findElement(By.className("ht_radio_btn_wrapper")).findElements(By.className("ng-scope"));
			Thread.sleep(2000);
			druginteraction.get(1).click();
			Thread.sleep(2000);
			try{
			/*driver.navigate().refresh();	*/
			Thread.sleep(3000);
			WebElement textbox= driver.findElement(By.id("drug"));
			textbox.sendKeys("abacavir");
			Thread.sleep(3000);
	        try{
	        	//driver.navigate().refresh();	
	        	Thread.sleep(3000);
		
	        	WebElement search1= driver.findElement(By.className("ht_search_wrapper")).findElement(By.className("ht_search_btn"));
	        //System.out.println(driver.findElement(By.className("ht_search_wrapper")).findElement(By.className("typeahead")).findElements(By.className("ng-scope")).get(0).findElement(By.tagName("a")).getText());
				
				String drugName=driver.findElement(By.className("ht_search_wrapper")).findElement(By.className("typeahead")).findElements(By.className("ng-scope")).get(0).findElement(By.tagName("a")).getText();
			
				driver.findElement(By.className("ht_search_wrapper")).findElement(By.className("typeahead")).findElements(By.className("ng-scope")).get(0).findElement(By.tagName("a")).click();
		
				search1.click();
					
			try{
					Thread.sleep(3000);
				
					WebElement title = driver.findElement(By.id("htDrugInteraction")).findElement(By.className("ht_result_header")).findElement(By.className("ng-binding"));
				System.out.println("Hey");
					System.out.println("TTL" + title.getText());
					if(!title.getText().equalsIgnoreCase(drugName)){
						messages.add("Title is missing on drug interaction search result");
					}
					
					driver.navigate().back();
			}catch (Exception e) {
					System.out.println("Drug interaction search result is missing "+e.toString());
				}
	        }catch (Exception e) {
				messages.add("Search button is missing for Drug interaction" +e.toString());
			}
			}catch (Exception e) {
				messages.add("Drug interaction input textbox is missing");
			}
			} catch (Exception e) {
				messages.add("Problem in clicking Drug Interaction radio button");
			}
		} catch (Exception e) {
			messages.add("TABs missing on AARP dashboard");
		}
		
		if (messages.size() > 0) {
			for (String msg : messages) {
				dispMessage = dispMessage + msg + "\n";
			}
		}
		AssertJUnit.assertTrue(dispMessage, dispMessage == null);	
		
	}

  @Test(priority=6)
	public void Drugcomparision(){
		List<String> messages = new ArrayList<String>();
		String dispMessage = null;
//		driver.get("http://healthtools-stage.aarp.org/aarp/dashboard");
		//driver.manage().window().maximize();
		
		try {
			Thread.sleep(3000);
			System.out.println("np");
			//driver.navigate().refresh();
	/*		List<WebElement> drugs =driver.findElement(By.id("htTabs")).findElements(By.tagName("li"));
			System.out.println("np1");
			drugs.get(2).click();
			System.out.println(drugs.get(2).getText());
			Thread.sleep(3000);
	*/		List<WebElement> drugcomparision= driver.findElement(By.id("htDrugview")).findElement(By.className("ht_radio_btn_wrapper")).findElements(By.className("ng-scope"));
			System.out.println("hi");
			drugcomparision.get(2).click();
			Thread.sleep(5000);
			WebElement txtbo1= driver.findElement(By.id("drug1"));
			txtbo1.sendKeys("acetic acid/oxyquinoline/ricinoleic acid");
			WebElement txtbo2= driver.findElement(By.id("drug2"));
			txtbo2.sendKeys("Triaminic Cold And Fever");
			
			Thread.sleep(3000);
			
			WebElement search= driver.findElement(By.className("ht_searchbtn_wrapper"));
			search.click();
			System.out.println("search is click");
		}catch (Exception e) {
			messages.add("Drugcomparision is not working");
		}
		
		if (messages.size() > 0) {
			for (String msg : messages) {
				dispMessage = dispMessage + msg + "\n";
			}
		}
		AssertJUnit.assertTrue(dispMessage, dispMessage == null);	
		
	}
	
	//@Test(priority=4)
	public void pillidentifier(){
		
		List<String> messages = new ArrayList<String>();
		String dispMessage = null;
		//driver.get("http://healthtools-stage.aarp.org/aarp/dashboard");
		
		driver.get(URL);
		//driver.manage().window().maximize();
		try {
			Thread.sleep(3000);
			driver.navigate().refresh();
			List<WebElement> drugs =driver.findElement(By.id("htTabs")).findElements(By.tagName("li"));
			
			drugs.get(2).click();
			System.out.println(drugs.get(2).getText());
			
			Thread.sleep(3000);
			//List<WebElement> pillidentifier=driver.findElement(By.id("htDrugview")).findElements(By.className("ng-binding ng-scope"));
			List<WebElement> pillidentifier= driver.findElement(By.id("htDrugview")).findElement(By.className("ht_radio_btn_wrapper")).findElements(By.className("ng-scope"));
			pillidentifier.get(3).click();
			System.out.println("pass");
			
//			try {
//				System.out.println("testing");
//				Thread.sleep(2000);
//				//WebElement druginputbox=driver.findElement(By.id("htDrugview")).findElement(By.className("drug_tab_content row ng-scope")).findElement(By.id("ht_pillidentifier")).findElement(By.id("htbynameSearchBoxWrapper")).findElement(By.className("ht_search_wrapper input-group")).findElement(By.className("ht_search_wrapper input-group")).findElement(By.id("pillName"));
//				WebElement druginputbox=driver.findElement(By.id("pillName"));
//				druginputbox.clear();
//				druginputbox.click();
//				druginputbox.sendKeys("Acyclovir");
//				WebElement search=driver.findElement(By.id("btnSubmitName"));
//				search.click();
//				System.out.println("pill identifier search button is workung");
//				
//			} catch (Exception e) {
//				messages.add("search button is not working");
//			}
		} catch (Exception e) {
			messages.add("pill identifier is not working");
		}
		if (messages.size() > 0) {
			for (String msg : messages) {
				dispMessage = dispMessage + msg + "\n";
			}
		}
		AssertJUnit.assertTrue(dispMessage, dispMessage == null);
		
		
	}

	
	
	


}
