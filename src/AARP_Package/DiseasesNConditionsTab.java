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

public class DiseasesNConditionsTab {

	static WebDriver driver;

	static String URL = "https://healthtools-stage.aarp.org/learning-center";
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
	public void Check_search_section() throws Exception {
		check_search_widget_with_placeholderText_searchIcon();
	}
	@Test(priority = 4)

	public void Check_FeaturedLearningCenters_Section() throws Exception {
		TestFeaturedLearningCentersSection();
		Check_FeaturedLearningCenters_Description();
		Check_FeaturedLearningCenters_list();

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

			// Check For Title Diseases & Conditions
			try {
				String titleSecond = driver
						.findElement(By.xpath(".//span[@class='ht_bold_text ht_title_dynamic hidden-xs']")).getText();
				System.out.println("Second title: " + titleSecond);
				System.out.println("------------------");
				if (!titleSecond.equals("Diseases & Conditions")) {
					System.out
							.println("Diseases & Conditions text should be displayed inside the Title on " + driver.getCurrentUrl());
					messages.add("Diseases & Conditions text should be displayed inside the Title on " + driver.getCurrentUrl());
				}
			} catch (Exception e) {
				messages.add("Diseases & Conditions text is missing inside Title on " + driver.getCurrentUrl());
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
						messages.add("Font size of Diseases & Conditions text should be 45px. It should be Not " + style1 + " on "
								+ driver.getCurrentUrl());
					}
					System.out.println("Size of Font is: " + style1);

				} catch (Exception e) {
					messages.add("Style is missing for Diseases & Conditions tab");
				}
		
				// Check font weight
				try {

					String textWeight = driver
							.findElement(By.xpath(
									".//h2[@class='ht_title_sub']/span[@class='ht_bold_text ht_title_dynamic hidden-xs']"))
							.getCssValue("font-weight");
					if (!textWeight.equals("700")) {
						messages.add("Font weight of Diseases & Conditions text should be 700. It should not be " + textWeight + " on "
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
		
		if(activeTab.getText().equals("Diseases & Conditions")) {
			System.out.println("------------------");
			System.out.println("Active Tab is: " + activeTab.getText());
		}else {
			messages.add("Diseases & Conditions TAB is not Highlighted on page "+driver.getCurrentUrl());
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
		List<String> messages = new ArrayList<String>();
		String dispMessage = "";
		System.out.println("==================Search Widget Test Case Start==================");

		// Check Search Widget
		try {
			WebElement searchWidget = driver.findElement(By.className("input-group"));
			System.out.println("Search Widget is displayed ");
			System.out.println("------------------");
			try {
				WebElement searchtxtBox = searchWidget.findElement(
						By.cssSelector("input[placeholder='Search Health Articles on Diseases and Conditions']"));
				String placeHolder = searchtxtBox.getAttribute("placeholder");

				if (!placeHolder.equals("Search Health Articles on Diseases and Conditions")) {
					messages.add(
							"Placeholder text inside the Search text box should be 'Search Health Articles on Diseases and Conditions' on "
									+ driver.getCurrentUrl());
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
					WebElement overviewSection = new WebDriverWait(driver, 20)
							.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='TOC_TITLE_1']")));
					
					System.out.println("Result page content: "+overviewSection.getText());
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
		AssertJUnit.assertTrue(dispMessage, dispMessage == "");
		System.out.println("==================Search Widget Test Case Ends==================");
	}
	
	public void TestFeaturedLearningCentersSection() {

		System.out.println("==================Featured Learning Centers Section Test Case Start==================");


		// Check Title
		try {
			WebElement FeatherdTitle = driver.findElement(By.cssSelector(".row  h2"));
			if (!(FeatherdTitle.isDisplayed())) {
				messages.add("'Featured Learning Centers' Title is missing " + driver.getCurrentUrl());
			} else {
				System.out.println(FeatherdTitle.getText() + " Title is displayed on " + driver.getCurrentUrl());
				System.out.println("------------------");
			}

		} catch (Exception e) {
			messages.add("'Featured Learning Centers' Title is missing on " + driver.getCurrentUrl());

		}
	}
	public void Check_FeaturedLearningCenters_Description() {
		// Featured Learning Center Description

		try {
			WebElement DnCText = driver.findElement(By.cssSelector(".ht_conditionlist div:nth-child(3)"));
			if (!DnCText.getText().equals(
					"Learning Center provides comprehensive information on over 1,000 of the most common diseases and conditions.")) {
				messages.add("Mismatch Description  " + DnCText.getText() + " on " + driver.getCurrentUrl());
			} else {
				System.out.println("Descrition text is " + DnCText.getText() + " on " + driver.getCurrentUrl());
				System.out.println("------------------");
			}
		} catch (Exception e) {
			messages.add("Description is missing for Featured Learning Centers  " + driver.getCurrentUrl());
		}

	}

	public void Check_FeaturedLearningCenters_list() {
		// Check Featured Learning Center link list

		try {
			List<WebElement> LinkList = driver.findElements(
					By.xpath("//div[@class='main-content']//ul[@class='link-list link-list-3']/li/a"));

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
			messages.add("Featured Learning Centers content links are missing on " + driver.getCurrentUrl());
		}
		System.out.println("==================Featured Learning Centers Section Test Case Ends==================");
	}
	@AfterClass
	public static void endWebDriver() {
		driver.quit();
	}
}
