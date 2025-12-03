package pages;

import org.openqa.selenium.By;

import static utilities.SafeClickUtility.safeClick;
import static utilities.WaitUtility.explicitWaitUntilVisible;

public class PrijaviSeStranica extends HomePage{

    private By usernameOkvir = By.id("username_header");
    private By dalje = By.xpath("//button[@id='next-step']");
    private By passwordOkvir = By.xpath("//input[@id='password_header']");
    private By prijavaDugme = By.xpath("//button[@type='submit' and @name='login']");

    public void setUsername(String username) {
        set(usernameOkvir, username);
    }

    public void klikniDalje() {
        safeClick(dalje);
    }

    public void setPassword(String password) {
        explicitWaitUntilVisible(5,passwordOkvir);
        set(passwordOkvir, password);
    }

    public PocetnaProfilStranica konacnaPrijava() {
        safeClick(prijavaDugme);
        return new PocetnaProfilStranica();
    }
}
