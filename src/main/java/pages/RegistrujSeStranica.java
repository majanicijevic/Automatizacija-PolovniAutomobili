package pages;

import org.openqa.selenium.By;

import static utilities.JavaScriptUtility.clickJS;
import static utilities.JavaScriptUtility.scrollToElementJS;
import static utilities.SafeClickUtility.safeClick;

public class RegistrujSeStranica extends HomePage{

    private By emailPolje = By.id("email");
    private By lozinkaPolje = By.xpath("//input[@id='password_first']");
    private By ponoviLozinkuPolje = By.xpath("//input[@id='password_second']");
    private By uslovi1 = By.xpath("//input[@id='tos']");
    private By uslovi2 = By.xpath("//input[@id='easySaleConsent']");
    private By uslovi3 = By.xpath("//input[@id='easyBuyConsent']");
    private By registrujSeDugme = By.xpath("//button[contains(text(),'Registruj')]");

    public RegistrujSeStranica setEmailPolje(String email) {
        set(emailPolje, email);
        return this;
    }

    public RegistrujSeStranica setLozinkaPolje(String lozinka) {
        set(lozinkaPolje, lozinka);
        return this;
    }

    public void setPonoviLozinkuPolje(String lozinka) {
        set(ponoviLozinkuPolje, lozinka);
    }

    public void prihvatiUslove1() {
        safeClick(uslovi1);
    }

    public void prihvatiUslove2() {
        safeClick(uslovi2);
    }

    public void prihvatiUslove3() {
        safeClick(uslovi3);
    }

    public void klikniRegistrujSe() {
        safeClick(registrujSeDugme);
        //return new UspesnaRegistracijaStranica();
    }
}
