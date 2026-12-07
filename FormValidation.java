package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FormValidation {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/form_validation");
		Thread.sleep(2000);
		
		WebElement username=driver.findElement(By.xpath("//input[@id='username']"));
		username.sendKeys("abcd345");
		Thread.sleep(2000);
		WebElement email=driver.findElement(By.xpath("//input[@id='email']"));
		email.sendKeys("abc345@gmail.com");
		Thread.sleep(2000);
		WebElement age=driver.findElement(By.xpath("//input[@id='age']"));
		age.sendKeys("22");
		Thread.sleep(2000);
		WebElement pw=driver.findElement(By.xpath("//input[@id='password']"));
		pw.sendKeys("abcd3456");
		Thread.sleep(2000);
		WebElement box=driver.findElement(By.xpath("//input[@id='terms']"));
		box.click();
		Thread.sleep(2000);
		WebElement submit=driver.findElement(By.xpath("//button[@type='submit']"));
		submit.click();
		

	}

}
