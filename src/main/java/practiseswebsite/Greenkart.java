package practiseswebsite;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Arrays;
import java.util.List;


public class Greenkart {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        int j = 0;
        String[] items = {"Brocolli", "Cucumber", "Beetroot","Almonds"};

        driver.get(("https://rahulshettyacademy.com/seleniumPractise/#/"));
        List<WebElement> products = driver.findElements(By.cssSelector("h4.product-name"));
        for (int i = 0; i < products.size(); i++) {
            String[] name = products.get(i).getText().split("-");
            String vegetables = name[0].trim();

            List itemslist = Arrays.asList(items);//converting array list
            Thread.sleep(2000);
            if (itemslist.contains(vegetables)) {
                j++;
                driver.findElements(By.xpath("//button[text()='ADD TO CART']")).get(i).click();
                 if(j==4){
                     break;
                 }

            }
        }
    }
}
