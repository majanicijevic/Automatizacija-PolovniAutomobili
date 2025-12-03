package pages;

import base.BasePage;
import org.openqa.selenium.By;
import static utilities.SafeClickUtility.safeClick;
import static utilities.WaitUtility.explicitWaitUntilVisible;

public class LogovanjeNaMejlStranica extends BasePage {

    private By usernameField = By.id("username");
    private By passwordField = By.id("password");
    private By signInButton = By.xpath("//button[contains(text(),'Sign')]");

    public LogovanjeNaMejlStranica setUsernameField(String email) {
        set(usernameField, email);
        return this;
    }

    public LogovanjeNaMejlStranica setPasswordField(String password) {
        set(passwordField, password);
        return this;
    }

    public MejlStranica clickSignIn() {
        safeClick(signInButton);
        explicitWaitUntilVisible(20,By.xpath("//h2[@title='Inbox']"));
        return new MejlStranica();
    }
}
