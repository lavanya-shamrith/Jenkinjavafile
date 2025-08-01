package DropdownPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class AutoSuggestion {
    public static void main(String[] args)throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        // to open url
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
        driver.findElement(By.id("autosuggest")).sendKeys("ind");
        Thread.sleep(2000);

       List <WebElement> options= driver.findElements(By.cssSelector("li.ui-menu-item"));

       for(WebElement option:options){
           if(option.getText().equalsIgnoreCase("Indonesia")){
               option.click();
               System.out.println(driver.findElement(By.id("autosuggest")).getText());



           }

       }


        }
}
