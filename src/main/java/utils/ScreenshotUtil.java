package utils;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtil {

	public static void capture(WebDriver driver, String name) {
		try {
			File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			File dest = new File("target/screenshots/" + name +".png");
			FileUtils.copyFile(src,dest);
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
}
