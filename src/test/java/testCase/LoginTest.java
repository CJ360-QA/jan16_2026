package testCase;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.function.Function;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import baseClass.BaseClass;
import utils.RetryAnalyzer;

public class LoginTest extends BaseClass{

	
	@Test (priority=1, description="login", groups= {"smoke","sanity"}, dataProvider="dp", retryAnalyzer=RetryAnalyzer.class, expectedExceptions=FileNotFoundException.class, alwaysRun=false, enabled=false, timeOut=3000)
	public void t1() {

		List<WebElement> links=driver.findElements(By.tagName("a"));
		
		System.out.println(links.size());
//		
//		LoginPage lp=new LoginPage(driver);
//		lp.frameSize(driver.findElements(By.tagName("frame")));
		
		
	}
	
	
	@Test (invocationCount=3, dependsOnMethods="t1", dependsOnGroups="smoke")
	public void t2() throws IOException {
		
		List<WebElement> links=driver.findElements(By.tagName("a"));
		int dup=0;
		boolean fl=false;
		for(int i=0; i<links.size(); i++) {
			String txt=links.get(i).getText();
			String href=links.get(i).getAttribute("href");
			
			System.out.println(txt+" "+href);
			if(txt.contains("indian")) {
				links.get(i).click();
			}
			
			if(links.get(i).isDisplayed()) {
				System.out.println(txt);
			}
			if(links.get(i).isEnabled()) {
				System.out.println(txt);
			}
			if(links.get(i).isSelected()) {
				System.out.println(txt);
			}
			if(txt.isEmpty()) {
				System.out.println(txt);
			}
			for(int j=i+1; j<links.size(); j++) {
				String txt2=links.get(j).getText();
				
				if(txt.equals(txt2)) {
					dup++;
					fl=true;
					System.out.println("duplicate is:"+txt);
				}
			}
			
			if(href==null || href.isEmpty()) {
				System.out.println("this link is empty:"+href);
				continue;
			}
			
			URL linkUrl=new URL(href);
			HttpURLConnection conn=(HttpURLConnection) linkUrl.openConnection();
			conn.getReadTimeout();
			conn.setConnectTimeout(3000);
			conn.setReadTimeout(4000);
			
			conn.connect();
			
			if(conn.getResponseCode()<400) {
				System.out.println("valid link:"+conn+" with status"+conn.getResponseMessage());
			}else {
				System.out.println("invalid link:"+conn+" with response:"+conn.getResponseMessage());
			}
			
		}
		
	}
	
	@Test
	public void t02() {
		
		WebDriverWait mywait=new WebDriverWait(driver, Duration.ofSeconds(30));
		Wait<WebDriver> wait=new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(30)).pollingEvery(Duration.ofSeconds(4)).ignoring(NoSuchElementException.class);
		
		WebElement el1=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(null)));
		WebElement el2=wait.until(ExpectedConditions.elementToBeClickable(By.xpath(null)));
		wait.until(ExpectedConditions.textToBePresentInElement(el2, "active"));
		wait.until(ExpectedConditions.numberOfElementsToBe((By) el2, 2));
		boolean fl=wait.until(ExpectedConditions.titleContains("store"));
		WebElement el3=wait.until(new Function<WebDriver, WebElement>(){
			public WebElement apply(WebDriver driver) {
				return driver.findElement(By.xpath(null));
			}
		});
		WebElement el4=driver.findElement(By.xpath(null));
		
		int attempt=0;
		int retry=4;
		while(attempt<retry) {
		try {
		Actions act=new Actions(driver);
		act.moveToElement(el1).moveToElement(el3).moveToElement(el4).click().perform();
		act.dragAndDrop(el1, el4).perform();
		act.clickAndHold(el1).moveToElement(el4).release().perform();
		act.moveToElement(el1).keyDown(Keys.SHIFT).click().moveToElement(el2).click().moveToElement(el4).click().keyUp(Keys.SHIFT).perform();
		act.sendKeys(Keys.END).perform();
		el1.sendKeys("path of file");
		act.doubleClick(el1).perform();
		act.contextClick(el1).perform();
		break;
		}catch(StaleElementReferenceException e) {
		   attempt++;	
		}
		}
		Select slt=new Select(el1);
		
		slt.selectByVisibleText("india");
		slt.selectByIndex(3);
		slt.selectByValue("pin");
		 boolean flag=slt.isMultiple();
		slt.selectByContainsVisibleText("ind");
		slt.deselectAll();
		List<WebElement> opts=slt.getOptions();
		List<WebElement> selectedOpt=slt.getAllSelectedOptions();
		
		List<String> options=new ArrayList<>();
		
		for(int i=0; i<opts.size(); i++) {
			options.add(opts.get(i).getText());
			String txt=opts.get(i).getText();
			
			if(txt.contains("india")) {
				slt.selectByVisibleText(txt);
			}
			if(opts.get(i).isSelected()) {
				System.out.println("this is selected:"+txt);
			}
			
			if(opts.get(i).isDisplayed()) {
				System.out.println(txt);
			}
			
			if(txt.isEmpty()) {
				System.out.println("this is empty:"+txt);
			}
			for(int j=i+1; j<opts.size(); j++) {
				String txt2=opts.get(j).getText();
				
				if(txt.equals(txt2)) {
					System.out.println("this is duplicate:"+txt);
				}
			}
			
			if(i%2==0) {
				slt.selectByVisibleText(txt);
			}
			if(txt.contains("india") || txt.endsWith("asa") ||txt.length()==6) {
				slt.selectByVisibleText(txt);
			}
		}
		List<String> sortedOptions=new ArrayList<>(options);
		Collections.sort(sortedOptions);
		if(options.equals(sortedOptions)) {
			System.out.println(true);
		}else {
			System.out.println(false);
		}
		
		
		
		
	}
	@Test
	public void t04() {
	
		String tab1=driver.getWindowHandle();
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("inn.in");
		String tab2=driver.getWindowHandle();
		driver.switchTo().window(tab1);
		
		Set<String> tabs=driver.getWindowHandles();
		
		List<String> t=new ArrayList<>(tabs);
		
		driver.switchTo().window(t.get(2));
		
		
		
	}
	
	@Test
	public void t05() throws IOException {
		FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"\\testData\\test.xlsx");
		XSSFWorkbook wb=new XSSFWorkbook(fis);
		XSSFSheet sheet=wb.getSheet("Sheet 1");
		int lastRow=sheet.getLastRowNum();
		int lastCell=sheet.getRow(0).getLastCellNum();
		
		for(int i=1; i<=lastRow; i++) {
			XSSFRow row=sheet.getRow(i);
			for(int j=1; j<=lastCell; j++) {
				XSSFCell cell=row.getCell(j);
				
				System.out.println(cell.toString()+"\t");
			}
			System.out.println();
		}
		fis.close();
	}
	
	@Test
	public void t06() throws IOException {
		FileOutputStream fos=new FileOutputStream(System.getProperty("user.dir")+"\\testData\\cj.xlsx");
		 XSSFWorkbook wb=new XSSFWorkbook();
		 XSSFSheet sheet=wb.createSheet();
		 XSSFRow row1=sheet.getRow(0);
		 row1.getCell(0).setCellValue("inain");
		 row1.getCell(1).setCellValue("ia");
		 row1.getCell(3).setCellValue("pin");
		 
		 XSSFRow row2=sheet.getRow(1);
		 row2.getCell(0).setCellValue("inain");
		 row2.getCell(1).setCellValue("kn");
		 
		 
		 wb.write(fos);
		 
		 fos.close();
		 WebElement el1=driver.findElement(By.xpath(null));
		 JavascriptExecutor js=(JavascriptExecutor) driver;
		 js.executeScript("arguments[0].click();", el1);
		 js.executeScript("arguments[0].style.display='block';", el1);
		 js.executeScript("arguments[0].scrollIntoView(true);", el1);
		 js.executeScript("arguments[0].removeAttribute('readonly')", el1);
		 js.executeScript("window.scrollTo(0, 500);");
		 
		 driver.switchTo().frame(2);
		 driver.switchTo().frame("inai");
		 driver.switchTo().frame(el1);
		 driver.switchTo().activeElement();
		 driver.switchTo().parentFrame();
		 driver.switchTo().defaultContent();
		 
		 WebDriverWait mywait=new WebDriverWait(driver, Duration.ofSeconds(30));
		 Alert a=mywait.until(ExpectedConditions.alertIsPresent());
		 String msg=a.getText();
		 
		 if(msg.contains("inin")) {
			 a.sendKeys("indina");
			 a.accept();
		 }else {
			 a.dismiss();
		 }
		 
		 Assert.assertTrue(el1.isDisplayed());
		 Assert.assertEquals(el1.isSelected(), true);
		 SoftAssert sa=new SoftAssert();
		 sa.assertTrue(el1.getText().contains("indina"));
		 sa.assertAll();
		 sa.assertEquals(driver.getTitle(), "pintola");
	}
	
	@Test
	public void t07() {
		
	}
	
	
	
	
}
