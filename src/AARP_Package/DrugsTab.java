package AARP_Package;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeClass;
import java.util.List;
import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.server.handler.GetCurrentUrl;
import org.openqa.selenium.remote.server.handler.GetElementText;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import AARP_Package.verifystatus;
import org.testng.AssertJUnit;
import org.testng.annotations.AfterClass;

public class DrugsTab {
	static WebDriver driver;

	static String URL = "https://healthtools-stage.aarp.org/drug-directory";
	ArrayList<String> messages = new ArrayList<String>();
	String dispMessage = "";

	@BeforeClass
	public static void startWebDriver() {
		System.setProperty("webdriver.chrome.driver", "D:\\workspace\\AARP_demo\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(URL);

	}

	@BeforeMethod
	public void clearDriver() {
		driver.manage().deleteAllCookies();
	}

	@Test(priority = 1)
	public void Check_Page_Title() throws Exception {
		check_for_page_title_fontstyle();

	}

	@Test(priority = 2)
	public void Check_healthTools_tabs() throws Exception {
		check_total_no_of_tabs();
		check_activetab();
		check_talix_logo();
	}

	@Test(priority = 3)
	public void Check_radio_buttons() throws Exception {
		check_for_totla_no_radio();
		check_selected_RaioBtn();
	}

	@Test(priority = 4)
	public void Check_search_section() throws Exception {
		check_search_widget_with_placeholderText_searchIcon();
	}

	@Test(priority = 5)
	public void Check_TopDrugs_Section() throws Exception {
		TestTopDrugsSection();
		Check_TopDrugs_Description();
		Check_TopDrugs_list();

	}
	@Test(priority = 6)
	public void Check_Drug_Interaction_buttons() throws Exception {
	check_for_Drug_Interaction_radio();
	check_for_page_title_fontstyle_Drug_Interaction();
	check_search_widget_with_placeholderText_searchIcon_Drug_Interactions();
	Test_Top_DrugsSection_Drug_Interactions();
	Check_Top_Drugs_Description_Drug_Interactions();
	Check_Drug_Interactions_list();
	}

	public void check_for_page_title_fontstyle() {
		ArrayList<String> messages = new ArrayList<String>();
		String dispMessage = "";
		System.out.println("==================Page Title Test Case Start==================");

		// Check Title

		try {
			Thread.sleep(5000);

			WebElement title = driver.findElement(By.className("ht_title_sub"));
			System.out.println(title.getText());
			System.out.println("------------------");
			try {

				String titleFirst = driver
						.findElement(By.xpath(".//h2[@class='ht_title_sub']/div//*[@class='ht_title_static']"))
						.getText();

				System.out.println("First title: " + titleFirst);
				System.out.println("------------------");
				if (!titleFirst.equals("Health Tools")) {
					messages.add("Health Tools text is missing inside Title on " + driver.getCurrentUrl());
				}
				try {
					String style = driver
							.findElement(By.xpath(".//h2[@class='ht_title_sub']/div/*[@class='ht_title_static']"))
							.getCssValue("font-size");
					if (!style.equals("45px")) {
						messages.add("Font size of Health Tools text should be 45px. It should be Not " + style + " on "
								+ driver.getCurrentUrl());
					}
					System.out.println("Size of Font is: " + style);
				} catch (Exception e) {

				}
			} catch (Exception e) {
				messages.add("Health Tools text is missing inside Title on " + driver.getCurrentUrl());
			}

			// Check For Title Drug A-Z
			try {
				String titleSecond = driver
						.findElement(By.xpath(".//span[@class='ht_bold_text ht_title_dynamic hidden-xs']")).getText();
				System.out.println("Second title: " + titleSecond);
				System.out.println("------------------");
				if (!titleSecond.equals("Drug A-Z")) {
					System.out
							.println("Drug A-Z text should be displayed inside the Title on " + driver.getCurrentUrl());
					messages.add("Drug A-Z text should be displayed inside the Title on " + driver.getCurrentUrl());
				}
			} catch (Exception e) {
				messages.add("Drug A-Z text is missing inside Title on " + driver.getCurrentUrl());
			}

		} catch (Exception e) {
			messages.add("Title is missing on " + driver.getCurrentUrl());
		}
		// Check font size
		try {

			Thread.sleep(5000);
			String style1 = driver
					.findElement(By.xpath(
							".//h2[@class='ht_title_sub']/span[@class='ht_bold_text ht_title_dynamic hidden-xs']"))
					.getCssValue("font-size");

			if (!style1.equals("45px")) {
				messages.add("Font size of Drugs text should be 45px. It should be Not " + style1 + " on "
						+ driver.getCurrentUrl());
			}
			System.out.println("Size of Font is: " + style1);

		} catch (Exception e) {
			messages.add("Style is missing for Drugs tab");
		}

		// Check font weight
		try {

			String textWeight = driver
					.findElement(By.xpath(
							".//h2[@class='ht_title_sub']/span[@class='ht_bold_text ht_title_dynamic hidden-xs']"))
					.getCssValue("font-weight");
			if (!textWeight.equals("700")) {
				messages.add("Font weight of Diseases & Conditions text should be 700. It should not be " + textWeight
						+ " on " + driver.getCurrentUrl());
			}
			System.out.println("Weight of font is: " + textWeight);

		} catch (Exception e) {
			messages.add("Font weight is missing on " + driver.getCurrentUrl());

		}

		if (messages.size() > 0) {
			for (String msg : messages) {
				dispMessage = dispMessage + msg + "\n";
			}
		}
		AssertJUnit.assertTrue(dispMessage, dispMessage == "");
		System.out.println("==================Page Title Test Case Ends==================");
	}

	public void check_total_no_of_tabs() {

		System.out.println("==================Tabs Test Case Start==================");

		// Check Tabs
		try {

			List<WebElement> tabs = driver
					.findElements(By.xpath(".//div[@class='col-lg-12']/div/ul[@class='tabs']/li"));

			System.out.println("Total Tabs are: " + tabs.size());
			System.out.println("------------------");
			for (int i = 0; i < tabs.size(); i++) {
				String Tab_Name = tabs.get(i).getText();
				System.out.println(" Tab Name- " + Tab_Name);
			}

		} catch (Exception e) {
			messages.add("Health Tools Tabs are missing on " + driver.getCurrentUrl());
		}

		if (messages.size() > 0) {
			for (String msg : messages) {
				dispMessage = dispMessage + msg + "\n";
			}
		}
		AssertJUnit.assertTrue(dispMessage, dispMessage == "");

	}

	public void check_activetab() throws InterruptedException {

		Thread.sleep(10000);

		WebElement activeTab = driver.findElement(By.className("tabs")).findElement(By.className("active"));

		if (activeTab.getText().equals("Drugs")) {
			System.out.println("------------------");
			System.out.println("Active Tab is: " + activeTab.getText());
		} else {
			messages.add("Drugs TAB is not Highlighted on page " + driver.getCurrentUrl());
		}

		System.out.println("==================Tabs Test Case Ends==================");
	}

	public void check_talix_logo() {

		System.out.println("==================Powered by Talix Logo Test Case Start==================");

		// Check Talix Logo
		try {

			WebElement logo = driver.findElement(By.cssSelector(".ht_healthline_logo"));
			if (!(logo.isDisplayed())) {
				messages.add("Talix logo is missing " + driver.getCurrentUrl());
			} else {
				System.out.println("Talix logo is displayed on " + driver.getCurrentUrl());

			}

		} catch (Exception e) {
			messages.add("Talix logo is missing on " + driver.getCurrentUrl());
		}
		if (messages.size() > 0) {
			for (String msg : messages) {
				dispMessage = dispMessage + msg + "\n";
			}
		}
		AssertJUnit.assertTrue(dispMessage, dispMessage == "");
		System.out.println("==================Powered by Talix Logo Test Case Ends==================");
	}

	

	public void check_for_totla_no_radio() {

		System.out.println("==================Radio Buttons Test Case Start==================");

		// Check Total Radio Buttons
			try {
				Thread.sleep(5000);

				List<WebElement> btns = driver.findElements(By.className("radio"));
				System.out.println("Total Radio Button : " + btns.size());
				System.out.println("------------------");
				for (int i = 0; i < btns.size(); i++) {
					String radioBtn_Name = btns.get(i).getText();
					System.out.println(" Radio Button Name - " + radioBtn_Name);
				}

			} catch (Exception e) {
				messages.add("Radio Buttons are missing"+ e.toString());
			}
		if (messages.size() > 0) {
			for (String msg : messages) {
				dispMessage = dispMessage + msg + "\n";
			}
		}
		AssertJUnit.assertTrue(dispMessage, dispMessage == "");
		
	}
	public void check_selected_RaioBtn() {
		// Check selected radio button.
		try {
			String str_value = driver.findElement(By.id("drugRadA2Z")).getAttribute("value");		
			if (str_value.equals("DrugsAtoZ"))
			{	
				System.out.println("------------------");
				System.out.println(str_value +  " Radio button is selected ");
			}	
			else
			{
				System.out.println(str_value+" is selected instead of 'Drug A to Z' radio button. ");		
			}			
	} catch (Exception e) {
		
		messages.add(" Drug A to Z radio button is not selected  on " + driver.getCurrentUrl());
		
	}
		System.out.println("==================Radio Buttons Test Case Ends==================");
	}
	public void check_search_widget_with_placeholderText_searchIcon() {
		List<String> messages = new ArrayList<String>();
		String dispMessage = "";
		System.out.println("==================Search Widget Test Case Start==================");

		// Check Search Widget
		try {
			WebElement searchWidget = driver.findElement(By.className("input-group"));
			System.out.println("Search Widget is displayed ");
			System.out.println("------------------");
			try {
				WebElement searchtxtBox = searchWidget
						.findElement(By.cssSelector("input[placeholder='Enter drug name']"));
				String placeHolder = searchtxtBox.getAttribute("placeholder");

				if (!placeHolder.equals("Enter drug name")) {
					messages.add("Placeholder text inside the Search text box should be 'Enter drug name' on "
							+ driver.getCurrentUrl());
				}

				// Checked Search Magnifier icon.
				try {
					WebElement SearchMagnifiericon = searchtxtBox
							.findElement(By.xpath("//span//button[@type='button']"));
					if (!(SearchMagnifiericon.isDisplayed())) {
						messages.add("Search Magnifier icon is missing " + driver.getCurrentUrl());
					} else {
						System.out.println("Search Magnifier icon is displayed on " + driver.getCurrentUrl());
						System.out.println("------------------");
					}
				} catch (Exception e) {
					messages.add("Search Magnifier icon is missing on " + driver.getCurrentUrl());
				}
				searchtxtBox.clear();
				searchtxtBox.sendKeys("as");

				WebElement drpdon = new WebDriverWait(driver, 10)
						.until(ExpectedConditions.visibilityOfElementLocated(By.id("react-autowhatever-1--item-2")));
				String selctedterm = drpdon.getText();

				drpdon.findElement(By.tagName("a")).click();
				Thread.sleep(15000);
				System.out.println(
						"Click term from Search suggestion list dropdown and redirected to " + driver.getCurrentUrl());
				System.out.println("------------------");
				try {
					Thread.sleep(5000);
					WebElement overviewSection = new WebDriverWait(driver, 20).until(ExpectedConditions
							.visibilityOfElementLocated(By.xpath("//div[@id='ht_a_to_z_search_result']//p")));

					System.out.println("Result page content: " + overviewSection.getText());
					if (overviewSection.getText().trim().isEmpty()) {
						messages.add("Overview section empty on " + driver.getCurrentUrl());
					}

				} catch (Exception e) {
					messages.add("Search Result is missing on " + driver.getCurrentUrl() + e.toString());
				}
				driver.navigate().back();
				driver.navigate().refresh();
			} catch (Exception e) {
				// TODO: handle exception
			}
		} catch (Exception e) {
			messages.add("Search section is missing on " + driver.getCurrentUrl());
		}
		if (messages.size() > 0) {
			for (String msg : messages) {
				dispMessage = dispMessage + msg + "\n";
			}
		}
	}

	public void TestTopDrugsSection() {

		System.out.println("==================Top Drugs Section Test Case Start==================");

		// Check Title
		try {
			WebElement FeatherdTitle = driver.findElement(By.xpath("//div[@id='ht_drug_a_to_z']//h2"));
			if (!(FeatherdTitle.isDisplayed())) {
				messages.add("'Top Drugs' Title is missing " + driver.getCurrentUrl());
			} else {
				System.out.println(FeatherdTitle.getText() + " Title is displayed on " + driver.getCurrentUrl());
				System.out.println("------------------");
			}

		} catch (Exception e) {
			messages.add("'Top Drugs' Title is missing on " + driver.getCurrentUrl());

		}
	}

	public void Check_TopDrugs_Description() {
		// Top Drugs Description

		try {
			WebElement DnCText = driver.findElement(By.xpath("//div[@id='ht_drug_a_to_z']/div[2]/div[2]"));
			if (!DnCText.getText()
					.equals("Search Drugs A-Z to find information on drug indications, side effects and more.")) {
				messages.add("Mismatch Description  " + DnCText.getText() + " on " + driver.getCurrentUrl());
			} else {
				System.out.println("Descrition text is " + DnCText.getText() + " on " + driver.getCurrentUrl());
				System.out.println("------------------");
			}
		} catch (Exception e) {
			messages.add("Description is missing for Top Drugs  " + driver.getCurrentUrl());
		}

	}

	public void Check_TopDrugs_list() {
		// Check Top Drugs link list

		try {
			List<WebElement> LinkList = driver.findElements(By.xpath("//div[@class='main-content']//ul//li//a"));

			System.out.println("Total no of links = " + LinkList.size());
			System.out.println("------------------");
			for (WebElement e : LinkList) {
				String links = e.getAttribute("href");
				verifystatus httpConnection = new verifystatus(links);
				if (httpConnection.testHttpConn() != 200) {
					messages.add("Links are broken " + links);
				}
				System.out.println(e.getText());
			}

		} catch (Exception e) {
			messages.add("Top Drugs content links are missing on " + driver.getCurrentUrl());
		}
		System.out.println("==================Top Drugs Section Test Case Ends==================");
	}
	
	public void check_for_Drug_Interaction_radio() {

		System.out.println("==================Drug Interaction Test Case Start==================");

		// Check Total Radio Buttons
			try {
				Thread.sleep(5000);

				List<WebElement> btns = driver.findElements(By.className("radio"));
				btns.get(1).click();
				System.out.println("Drug Interaction Link: " + driver.getCurrentUrl());
								

			} catch (Exception e) {
				messages.add("Drug Interaction Radio Button is not clicked "+ e.toString());
			}
		if (messages.size() > 0) {
			for (String msg : messages) {
				dispMessage = dispMessage + msg + "\n";
			}
		}
		AssertJUnit.assertTrue(dispMessage, dispMessage == "");
		
	}

	public void check_for_page_title_fontstyle_Drug_Interaction() {
		ArrayList<String> messages = new ArrayList<String>();
		String dispMessage = "";
		

		// Check Title
			
		try {
			Thread.sleep(5000);

			WebElement title = driver.findElement(By.className("ht_title_sub"));
			System.out.println(title.getText());
			System.out.println("------------------");
			try {

				String titleFirst = driver
						.findElement(By.xpath(".//h2[@class='ht_title_sub']/div//*[@class='ht_title_static']"))
						.getText();

				System.out.println("First title: "+ titleFirst);
				System.out.println("------------------");
				if (!titleFirst.equals("Health Tools")) {
					messages.add("Health Tools text is missing inside Title on " + driver.getCurrentUrl());
				}
				try {
					String style = driver
							.findElement(
									By.xpath(".//h2[@class='ht_title_sub']/div/*[@class='ht_title_static']"))
							.getCssValue("font-size");
					if (!style.equals("45px")) {
						messages.add("Font size of Health Tools text should be 45px. It should be Not " + style + " on "
								+ driver.getCurrentUrl());
					}
					System.out.println("Size of Font is: " + style);
				} catch (Exception e) {

				}
			} catch (Exception e) {
				messages.add("Health Tools text is missing inside Title on " + driver.getCurrentUrl());
			}

			// Check For Title Drug Interactions
			try {
				String titleSecond = driver
						.findElement(By.xpath(".//span[@class='ht_bold_text ht_title_dynamic hidden-xs']")).getText();
				System.out.println("Second title: " + titleSecond);
				System.out.println("------------------");
				if (!titleSecond.equals("Drug Interactions")) {
					System.out
							.println("Drug Interactions text should be displayed inside the Title on " + driver.getCurrentUrl());
					messages.add("Drug Interactions text should be displayed inside the Title on " + driver.getCurrentUrl());
				}
			} catch (Exception e) {
				messages.add("Drug Interactions text is missing inside Title on " + driver.getCurrentUrl());
			}

		} catch (Exception e) {
			messages.add("Title is missing on " + driver.getCurrentUrl());
		}
		// Check font size
				try {

					Thread.sleep(5000);
					String style1 = driver
							.findElement(By.xpath(
									".//h2[@class='ht_title_sub']/span[@class='ht_bold_text ht_title_dynamic hidden-xs']"))
							.getCssValue("font-size");

					if (!style1.equals("45px")) {
						messages.add("Font size of Drug Interactions text should be 45px. It should be Not " + style1 + " on "
								+ driver.getCurrentUrl());
					}
					System.out.println("Size of Font is: " + style1);

				} catch (Exception e) {
					messages.add("Style is missing for Drug Interactions ");
				}
		
				// Check font weight
				try {

					String textWeight = driver
							.findElement(By.xpath(
									".//h2[@class='ht_title_sub']/span[@class='ht_bold_text ht_title_dynamic hidden-xs']"))
							.getCssValue("font-weight");
					if (!textWeight.equals("700")) {
						messages.add("Font weight of Drug Interactions text should be 700. It should not be " + textWeight + " on "
								+ driver.getCurrentUrl());
					}
					System.out.println("Weight of font is: " + textWeight);

				} catch (Exception e) {
					messages.add("Font weight is missing on " + driver.getCurrentUrl());

				}

		
		if (messages.size() > 0) {
			for (String msg : messages) {
				dispMessage = dispMessage + msg + "\n";
			}
		}
		AssertJUnit.assertTrue(dispMessage, dispMessage == "");
		
	}
	public void check_search_widget_with_placeholderText_searchIcon_Drug_Interactions() {
		List<String> messages = new ArrayList<String>();
		String dispMessage = "";
		

		// Check Search Widget
		try {
			WebElement searchWidget = driver.findElement(By.className("input-group"));
			System.out.println("Search Widget is displayed ");
			System.out.println("------------------");
			try {
				WebElement searchtxtBox = searchWidget
						.findElement(By.cssSelector("input[placeholder='Enter drug name']"));
				String placeHolder = searchtxtBox.getAttribute("placeholder");

				if (!placeHolder.equals("Enter drug name")) {
					messages.add("Placeholder text inside the Search text box should be 'Enter drug name' on "
							+ driver.getCurrentUrl());
				}

				// Checked Search Magnifier icon.
				try {
					WebElement SearchMagnifiericon = searchtxtBox
							.findElement(By.xpath("//span//button[@type='button']"));
					if (!(SearchMagnifiericon.isDisplayed())) {
						messages.add("Search Magnifier icon is missing " + driver.getCurrentUrl());
					} else {
						System.out.println("Search Magnifier icon is displayed on " + driver.getCurrentUrl());
						System.out.println("------------------");
					}
				} catch (Exception e) {
					messages.add("Search Magnifier icon is missing on " + driver.getCurrentUrl());
				}
				searchtxtBox.clear();
				searchtxtBox.sendKeys("alb");

				WebElement drpdon = new WebDriverWait(driver, 10)
						.until(ExpectedConditions.visibilityOfElementLocated(By.id("react-autowhatever-1--item-2")));
				String selctedterm = drpdon.getText();

				drpdon.findElement(By.tagName("a")).click();
				Thread.sleep(15000);
				System.out.println(
						"Click term from Search suggestion list dropdown and redirected to " + driver.getCurrentUrl());
				System.out.println("------------------");
				try {
					Thread.sleep(5000);
					WebElement ResutlPage = new WebDriverWait(driver, 20).until(ExpectedConditions
							.visibilityOfElementLocated(By.cssSelector(".ht_drugs_popular_search .resultwrapper")));

					System.out.println("Result page content: " + ResutlPage.getText());
					if (ResutlPage.getText().trim().isEmpty()) {
						messages.add("Not found result on " + driver.getCurrentUrl());
					}

				} catch (Exception e) {
					messages.add("Search Result is missing on " + driver.getCurrentUrl() + e.toString());
				}
				driver.navigate().back();
				driver.navigate().refresh();
			} catch (Exception e) {
				// TODO: handle exception
			}
		} catch (Exception e) {
			messages.add("Search section is missing on " + driver.getCurrentUrl());
		}
		
		if (messages.size() > 0) {
			for (String msg : messages) {
				dispMessage = dispMessage + msg + "\n";
			}
		}
	}

	public void Test_Top_DrugsSection_Drug_Interactions() {
// Check Title
		try {
			WebElement TopDrugsTitle = driver.findElement(By.cssSelector(".row  h2"));
			if (!(TopDrugsTitle.isDisplayed())) {
					messages.add("'Top Drugs' Title is missing on Drug Interactions page  " + driver.getCurrentUrl());
			} else {
				System.out.println("------------------");
				System.out.println(TopDrugsTitle.getText() + " Title is displayed on " + driver.getCurrentUrl());
				System.out.println("------------------");
			}

		} catch (Exception e) {
			messages.add("'Top Drugs' Title is missing on Drug Interactions page " + driver.getCurrentUrl());

		}
	}
	public void Check_Top_Drugs_Description_Drug_Interactions() {
		// Top Drugs Description

		try {
			WebElement TnDText = driver.findElement(By.xpath("//div[@id='ht_drug_interaction']//div[@class='col-lg-12']"));
			if (!TnDText.getText().equals(
					"Enter any prescription drugs, over-the-counter drugs, herbals and supplements to see how they interact with each other and with other substances.")) {
				messages.add("Mismatch Description  " + TnDText.getText() + " on Drug Interactions page " + driver.getCurrentUrl());
			} else {
				System.out.println("Descrition text is: " + TnDText.getText() + " on Drug Interactions page " + driver.getCurrentUrl());
				System.out.println("------------------");
			}
		} catch (Exception e) {
			messages.add("Description is missing for Drug Interactions on page " + driver.getCurrentUrl());
		}

	}
	public void Check_Drug_Interactions_list() {
		// Check Drug Interactions link list

		try {
			List<WebElement> LinkList = driver.findElements(
					By.xpath("//div[@id='ht_drug_interaction']//ul/li/a"));

			System.out.println("Total no of links = " + LinkList.size());
			System.out.println("------------------");
			for (WebElement e : LinkList) {
				String links = e.getAttribute("href");
				verifystatus httpConnection = new verifystatus(links);
				if (httpConnection.testHttpConn() != 200) {
					messages.add("Links are broken " + links);
				}
				System.out.println(e.getText());
			}

		} catch (Exception e) {
			messages.add("Drug Interactions content links are missing on " + driver.getCurrentUrl());
		}
		System.out.println("==================Drug Interactions Section Test Case Ends==================");
	}
	@AfterClass
	public static void endWebDriver() {
		driver.quit();
	}
}
