package utilities;

import org.openqa.selenium.JavascriptExecutor;

import java.util.Set;

import static utilities.SwitchToUtility.switchToWindow;

public class BrowserUtility extends Utility{

    private static String originalTabHandle;

    public static void saveCurrentTab() {
        originalTabHandle = driver.getWindowHandle();
    }

    public static void openNewTab(String url) {
        String jsScript = "window.open('" + url + "', '_blank');";
        ((JavascriptExecutor) driver).executeScript(jsScript);
    }

    public static void openNewTabAndSwitch(String url) {
        ((JavascriptExecutor) driver).executeScript("window.open('" + url + "', '_blank');");

        for (String handle : driver.getWindowHandles()) {
            driver.switchTo().window(handle);
        }
    }

    public static void switchBackToOriginalTab() {
        if (originalTabHandle != null) {
            driver.switchTo().window(originalTabHandle);
        } else {
            throw new IllegalStateException("The original tab handle is not saved. Call saveCurrentTab() before opening a new tab.");
        }
    }

    public static void closeCurrentTabAndSwitchBack() {
        driver.close();
        switchBackToOriginalTab();
    }

    public static void switchToNewWindow() {
        // Step 1: Get The Current "Main" Window Handle
        String currentHandle = driver.getWindowHandle();
        System.out.println("Main Window ID: " + currentHandle + "\n");

        // Step 2: Get All Window Handles
        Set<String> allHandles = driver.getWindowHandles();
        System.out.println("# of Open Windows: " + allHandles.size());

        // Step 3: Switch To The New Window Using The Window Handle
        for (String handle : allHandles) {
            if (currentHandle.equals(handle)) {
                System.out.println("1st Window ID: " + handle);
            } else {
                switchToWindow(handle);
                System.out.println("2nd Window ID: " + handle);
            }
        }
    }
}
