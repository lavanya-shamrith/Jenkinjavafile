package WindowsHandlingTopics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;

public class windowHandlingParentToChild {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");//parentwindow
        driver.manage().timeouts().implicitlyWait(2, TimeUnit.SECONDS);
        //childwindow
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//a[@class='blinkingText']")).click();
        //Syntax of windowhandle from parent to child
        Set<String> windows = driver.getWindowHandles();
        Iterator<String> windows1 = windows.iterator();

        //declaration
        String parentwindow = windows1.next();
        String childwindow = windows1.next();

        Thread.sleep(2000);
       driver.switchTo().window(childwindow);
      //String content= driver.findElement(By.xpath("//div//p[@class='hero_summary']")).getText();
        System.out.println(driver.findElement(By.cssSelector(".hero_summary")).getText().split("ah")[0].trim().split("")[1]);
        //System.out.println(content);

       //securespot:
        //System.out.println(driver.findElement(By.xpath("//div[@class='btn_wrapper']//a[@class='register_btn']")).getText());



    }
    }






