package pages;

import org.openqa.selenium.By;

import static utilities.DropDownUtility.selectByVisibleText;
import static utilities.JavaScriptUtility.scrollToElementJS;
import static utilities.SafeClickUtility.safeClick;
import static utilities.WaitUtility.explicitWaitUntilVisible;

public class PocetnaProfilStranica extends HomePage{

    private By markaPolje = By.id("brand");
    private By modelPolje = By.id("model");
    private By godinaOdPolje = By.id("year_from");
    private By karoserijaPolje = By.id("chassis");

    private By markaAudi = By.xpath("//li[@class='opt']/label[text()='Audi']");
    private By modelA6 = By.xpath("//label[text()='A4']");
    private By od2021 = By.xpath("(//*[@id='year_from']/following::li[contains(@class,'opt')]//label[   contains(normalize-space(translate(., ' ', ' ')), '2021')    and contains(normalize-space(translate(., ' ', ' ')), 'god') ])[1]");
    private By karoserijaLimuzina = By.xpath("//li[@class='opt']/label[text()='Limuzina']");
    private By pretragaDugme = By.xpath("//button[@name='submit_1']");

    public void setMarka() {
        scrollToElementJS(markaPolje);
        safeClick(markaAudi);
    }

    public void setModel() {
        scrollToElementJS(modelPolje);
        safeClick(modelA6);
    }

    public void setGodinaOd() {
        scrollToElementJS(godinaOdPolje);
        safeClick(od2021);
    }

    public void setKaroserija() {
        scrollToElementJS(karoserijaPolje);
        safeClick(karoserijaLimuzina);
    }

    public OglasiPage postaviKriterijumePretrage() {
        setMarka();
        setModel();
        setGodinaOd();
        setKaroserija();
        safeClick(pretragaDugme);
        return new OglasiPage();
    }
}
