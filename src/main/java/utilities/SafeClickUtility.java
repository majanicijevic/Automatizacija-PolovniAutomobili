package utilities;

import org.openqa.selenium.By;

public class SafeClickUtility extends JavaScriptUtility{

    public static void safeClick(By locator) {
        try {
            //Normal click
            driver.findElement(locator).click();
        } catch (Exception e) {
            System.out.println("Normal click failed, trying scrollToElementJS + click...");

            try {
                //Scroll + normal click
                scrollToElementJS(locator);
                driver.findElement(locator).click();
            } catch (Exception ex) {
                System.out.println("Click failed even after scroll, trying scrollToElementJS + clickJS...");

                try {
                    //Scroll + JS click
                    scrollToElementJS(locator);
                    clickJS(locator);
                } catch (Exception exc) {
                    System.out.println("Click failed even with clickJS: ");
                }
            }
        }
    }

}
