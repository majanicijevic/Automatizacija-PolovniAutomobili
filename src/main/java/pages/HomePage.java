package pages;

import base.BasePage;
import org.openqa.selenium.By;

import static utilities.SafeClickUtility.safeClick;
import static utilities.WaitUtility.explicitWaitUntilVisible;

public class HomePage extends BasePage {

    private By registrujSe = By.xpath("//a[@class='top-menu-register js_ga-event']");
    private By prijaviSe = By.xpath("//div[@class='top-menu-profile position-relative']//a[@href='/login']");

    public RegistrujSeStranica idiNaRegistraciju() {
        safeClick(registrujSe);
        return new RegistrujSeStranica();
    }

    public PrijaviSeStranica idiNaPrijavu() {
        explicitWaitUntilVisible(10,prijaviSe);
        safeClick(prijaviSe);
        return new PrijaviSeStranica();
    }


}