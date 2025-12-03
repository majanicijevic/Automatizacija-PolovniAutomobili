package pages;

import org.openqa.selenium.By;

import static utilities.SafeClickUtility.safeClick;
import static utilities.SwitchToUtility.switchToFrameElement;
import static utilities.WaitUtility.explicitWaitUntilVisible;

public class PolovniAutomobiliMejlStranica extends MejlStranica {
    private By aktivacioniLink = By.xpath("//a[contains(@href, 'polovniautomobili.com/aktivacija-naloga')]");
    private By mejlOkvir = By.xpath("//div[@class='message-iframe p-0']/iframe");

    public void predjiNaMejlOkvir() {
        explicitWaitUntilVisible(10, mejlOkvir);
        switchToFrameElement(find(mejlOkvir));
    }
    public UspesnaRegistracijaStranica klikniAktivacioniLink() {
        predjiNaMejlOkvir();
        safeClick(aktivacioniLink);
        return new UspesnaRegistracijaStranica();
    }

}
