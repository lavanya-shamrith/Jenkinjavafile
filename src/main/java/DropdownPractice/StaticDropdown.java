package DropdownPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class StaticDropdown {
    public static void main(String[] args) {

        WebDriver driver=new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
       WebElement dd= driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
       //1.dropdown
       Select Dropdown=new Select(dd);
       Dropdown.selectByIndex(2);
       Dropdown.selectByValue("INR");
       Dropdown.selectByVisibleText("USD");
        System.out.println(Dropdown.getFirstSelectedOption().getText());

        //2.dropdown




    }
}
