package testBase;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.openqa.selenium.Capabilities;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class BaseTest {
	public static WebDriver driver;
	public Logger logger;
	public Properties p;
	
	@Parameters({"os","browser"})
	@BeforeTest(groups= {"Sanity","Regression","Master","DataDriven"})
	public void setUp(String os,String br) throws IOException
	{
		//FileInputStream file = new FileInputStream("./src//test//resources//config.properties");
		FileReader fr= new FileReader("./src//test//resources//config.properties");
		p= new Properties();
		p.load(fr);
		logger=LogManager.getLogger(this.getClass());//log4j2
		/*if(p.getProperty("execution_env").equalsIgnoreCase("remote")){
			DesiredCapabilities capabilities = new DesiredCapabilities();
			//os
			if(os.equalsIgnoreCase("windows")) {
				capabilities.setPlatform(Platform.WIN11);
			}
			else if(os.equalsIgnoreCase("mac")){
				capabilities.setPlatform(Platform.MAC);
				
			}
			else {
				System.out.println("No matching os");
				return;
			}
			//browser
			switch(br.toLowerCase())
			{
			case "chrome" : capabilities.setBrowserName("Chrome");break;
			case "edge" : capabilities.setBrowserName("MicrosoftEdge");break;
			case "firefox" : capabilities.setBrowserName("firefox");break;
			
			default: System.out.println("No Matching browser");return;
			}
			driver = new RemoteWebDriver(new URL("http://192.168.1.64:4444/wd/hub"),capabilities);
			
		}*/
		
		//if(p.getProperty("execution_env").equalsIgnoreCase("local"))
		//{
		switch(br.toLowerCase())
		{
		case "edge" : driver= new EdgeDriver();break;
		case "chrome" : driver = new ChromeDriver();break;
		case "firefox" : driver = new FirefoxDriver(); break;
		default : System.out.println("Invalid driver...");return;
		}
		//}
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get(p.getProperty("appURL"));//reading url from properties file
		driver.manage().window().maximize();
		
	}
	@AfterTest(groups= {"Sanity","Regression","Master","DataDriven"})
	public void TearDown()
	{
		driver.quit();
		
	}
	public String genarateAlpha()
	{
		String randomAlpha =RandomStringUtils.randomAlphabetic(5);
		return randomAlpha;
		
	}
	public String genarateNumeric()
	{
		String randomNumeric =RandomStringUtils.randomNumeric(9);
		return randomNumeric;
		
	}
	public String genarateAlphaNumeric()
	{
		String randomAlpha =RandomStringUtils.randomAlphabetic(5);
		String randomNumeric =RandomStringUtils.randomNumeric(3);
		return (randomAlpha+randomNumeric);
		
	}
	public String captureScreen(String name) {
		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
		//TakesScreenshot takescreenshot = (TakesScreenshot) driver;
		//File sourceFile = takescreenshot.getScreenshotAs(OutputType.FILE);
		
		 File sourceFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		 
		String targetFilePath=System.getProperty("user.dir")+"\\scteenshots" + name +" "+timeStamp+ ".png";
		File targetFile = new File(targetFilePath);
		
		sourceFile.renameTo(targetFile);
		
		return targetFilePath;
	}
	
}
