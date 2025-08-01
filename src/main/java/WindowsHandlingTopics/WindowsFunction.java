package WindowsHandlingTopics;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Iterator;
import java.util.Set;
public class WindowsFunction {

        public static void main(String[] args) {
            WebDriver driver = new ChromeDriver();
            driver.get("https://rahulshettyacademy.com/locatorspractice/");

            driver.findElement(By.className("blinkingText")).click();// p
            Set<String> windows = driver.getWindowHandles();
            Iterator<String> it = windows.iterator();
            String parentid = it.next();
            String childid = it.next();
            driver.switchTo().window(childid);
            System.out.println(driver.findElement(By.cssSelector(".im-para.red")).getText());
            driver.findElement(By.cssSelector(".im-para.red")).getText();
            String emailid = driver.findElement(By.cssSelector(".im-para.red")).getText().split("at")[1].trim().split(" ")[0];
            driver.switchTo().window(parentid);
            driver.findElement(By.id("inputUsername")).sendKeys(emailid);
        }
}

