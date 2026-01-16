package baseClass;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.DataProvider;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

	public static WebDriver driver;
	
	public static Logger logger;
	public static Properties prop;
	
	public void setup() {
		logger=LogManager.getLogger(this.getClass());
		
		if(driver==null) {
			try {
				prop=new Properties();
				FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"\\src\\test\\resources\\configProp\\config.properties");
				prop.load(fis);
			}catch (IOException e) {
				throw new RuntimeException("failed to get the properties");
			}
			String browser=prop.getProperty("browser");
			
			if(browser.equalsIgnoreCase("chrome")) {
				WebDriverManager.chromedriver().setup();
				ChromeOptions opt=new ChromeOptions();
				opt.addArguments("--headless");
				opt.addArguments("--disable-notification");
				opt.addArguments("--start-maximized");
				driver =new ChromeDriver(opt);
			}else if(browser.equalsIgnoreCase("edge")) {
				EdgeOptions opt=new EdgeOptions();
				opt.addArguments("--incognito");
				driver=new EdgeDriver(opt);
			}else {
				throw new RuntimeException("invalid browser:"+browser);
			}
			
			driver.get(prop.getProperty("url"));
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			driver.manage().window().maximize();
			driver.manage().deleteAllCookies();
			Cookie cc=driver.manage().getCookieNamed("session id");
		}
	}
	
	
	@AfterClass
	public void teardown() {
		if(driver !=null) {
			driver.quit();
		}
	}
	
	@DataProvider (name="dp", indices= {1,2,3,7,5})
	public Object [][] loginData(){
		Object data[][]= {{"username","password"},
				{"username","password"},
				{"username","password"},
				{"username","password"},
				{"username","password"},
				{"username","password"},
				{"username","password"},
				{"username","password"},
				{"username","password"},
				{"username","password"}
		};
		return data;
	}
	
	
	public String captureScreen(String ss) throws IOException  {
		String time=new SimpleDateFormat("dd.MM.yyyy.hh.mm.ss").format(new Date());
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		
		String fileDrop=System.getProperty("user.dir")+"\\screenshots\\"+ss+time+Math.random()+".png";
		File trg=new File(fileDrop);
		FileUtils.copyFile(src, trg);
		return fileDrop;
	}
}
