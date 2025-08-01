package Screenshot;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;

public class ScreenshotProgram {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.manage().deleteAllCookies();
        driver.get("https://www.google.com/");
        driver.manage().window().maximize();

        File screenshot=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        File destinationFile = new File("screenshot.png");
        //FileUtils.copyFile("screenshot","destinationFile");




    }
}
