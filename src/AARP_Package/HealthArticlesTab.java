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
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import AARP_Package.verifystatus;
import org.testng.AssertJUnit;
import org.testng.annotations.AfterClass;

public class HealthArticlesTab {
	static WebDriver driver;

	static String URL = "https://healthtools-stage.aarp.org/health-encyclopedia";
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
	public void Check_Spanish_Link() throws Exception {
		check_for_Spanish_Link();

	}
	@Test(priority = 3)
	public void Check_healthTools_tabs() throws Exception {
		check_total_no_of_tabs();
		check_activetab();
		check_talix_logo();
	}
	@Test(priority = 4)
	public void Check_search_section() throws Exception {
		check_search_widget_with_placeholderText_searchIcon();
	}
	
	@Test(priority = 5)

	public void Check_Common_DNC_Section() throws Exception {
		Test_Common_DNC_Section();
		Check_Common_DNC_Description();
		Check_Common_DNC_link_list();

	}
	public void check_for_page_title_fontstyle() {

		System.out.println("==================Page Title Test Case Start==================");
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
							.findElement(
									By.xpath(".//h2[@class='ht_title_sub']/div/*[@class='ht_title_static ng-binding']"))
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

			// Check For Title Health Articles
			try {
				String titleSecond = driver
						.findElement(By.xpath(".//span[@class='ht_bold_text ht_title_dynamic hidden-xs']")).getText();
				System.out.println("Second title: " + titleSecond);
				System.out.println("------------------");
				if (!titleSecond.equals("Health Articles")) {
					System.out
							.println("Health Articles text should be displayed inside the Title on " + driver.getCurrentUrl());
					messages.add("Health Articles text should be displayed inside the Title on " + driver.getCurrentUrl());
				}
			} catch (Exception e) {
				messages.add("Health Articles text is missing inside Title on " + driver.getCurrentUrl());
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
				messages.add("Font size of Health Articles text should be 45px. It should be Not " + style1 + " on "
						+ driver.getCurrentUrl());
			}
			System.out.println("Size of Font is: " + style1);

		} catch (Exception e) {
			messages.add("Style is missing for Health Articles tab");
		}
		// Check font weight
		try {

			String textWeight = driver
					.findElement(By.xpath(
							".//h2[@class='ht_title_sub']/span[@class='ht_bold_text ht_title_dynamic hidden-xs']"))
					.getCssValue("font-weight");
			if (!textWeight.equals("700")) {
				messages.add("Font weight of Health Articles text should be 700. It should not be " + textWeight + " on "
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
		System.out.println("==================Page Title Test Case Ends==================");
	}
	
	public void check_for_Spanish_Link() {
		// Check EN ESPAÑOL spanish link 
		System.out.println("==================Spanish Link Test Case Start==================");
		try {
			WebElement SpanishLink = driver
					.findElement(By.cssSelector(".ht_title_main .ht_language_link"));
			 String Spanis_Link = SpanishLink.getText();
			 if(Spanis_Link.equals("EN ESPAÑOL"))
		       {
				 System.out.println(Spanis_Link + " spanish link is displayed on "+ driver.getCurrentUrl() );
		       }
		       else 
		       {
		       System.out.println("EN ESPAÑOL link should be display on "+ driver.getCurrentUrl());
		       }
			

		} catch (Exception e) {
			messages.add("EN ESPAÑOL spanish link is missing on " + driver.getCurrentUrl());
		}
			System.out.println("==================Spanish Link Test Case Ends==================");

		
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
	public void check_activetab() throws InterruptedException
	{
		Thread.sleep(10000);
		
		WebElement activeTab=driver.findElement(By.className("tabs")).findElement(By.className("active"));
		
		if(activeTab.getText().equals("Health Articles")) {
			System.out.println("------------------");
			System.out.println("Active tab is: "+ activeTab.getText());
		}else {
			messages.add("Health Articles TAB is not Highlighted on page "+driver.getCurrentUrl());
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
	public void check_search_widget_with_placeholderText_searchIcon() {

		System.out.println("==================Search Widget Test Case Start==================");

		// Check Search Widget
		try {
			WebElement searchWidget = driver.findElement(By.className("input-group"));
			System.out.println("Search Widget is displayed ");
			System.out.println("------------------");
			// check placeholder text
			try {
				WebElement searchtxtBox = searchWidget
						.findElement(By.cssSelector("input[placeholder='Search Health Articles']"));
				String placeHolder = searchtxtBox.getAttribute("placeholder");

				if (!placeHolder.equals("Search Health Articles")) {
					messages.add("Placeholder text inside the Search text box should be 'Search Health Articles' on "
							+ driver.getCurrentUrl());
				} else {
					System.out.println(placeHolder + " Placeholder text is displayed on " + driver.getCurrentUrl());
					System.out.println("------------------");
				}
				// Checked Search Magnifier icon.
				try {
					WebElement SearchMagnifiericon = searchtxtBox
							.findElement(By.xpath("//span//button[@type='submit']"));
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
				searchtxtBox.sendKeys("at");

				// check search functionality
				WebElement drpdon = new WebDriverWait(driver, 10)
						.until(ExpectedConditions.visibilityOfElementLocated(By.id("react-autowhatever-1--item-1")));
				String selctedSymptom = drpdon.getText();

				drpdon.findElement(By.tagName("a")).click();
				Thread.sleep(15000);
				System.out.println("Selected term from dropdown is : " + selctedSymptom);
				System.out.println("------------------");
				System.out.println(
						"Click term from Search suggestion list dropdown and redirected to " + driver.getCurrentUrl());
				System.out.println("------------------");

				// check search result page
				try {
					Thread.sleep(5000);

					WebElement overviewSection = new WebDriverWait(driver, 20).until(
							ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='article-overview']/div[2]/div[1]/div[@class='content_body']/p")));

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

			}
		} catch (Exception e) {
			messages.add("Search section is missing on " + driver.getCurrentUrl());
		}
		if (messages.size() > 0) {
			for (String msg : messages) {
				dispMessage = dispMessage + msg + "\n";
			}
		}
		AssertJUnit.assertTrue(dispMessage, dispMessage == "");
		System.out.println("==================Search Widget Test Case Ends==================");
	}
	public void Test_Common_DNC_Section() {

		System.out.println("==================Common Diseases and Conditions Section Test Case Start==================");

		// Check Title
		try {
			Thread.sleep(5000);
			WebElement Common_DNC_Title = driver.findElement(By.cssSelector(".row  h2"));

				if (!(Common_DNC_Title.isDisplayed())) {
				messages.add("'Common Diseases and Conditions' Title is missing " + driver.getCurrentUrl());
			} else {
				System.out.println(Common_DNC_Title.getText() + " Title is displayed on " + driver.getCurrentUrl());
				System.out.println("------------------");
			}

		} catch (Exception e) {
			messages.add("Common Diseases and Conditions content missing on " + driver.getCurrentUrl());

		}
	}

	public void Check_Common_DNC_Description() {
		// Top Common Diseases and Conditions Description

		try {
			WebElement CommonDNCText = driver
					.findElement(By.xpath("//div[@class='main-content']/div/div/div[2]/div[2]"));
			if (!CommonDNCText.getText().equals(
					"Search Health Encyclopedia to find articles about medical conditions, symptoms & medical procedures.")) {
				messages.add("Mismatch Description " + CommonDNCText.getText() + " on " + driver.getCurrentUrl());
			} else {
				System.out.println("Descrition text is: " + CommonDNCText.getText() + " on " + driver.getCurrentUrl());
				System.out.println("------------------");
			}
		} catch (Exception e) {
			messages.add("Description is missing for Common Diseases and Conditions " + driver.getCurrentUrl());
		}

	}

	public void Check_Common_DNC_link_list() {
		// Check Top Common Diseases and Conditions link list

		try {
			List<WebElement> LinkList = driver
					.findElements(By.xpath("//div[@class='main-content']//div[@class='ht_articles_items row']//ul//li/a"));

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
			messages.add("Common Diseases and Conditions content links are missing on " + driver.getCurrentUrl());

			}
		System.out.println("==================Common Diseases and Conditions Section Test Case Ends==================");
	}
	@AfterClass
	public static void endWebDriver() {
		driver.quit();
	}
}
