package pages;

import base.BasePage;
import org.openqa.selenium.By;

import static utilities.SafeClickUtility.safeClick;
import static utilities.WaitUtility.explicitWaitUntilClickable;

public class UspesnaRegistracijaStranica extends BasePage {

    private By pregledPonudeCheck = By.xpath("//input[@name='pregled_ponude']");
    private By potvrdiDugme = By.xpath("//button[@type='submit']");
    private By uReduDugme = By.xpath("//button[text()='U redu']");

    public void potvrdiPregledPonude() {
        safeClick(pregledPonudeCheck);
        safeClick(potvrdiDugme);
    }

    public ProfilStranica klikniURedu() {
        explicitWaitUntilClickable(10, uReduDugme);
        safeClick(uReduDugme);
        return new ProfilStranica();
    }
}
