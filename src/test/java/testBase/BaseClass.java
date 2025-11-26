
package testBase;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;
import java.util.Random;


import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class BaseClass {
	
	public WebDriver driver;
	public Logger logger;
	
	
	@BeforeClass(groups= {"sanity","datadriven","regression","master"})
	@Parameters({"os","browser"})
	public void Setup(String os, String br) throws Exception {
		//Location of property Files
        FileInputStream location = new FileInputStream("./src//test//resources//config.properties");
        logger=LogManager.getLogger(this.getClass());

        //Creating Properties class object
        Properties prop = new Properties();
        //Loading property File
        prop.load(location);
        String runmode=prop.getProperty("runmode");
// old traditional way using desired capability now no need becouse of chromeoption or edge option it automaticall detects        
//        if (runmode.equalsIgnoreCase("remote")) {
//
//            // 1️⃣ Correct Hub URL for Docker Grid
//            String hubURL = "http://localhost:4444/wd/hub";
//
//            DesiredCapabilities cap = new DesiredCapabilities();
//
//            // 2️⃣ OS Selection (Windows / Linux / Mac)
//            switch (os.toLowerCase()) {
//                case "windows":
//                    cap.setPlatform(Platform.WINDOWS);
//                    break;
//                    
//                case "linux":
//                    cap.setPlatform(Platform.LINUX);
//                    break;
//                    
//                case "macos":
//                    cap.setPlatform(Platform.MAC);
//                    break;
//
//                default:
//                    throw new Exception("Unsupported OS: " + os);
//            }
//
//            // 3️⃣ Browser Selection (Chrome / Firefox / Edge)
//            switch (br.toLowerCase()) {
//                case "chrome":
//                    cap.setBrowserName("chrome");
//                    break;
//
//                case "firefox":
//                    cap.setBrowserName("firefox");
//                    break;
//
//                case "edge":
//                case "msedge":
//                    cap.setBrowserName("MicrosoftEdge");
//                    break;
//
//                default:
//                    throw new Exception("Unsupported browser: " + br);
//            }
//
//            // 4️⃣ Create Remote Driver
//            driver = new RemoteWebDriver(new URL(hubURL), cap);
//        }
        // new mode in selenium 4
        if(runmode.equalsIgnoreCase("remote")) {
            //url
            String strurl = "http://192.168.239.1:4444/wd/hub";
            
            
            switch (br.toLowerCase()) {
            case "chrome":
                driver = new RemoteWebDriver(new URI(strurl).toURL(), new ChromeOptions());
                break;
            case "edge":
                driver = new RemoteWebDriver(new URI(strurl).toURL(), new EdgeOptions());
                break;
            case "firefox":
                driver = new RemoteWebDriver(new URI(strurl).toURL(), new FirefoxOptions());
                break;
            default:
                throw new IllegalArgumentException("Unsupported browser: " + br);
        }
        } 
        
        
        
        if(runmode.equalsIgnoreCase("local")) {
        	switch (br.toLowerCase()) {
            case "chrome":
                driver = new ChromeDriver();
                logger.info("Launching Chrome Browser");
                break;

            case "edge":
                driver = new EdgeDriver();
                logger.info("Launching Edge Browser");
                break;

            case "firefox":
                driver = new FirefoxDriver();
                logger.info("Launching Firefox Browser");
                break;

            default:
                logger.error("Invalid browser name provided: " + br);
                throw new IllegalArgumentException("Unsupported browser: " + br);
        }
        	
        }
        

        //Logger value
		
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(prop.getProperty("appurl"));
		driver.manage().window().maximize();
	}
	
	@AfterClass(groups= {"sanity","datadriven","regression","master"})
	public void TearDown() {
		driver.quit();
	}
	
	//Random int generator
	public String RandomTelephone() {
		 	Random random = new Random();
	        int num = random.nextInt(1000000000); 
	        String telephone =Integer.toString(num);
	        return telephone;
	}
	
	//Random String generator
	public String RandomString() {
	 	
        String Randomstring = RandomStringUtils.randomAlphabetic(5);
        return Randomstring.toUpperCase();
}
	
	//Random Pass generator
public String PassGen() {
		
        String Randomstring = RandomStringUtils.randomAlphanumeric(8);
        return Randomstring;
}
public String captureScreen(String tname) throws IOException {
    String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
    File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
    String destination = System.getProperty("user.dir") + "/screenshots/" + tname + "_" + timeStamp + ".png";
    File target = new File(destination);
    source.renameTo(target);
    return destination;
}

	
}
