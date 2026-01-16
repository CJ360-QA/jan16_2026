package pages;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class LoginPage extends CommonPage{

	
	public LoginPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy (xpath="//button[@id='text']/preceding::input[@id='txt']") WebElement preced;
	@FindBy (xpath="//select[@id='txt']/following::option[@id='txt']") WebElement foll;
	@FindBy (xpath="//img[@id='txt']/preceding-sibling::li[@id='txt']") WebElement ps;
	@FindBy (xpath="//span[@name='txt']/following-sibling::div[@id='txt']") WebElement span;
	@FindBy (xpath="(//a[contains(@id, 'text')])[3]") WebElement index;
	@FindBy (xpath="//div[starts-with(@name,'txt')]") WebElement sw;
	@FindBy (xpath="//a[@id='txt' and @name='name']") WebElement andOR;
	@FindBy (xpath="//span[@name='txt']/parent::div[@id='nna']") WebElement parent;
	@FindBy (xpath="//span[@name='txt']/ancestor::*[@id='txt']") WebElement star;
	@FindBy (xpath="//span[@name='txt']/child[@id='txt']") WebElement child;
	@FindBy (xpath="//span[@name='txt']/descendant::div/preceding-sibling::h2") WebElement desc;
	@FindBy (xpath="//span[@name='txt']/div[@id='txt']") WebElement div;
	@FindBy (xpath="//div[text()='txtt']") List<WebElement> txt;
	@FindBy (css="div[id='txt']") WebElement css;
	
	
	public MyAccount login(String name, String pass){
		
		preced.sendKeys(name);
		foll.sendKeys(pass);
		ps.click();
		
		
		
		return new MyAccount(driver);
	}
	
	
	public boolean isDisplay() {
		boolean fl=span.isDisplayed();
		return fl;
	}
	
	public boolean isEnable() {
		boolean fl=span.isEnabled();
		return fl;
	}
	
	public boolean isSelect() {
		boolean fl=span.isSelected();
		return fl;
	}
	
	public boolean isEmpty() {
		boolean fl=span.getText().isEmpty();
		return fl;
	}
	
	public boolean isMultiple(WebElement el1) {
		Select slt=new Select(span);
		boolean fl=slt.isMultiple();
		return fl;
	}
	public void isDisplay(String txt) {
	
		LoginPage lp=new LoginPage(driver);
		lp.isMultiple(andOR);
	}
	
	public void slttt() {
		Select slt=new Select(span);
		List<WebElement> opts=slt.getOptions();
		
		List<String> opt1=new ArrayList<>();
		
		for(int i=0; i<opts.size(); i++) {
			opt1.add(opts.get(i).getText());
		}
		List<String> opt2=new ArrayList<>(opt1);
		
		Collections.sort(opt2);
		
		if(opt1.equals(opt2)) {
			System.out.println("sorted");
		}else {
			System.out.println("not sorted");
		}
	}
	
	public void tlee() {
		for(int i=0;i<txt.size(); i++) {
			String price=txt.get(i).findElement(By.xpath(".//span[@id='txt']")).getText();
			String desc=txt.get(i).findElement(By.xpath(".//span[@id='txt']")).getText();
			System.out.println(desc+" "+price+"\t");
		}
		System.out.println();
	}
	
	public String ktt(List<WebElement> row, List<WebElement> header) {

		String data = "";

		for(int i=1; i<=row.size(); i++) {
			for(int j=1; j<=header.size(); j++) {
				
				 data=driver.findElement(By.xpath("//table[@id='txt']/tbody/tr["+i+"]/td["+j+"]")).getText();
			}
		}
		
				return data;
		
	}
	
	public int frameSize(List<WebElement> el1) {
		el1=driver.findElements(By.tagName("a"));
		
		int size=el1.size();
		return size;
	}
	
	
	
	
	
}
