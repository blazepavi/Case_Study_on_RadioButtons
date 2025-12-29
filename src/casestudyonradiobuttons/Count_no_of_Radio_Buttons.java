package casestudyonradiobuttons;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import utility.helper;

public class Count_no_of_Radio_Buttons {

	
		
		public WebDriver driver;
	    @Test
	    public void TestDemoRadiobutton() throws Exception {
	        driver = helper.startBrowser("GC");
	        driver.navigate().to("https://www.easemytrip.com/");
	        driver.manage().window().maximize();
	        Thread.sleep(5000);
	        List<WebElement> liElements = driver.findElements(By.xpath("//nav[@id='divFamilyFare']//ul/li"));
	        System.out.println("Number of li elements: " + liElements.size());
	        for (WebElement li : liElements) {
	            System.out.println("Option: " + li.getText());
	        }
	        driver.quit();
	    }
	}
        
        
        
	


