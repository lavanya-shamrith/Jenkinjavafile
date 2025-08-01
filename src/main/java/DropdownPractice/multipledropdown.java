package DropdownPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class multipledropdown {
    public static void main(String[] args)throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.get("https://letcode.in/dropdowns");
        driver.manage().window().maximize();
        //single option:
        WebElement fruits=driver.findElement(By.id("fruits"));
        Select myfruit=new Select(fruits);
        myfruit.selectByValue("3");
        Thread.sleep(2000);

        myfruit.selectByVisibleText("Orange");
        //to get thePrinting we are using gettext (gettext should be given in the sout,
        //so we created webelement and webelement name in sout.
        WebElement dd=myfruit.getFirstSelectedOption();//it will print the last printed text
        System.out.println(dd.getText());


        //2.multipleoptionSelection
        //webelement should be created to use any dropdown

       WebElement multiOpt= driver.findElement(By.id("superheros"));//select
        //select class
        Select mymultiOption=new Select(multiOpt);//select class is seperately created.
        boolean ismul =mymultiOption.isMultiple();//boolean is important
        System.out.println("is multiple?"+ ismul);
        mymultiOption.selectByValue("bt");
        mymultiOption.selectByVisibleText("Aquaman");

        WebElement prep= mymultiOption.getFirstSelectedOption();//we cannot directly get the text while using dropdown
        //so we create webelem wand use the select class referen by giving getFirstSelectedOption
        System.out.println(prep.getText());


    }
}
