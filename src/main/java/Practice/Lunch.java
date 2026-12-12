package Practice;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.io.File;

public class Lunch {

    public static void main(String[] args) {
        ChromeOptions options = new ChromeOptions();
//        options.addArguments("--start-maximized");
        options.addArguments("--start-fullscreen");
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://google.com");

        String path = "C:/Users/admin12/Downloads/titas-gurung-8NOpqulKiQw-unsplash (1).jpg";

        File file = new File(path);

        if (file.exists()) {
            System.out.println("File Downloaded Successfully");
        } else {
            System.out.println("File Not Downloaded");
        }

    }
}
