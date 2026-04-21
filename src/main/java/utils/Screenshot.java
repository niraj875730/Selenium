package utils;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.google.common.io.Files;

public class Screenshot {

    public static void takeLoginScreenshot(WebDriver driver, String fileName) {

        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);

            //dest
            File dest = new File("./screenshot/" + fileName + ".png");

            Files.copy(src, dest);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
