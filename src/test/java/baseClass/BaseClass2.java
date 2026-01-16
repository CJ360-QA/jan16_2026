package baseClass;

import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass2 {

	
	public static WebDriver driver;
	public static Logger logger;
	public static Properties prop;
	
	@BeforeClass
	@Parameters ({"url","driver"})
		public void setup(String br, String url) {
			logger=LogManager.getLogger(this.getClass());
			if(driver==null) {
				switch(br.toLowerCase())
				{
				case "chrome": driver=new ChromeDriver();break;
				case "edge":driver=new EdgeDriver();break;
				default: System.out.println("invalid browser:"+br);return;
				
				}
				
				driver.get(url);
				
			}
	
	}
	
}
