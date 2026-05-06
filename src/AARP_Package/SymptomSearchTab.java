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

public class SymptomSearchTab {
	static WebDriver driver;

	static String URL = "https://healthtools-stage.aarp.org/symptomsearch";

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

	@Test(enabled = true, priority = 1, description = "In this test we are checking H2 tag(Health Tools \\ Symptoms) exist")
	public void TestPageTitleDemo() {
		ArrayList<String> messages = new ArrayList<String>();
		String dispMessage = "";
		System.out.println("==================Page Title Test Case Start==================");
		try {
			Thread.sleep(5000);
			// driver.navigate().refresh();
			WebElement title = driver.findElement(By.className("ht_title_sub"));
			System.out.println(title.getText());
			try {
				// String
				// titleFirst=driver.findElement(By.xpath(".//h2[@class='ht_title_sub']/div/*[@class='ht_title_static
				// ng-binding']")).getText();
				String titleFirst = driver
						.findElement(By.xpath(".//h2[@class='ht_title_sub']/div//*[@class='ht_title_static']"))
						.getText();

				System.out.println(titleFirst);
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

			// Check For Title Symptoms
			try {
				String titleSecond = driver
						.findElement(By.xpath(".//span[@class='ht_bold_text ht_title_dynamic hidden-xs']")).getText();
				System.out.println(titleSecond);
				if (!titleSecond.equals("Symptoms")) {
					messages.add("Symptoms text is missing inside Title on " + driver.getCurrentUrl());
				}
				// Check style of font
			} catch (Exception e) {
				messages.add("Symptoms text is missing inside Title on " + driver.getCurrentUrl());
			}

		} catch (Exception e) {
			messages.add("Title is missing on " + driver.getCurrentUrl());
		}

		try {

			System.out.println("Yes");

			Thread.sleep(5000);
			String style1 = driver
					.findElement(By.xpath(
							".//h2[@class='ht_title_sub']/span[@class='ht_bold_text ht_title_dynamic hidden-xs']"))
					.getCssValue("font-size");

			if (!style1.equals("45px")) {
				messages.add("Font size of Symptoms text should be 45px. It should be Not " + style1 + " on "
						+ driver.getCurrentUrl());
			}
			System.out.println("Size of Font is: " + style1);

		} catch (Exception e) {
			messages.add("Style is missing for Symptoms tab");
		}
		try {

			String textWeight = driver
					.findElement(By.xpath(
							".//h2[@class='ht_title_sub']/span[@class='ht_bold_text ht_title_dynamic hidden-xs']"))
					.getCssValue("font-weight");
			if (!textWeight.equals("700")) {
				messages.add("Font weight of Symptoms text should be 700. It should not be " + textWeight + " on "
						+ driver.getCurrentUrl());
			}
			System.out.println(textWeight);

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

	@Test(enabled = false, priority = 1, description = "In this test we are checking H2 tag(Health Tools \\ Symptoms) exist")
	public void TestPageTitle() {
		ArrayList<String> messages = new ArrayList<String>();
		String dispMessage = "";
		System.out.println("==================Page Title Test Case Start==================");

		// Check Title
		try {
			Thread.sleep(5000);
			WebElement title = driver.findElement(By.cssSelector("h2"));
			if (!(title.isDisplayed())) {
				messages.add(" 'Health Tools \\ Symptoms' Title is missing " + driver.getCurrentUrl());
			} else {
				System.out.println(title.getText() + " Title is displayed on " + driver.getCurrentUrl());
			}
			// Check Font size for H2 tag.
			try {
				String style = driver.findElement(By.cssSelector("h2")).getCssValue("font-size");
				if (!style.equals("30px")) {
					messages.add("Font size is not matched on " + driver.getCurrentUrl());
				} else {
					System.out.println("Size of Font is: " + style);
				}
			} catch (Exception e) {

			}
		} catch (Exception e) {
			messages.add("'Health Tools \\ Symptoms' Title is missing on " + driver.getCurrentUrl());
		}
		if (messages.size() > 0) {
			for (String msg : messages) {
				dispMessage = dispMessage + msg + "\n";
			}
		}
		AssertJUnit.assertTrue(dispMessage, dispMessage == "");
		System.out.println("==================Page Title Test Case Ends==================");
	}

	@Test(enabled = true, priority = 2, description = "In this test we are checking Total no of tabs  and active tab title.")
	public void TestTabs() {
		List<String> messages = new ArrayList<String>();
		String dispMessage = "";
		System.out.println("==================Tabs Test Case Start==================");

		// Check Tabs
		try {

			List<WebElement> tabs = driver
					.findElements(By.xpath(".//div[@class='col-lg-12']/div/ul[@class='tabs']/li"));

			System.out.println("Total Tabs are: " + tabs.size());
			for (int i = 0; i < tabs.size(); i++) {
				String Tab_Name = tabs.get(i).getText();
				System.out.println(" Tab - " + Tab_Name);

			}

			// Check For Title Symptoms
			try {
				String titleSecond = driver
						.findElement(By.xpath(".//div[@class='col-lg-12']/div/ul[@class='tabs']/li[2]")).getText();
				System.out.println("Highlighted Tab: " + titleSecond);
				if (!titleSecond.equals("Symptoms")) {
					messages.add("Symptoms text is missing inside Title on " + driver.getCurrentUrl());
				}

			} catch (Exception e) {
				messages.add("Symptoms text is missing inside Title on " + driver.getCurrentUrl());
			}
			// Check Active Tab
			/*
			 * try{ driver.navigate().refresh(); Thread.sleep(3000);
			 * if(driver.findElement(By.id("htTabs")).findElements(By.tagName("li")).get(1).
			 * getAttribute("class").indexOf("ht_active_tab")!=-1){
			 * 
			 * } else {
			 * messages.add("Symptoms TAB is not Highlighted on page load on "+driver.
			 * getCurrentUrl()); } } catch(Exception e) { e.printStackTrace(); }
			 */

		} catch (Exception e) {
			messages.add("Health Tools Tabs are missing on " + driver.getCurrentUrl());
		}

		if (messages.size() > 0) {
			for (String msg : messages) {
				dispMessage = dispMessage + msg + "\n";
			}
		}
		AssertJUnit.assertTrue(dispMessage, dispMessage == "");
		System.out.println("==================Tabs Test Case Ends==================");
	}

	@Test(enabled = true, priority = 3, description = "In this test we are checking Powered by Talix logo exist or not.")
	public void TestPoweredbyTalixlogo() {
		ArrayList<String> messages = new ArrayList<String>();
		String dispMessage = "";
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

	@Test(enabled = true, priority = 4, description = "In this test we are checking Search Widget and then back to Landing page.")
	public void TestSearch_Section() {
		List<String> messages = new ArrayList<String>();
		String dispMessage = "";
		System.out.println("==================Search Widget Test Case Start==================");

		// Check Search Widget
		try {
			WebElement searchWidget = driver.findElement(By.className("input-group"));
			System.out.println("Search Widget is displayed ");

			try {
				WebElement searchtxtBox = searchWidget
						.findElement(By.cssSelector("input[placeholder='Enter Symptom']"));
				String placeHolder = searchtxtBox.getAttribute("placeholder");

				if (!placeHolder.equals("Enter Symptom")) {
					messages.add("Placeholder text inside the Search text box should be 'Enter Symptom' on "
							+ driver.getCurrentUrl());
				} else {
					System.out.println(placeHolder + " Placeholder text is displayed on " + driver.getCurrentUrl());
				}
				// Checked Search Magnifier icon.
				try {
					WebElement SearchMagnifiericon = searchtxtBox
							.findElement(By.xpath("//span//button[@type='submit']"));
					if (!(SearchMagnifiericon.isDisplayed())) {
						messages.add("Search Magnifier icon is missing " + driver.getCurrentUrl());
					} else {
						System.out.println("Search Magnifier icon is displayed on " + driver.getCurrentUrl());
					}
					// System.out.println("Search Magnifier icon is displayed ");
				} catch (Exception e) {
					messages.add("Search Magnifier icon is missing on " + driver.getCurrentUrl());
				}
				searchtxtBox.clear();
				searchtxtBox.sendKeys("fev");

				WebElement drpdon = new WebDriverWait(driver, 10)
						.until(ExpectedConditions.visibilityOfElementLocated(By.id("react-autowhatever-1--item-1")));
				String selctedSymptom = drpdon.getText();

				drpdon.findElement(By.tagName("a")).click();
				Thread.sleep(15000);
				System.out.println(
						"Click term from Search suggestion list dropdown and redirected to " + driver.getCurrentUrl());
				if (driver.getTitle().contains(selctedSymptom)) {
					System.out.println("Search term bring user to the related Page " + driver.getCurrentUrl());
				} else {
					System.out.println(
							"Search term should bring user to the search related Page " + driver.getCurrentUrl());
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

	@Test(enabled = true, priority = 5, description = "In this test we are checking 'Top Symptoms' Title, Description and total no of links.")
	public void TestTopSymptomsSection() {
		ArrayList<String> messages = new ArrayList<String>();
		String dispMessage = "";
		System.out.println("==================Top Symptoms Section Test Case Start==================");

		// Check Title
		try {
			Thread.sleep(5000);
			WebElement FeatherdTitle = driver.findElement(By.cssSelector(".row  h2"));
			if (!(FeatherdTitle.isDisplayed())) {
				messages.add("'Top Symptoms' Title is missing " + driver.getCurrentUrl());
			} else {
				System.out.println(FeatherdTitle.getText() + " Title is displayed on " + driver.getCurrentUrl());
			}
			// Check Top Symptoms Description
			try {
				WebElement SymptomsText = driver
						.findElement(By.xpath("//div[@class='col-md-9 row']//div[@class='ht_text']"));
				if (!SymptomsText.getText().equals(
						"What's causing your ankles to swell or that ache in your forearms? Enter your symptom(s) or choose from symptoms below to find out possible causes.")) {
					messages.add("Mismatch Description  " + SymptomsText.getText() + " on " + driver.getCurrentUrl());
				} else {
					System.out
							.println("Descrition text is " + SymptomsText.getText() + " on " + driver.getCurrentUrl());
				}
			} catch (Exception e) {
				messages.add("Description is missing for Featured Learning Centers  " + driver.getCurrentUrl());
			}
			// Check Top Symptoms link list
			try {
				List<WebElement> LinkList = driver
						.findElements(By.xpath("//div[@class='main-content']//div[@class='col-md-9 row']//ul//li//a"));

				System.out.println("Total no of links = " + LinkList.size());
				for (WebElement e : LinkList) {
					String links = e.getAttribute("href");
					verifystatus httpConnection = new verifystatus(links);
					if (httpConnection.testHttpConn() != 200) {
						messages.add("Links are broken " + links);
					}
					System.out.println(e.getText());
				}

			} catch (Exception e) {
				messages.add("Top Symptoms content links are missing on " + driver.getCurrentUrl());
			}
		} catch (Exception e) {
			messages.add("Top Symptoms content missing on " + driver.getCurrentUrl());
		}
		if (messages.size() > 0) {
			for (String msg : messages) {
				dispMessage = dispMessage + msg + "\n";
			}
		}
		AssertJUnit.assertTrue(dispMessage, dispMessage == "");
		System.out.println("==================Top Symptoms Section Test Case Ends==================");
	}

	@AfterClass
	public static void endWebDriver() {
		driver.quit();
	}
}
