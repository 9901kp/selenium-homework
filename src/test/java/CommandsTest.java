import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CommandsTest {
    public static void main(String[] args) throws InterruptedException {

        ChromeOptions options = new ChromeOptions();
        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("http://the-internet.herokuapp.com/dynamic_controls");

        WebElement enableButton = driver.findElement(By.xpath("//button[text()='Enable']"));
        enableButton.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement inputField = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@type='text']")));

        WebElement message = driver.findElement(By.id("message"));
        if (message.isDisplayed() && message.getText().contains("It's enabled!")) {
            System.out.println("Input field enabled and text visible");
        }

        WebElement disableButton = driver.findElement(By.xpath("//button[text()='Disable']"));
        if (disableButton.isDisplayed()) {
            System.out.println("Button text changed successfully");
        }

        inputField.sendKeys("Bootcamp");
        Thread.sleep(1000);
        inputField.clear();
        Thread.sleep(1000);


        // --- Drag and Drop ---
        driver.get("http://the-internet.herokuapp.com/drag_and_drop");

        WebElement columnA = driver.findElement(By.id("column-a"));
        WebElement columnB = driver.findElement(By.id("column-b"));

        if (columnA.getLocation().getY() == columnB.getLocation().getY()) {
            System.out.println("Columns A and B aligned successfully");
        }

        Thread.sleep(1000);
        driver.quit();
    }
}
