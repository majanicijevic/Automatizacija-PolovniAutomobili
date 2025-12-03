package pages;

import base.BasePage;
import org.openqa.selenium.By;

import static utilities.DropDownUtility.selectByVisibleText;
import static utilities.JavaScriptUtility.scrollToElementJS;
import static utilities.SafeClickUtility.safeClick;
import static utilities.WaitUtility.explicitWaitUntilVisible;

public class ProfilStranica extends BasePage {

    private By ime =  By.id("first_name");
    private By prezime = By.id("last_name");
    private By adresa = By.id("address");
    private By grad = By.id("city");
    private By okrug = By.id("region");
    private By drzava = By.id("country");
    private By mobilni = By.id("cellphone");
    private By sacuvajDugme = By.xpath("//button[@type='submit']");

    private By uspesnaPromena = By.xpath("//div[@class='uk-alert uk-alert-success']");
    private By mojProfil = By.xpath("//div[@class='uk-float-left']");
    private By odjaviSe = By.xpath("//a[@title='Odjavite se iz sistema']");

    public void setIme() {
        set(ime, "Marija");
    }

    public void setPrezime() {
        set(prezime, "Janicijevic");
    }

    public void setAdresa() {
        set(adresa, "Kraljevackog bataljona 378");
    }

    public void setGrad() {
        set(grad, "Kragujevac");
    }

    public void setOkrug() {
        scrollToElementJS(okrug);
        selectByVisibleText(okrug, "Šumadijski");
    }

    public void setDrzava() {
        scrollToElementJS(drzava);
        selectByVisibleText(drzava, "Srbija");
    }

    public void setMobilni() {
        set(mobilni, "062113366");
    }

    public void popuniPoljaPofila() {
        explicitWaitUntilVisible(20,ime);
        setIme();
        setPrezime();
        setAdresa();
        setGrad();
        setOkrug();
        setDrzava();
        setMobilni();
    }

    public void sacuvajIzmene() {
        safeClick(sacuvajDugme);
    }

    public HomePage odjava() {
        explicitWaitUntilVisible(10, uspesnaPromena);
        find(mojProfil);
        safeClick(odjaviSe);
        return new HomePage();
    }
}
