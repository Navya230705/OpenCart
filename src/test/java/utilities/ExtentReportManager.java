package utilities;


	import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.apache.commons.mail.DataSourceResolver;
import org.apache.commons.mail.DefaultAuthenticator;
import org.apache.commons.mail.ImageHtmlEmail;
import org.apache.commons.mail.resolver.DataSourceUrlResolver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
//import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import testBase.BaseTest;
	 
	public class ExtentReportManager implements ITestListener{
	 
	    public static ExtentReports extent;
	    public ExtentSparkReporter sparkReporter;
	    public ExtentTest test;
	   // public static String screenshotName;
	    String repName;
	         
	    public void onStart(ITestContext testContext) {
	         
	        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
	        repName = "TestReport-" +timeStamp +".html";
	        sparkReporter = new ExtentSparkReporter(".\\reports\\" + repName);
	        
	             
	        sparkReporter.config().setTheme(Theme.DARK);
	        sparkReporter.config().setDocumentTitle("Opencart Automation Report");
	        //sparkReporter.config().setEncoding("utf-8");
	        sparkReporter.config().setReportName("opencart Funtional Testing");
	         
	        extent = new ExtentReports();
	        extent.attachReporter(sparkReporter);
	        extent.setSystemInfo("Application", "OpenCart");
	        extent.setSystemInfo("Environment", "QA");
	        extent.setSystemInfo("User name", System.getProperty("user.name"));
	        
	        
	        String os = testContext.getCurrentXmlTest().getParameter("os");
	        extent.setSystemInfo("Operating System", os);
	        
	        String browser = testContext.getCurrentXmlTest().getParameter("browser");
	        extent.setSystemInfo("Browser", browser);
	        
	       List<String> includedGroups= testContext.getCurrentXmlTest().getIncludedGroups();
	        if(!includedGroups.isEmpty()) {
	        	extent.setSystemInfo("Groups", includedGroups.toString());
	        	}
	    }
	    public void onTestSuccess(ITestResult result) {
	    	test=extent.createTest(result.getTestClass().getName());
	    	test.assignCategory(result.getMethod().getGroups());
	    	test.log(Status.PASS,result.getName()+"got successfully executed");
	    
	    }
	    public void onTestFailure(ITestResult result) {
	    	test=extent.createTest(result.getTestClass().getName());
	    	test.assignCategory(result.getMethod().getGroups());
	    	test.log(Status.FAIL,result.getName()+ "got Failed");
	    	test.log(Status.INFO,result.getThrowable().getMessage());
	    	 String imgPath = new BaseTest().captureScreen(repName);
			 test.addScreenCaptureFromPath(imgPath);
	    }
	    public void onTestSkipped(ITestResult result) {
	    	test=extent.createTest(result.getTestClass().getName());
	    	test.assignCategory(result.getMethod().getGroups());
	    	test.log(Status.SKIP,result.getName()+"got skipped");
	    	test.log(Status.INFO,result.getThrowable().getMessage());
	    	
	    	try {
	    		//String imgPath = new BaseTest().captureScreen(result.getName());
	    		BaseTest bt = new BaseTest();
	    		String imgPath =bt.captureScreen(result.getName());
	    		test.addScreenCaptureFromPath(imgPath);
	    		
	    	}
	    	catch(Exception e1)
	    	{
	    		e1.printStackTrace();
	    	}
	    	
	    }
	    public void onFinish(ITestContext testContext) {
	    	extent.flush();
	    	
	    String pathOfExtentReport = System.getProperty("user.dir")+"\\reports\\"+repName;
	    File extentReport = new File(pathOfExtentReport);
	    
	    try {
	    	Desktop.getDesktop().browse(extentReport.toURI());
	    }catch(Exception e) {
	    	e.printStackTrace();
	    }
	    
	   /* try {
	    	URL url = new URL("file://"+System.getProperty("user.dir")+"\\reports\\"+repName);
	    	//create the email message
	    	ImageHtmlEmail email = new ImageHtmlEmail();
	    	email.setDataSourceResolver(new DataSourceUrlResolver(url));
	    	email.setHostName("smtp.googleemail.com");
	    	email.setSmtpPort(465);
	    	email.setAuthenticator(new DefaultAuthenticator("navyabobbili@gmail.com","Bobbili@N2307"));
	    	email.setSSLOnConnect(true);
	    	email.setFrom("navyabobbili@gmail.com");
	    	email.setSubject("Test results");
	    	email.setMsg("Please find Attached Report..");
	    	email.addTo("navya.uppuluri23@gmail.com");
	    	email.attach(url,"extent report", "please check report...");
	    	email.send();//send the email
	    }
	    catch(Exception e)
	    {
	    	e.printStackTrace();
	    }*/
	    
	    	
	    }
	 
	     
	  /*  public static void captureScreenshot() {
	         
	        TakesScreenshot screenshot = (TakesScreenshot)driver;
	           
	        // Call method to capture screenshot
	        File src = screenshot.getScreenshotAs(OutputType.FILE);
	 
	        try
	        {
	            Date d = new Date();
	            screenshotName = d.toString().replace(":", "_").replace(" ", "_") + ".jpg";  
	            FileUtils.copyFile(src,new File(System.getProperty("user.dir") + "\\reports\\" + screenshotName));
	            System.out.println("Successfully captured a screenshot");
	       } catch (IOException e) {
	           System.out.println("Exception while taking screenshot " + e.getMessage());
	      }
	    }*/
	}

 
