package pages;

import org.openqa.selenium.By;

import static utilities.SafeClickUtility.safeClick;

public class MejlStranica extends LogovanjeNaMejlStranica{

    private By aktivacionaKartica = By.xpath("//span[@title='noreply@polovniautomobili.com']");

    public PolovniAutomobiliMejlStranica otvoriMejl() {
        safeClick(aktivacionaKartica);
        return new PolovniAutomobiliMejlStranica();
    }
}
