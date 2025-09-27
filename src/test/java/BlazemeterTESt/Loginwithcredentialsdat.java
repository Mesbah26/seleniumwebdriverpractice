package BlazemeterTESt;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Loginwithcredentialsdat {
	 public void openbrowser()
	{
		 WebDriver driver =new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://auth.blazemeter.com/auth/realms/blazect/protocol/saml/clients/blazemeter#/");
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		 driver.findElement(By.xpath("//input[@id='username']")).sendKeys("mesbahulislam26@gmail.com");
		 driver.findElement(By.xpath("//input[@name='password']")).sendKeys("Dhaka123@");
		 driver.findElement(By.xpath("//input[@name='login']")).click();
		 driver.quit();
		 }
	public static void main(String[] args) {
		 Loginwithcredentialsdat lg=new  Loginwithcredentialsdat ();
		 lg.openbrowser();
		
	}
}
