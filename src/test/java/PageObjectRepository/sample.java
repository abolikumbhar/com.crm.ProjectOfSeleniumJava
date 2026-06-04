package PageObjectRepository;

import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.crm.FileUtility.ReadFromProperties;
import com.crm.HomePage.Landing;

public class sample {
	public WebDriver driver=null;
	@Test
	public void main() throws IOException, InterruptedException {
	String browser = ReadFromProperties.singleData("browser");
	String url = ReadFromProperties.singleData("url");
	String username = ReadFromProperties.singleData("username");
	String password = ReadFromProperties.singleData("password");
	
	if(browser.equalsIgnoreCase("chrome")) {
		driver=new ChromeDriver();
	}
	else if(browser.equalsIgnoreCase("firefox")) {
		driver=new FirefoxDriver();
	}
	else if(browser.equalsIgnoreCase("edge")) {
		driver=new EdgeDriver();
	}
	else {
		driver=new ChromeDriver();
	}
	
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get(url);
	Landing landing=new Landing(driver);
	landing.getfeatures().click();
	Thread.sleep(2000);
	landing.getdemo().click();
	Thread.sleep(2000);
	landing.getmarketplace().click();
	Thread.sleep(2000);
	landing.getblog().click();
	driver.navigate().back(); 
	landing.getdownloads().click();
	Thread.sleep(2000);
	landing.getresources().click();
	Thread.sleep(2000);
	landing.getlogin().click();
	driver.navigate().back();
	
	Thread.sleep(2000);
	landing.getregister().click();
	driver.navigate().back();
	
	String parent = driver.getWindowHandle();
	landing.getstartNow().click();
	Set<String> handle = driver.getWindowHandles();
	for(String  web:handle) {
		driver.switchTo().window(web);
	}
	driver.switchTo().window(parent);
	
	landing.getfreeDownload().click();
	driver.navigate().back();
	landing.getQuickGuide().click();
	driver.navigate().back();
	landing.getViewDemo().click();
	

	}
}
