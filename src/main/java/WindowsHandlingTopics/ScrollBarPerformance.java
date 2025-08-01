package WindowsHandlingTopics;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.util.List;

public class ScrollBarPerformance {
    public static void main(String[] args)throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        //we use javascript as the scrollbar scr is from javascript:
        JavascriptExecutor javascript= (JavascriptExecutor) driver;

        javascript.executeScript("window.scrollBy(0,600);");//consoleScript for whole window.
        Thread.sleep(3000);

        javascript.executeScript("document.querySelector('.tableFixHead').scrollTop=5000;");

       List<WebElement> amountvalue= driver.findElements(By.cssSelector(".tableFixHead td:nth-child(4)"));

int value=0;
for(int i=0 ;i<amountvalue.size(); i++) {
    value = value + Integer.parseInt(amountvalue.get(i).getText());//parse Int given bcox the value is integer
}
        System.out.println(value);
driver.findElement(By.cssSelector(".totalAmount")).getText();
//console$(.totalAmount)
    int total= Integer.parseInt(driver.findElement(By.cssSelector(".totalAmount")).getText().split(":")[1].trim());
        Assert.assertEquals(value,total); //this is to confirm the amount and given amount is same

}
}

