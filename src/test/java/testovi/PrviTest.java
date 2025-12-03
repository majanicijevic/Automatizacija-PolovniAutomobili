package testovi;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.LogovanjeNaMejlStranica;
import pages.MejlStranica;
import utilities.BrowserUtility;

import java.util.Random;

import static base.BasePage.delay;
import static utilities.SwitchToUtility.acceptAlert;

@Test
public class PrviTest extends BaseTest {

    //Random rand = new Random();
    //String randomDigits = String.format("%09d", rand.nextInt(1_000_000_000));

    //String email = "marijajanicijevic+" + randomDigits + "@proton.me";
    //String password = "maki123456";


    public void testiranjeRegistracije(){

        Random rand = new Random();
        String randomDigits = String.format("%09d", rand.nextInt(1_000_000_000));

        String email = "marijajanicijevic+" + randomDigits + "@proton.me";
        String password = "maki123456";

        var registrujSeStranica = homePage.idiNaRegistraciju();
        registrujSeStranica.setEmailPolje(email).setLozinkaPolje(password);
        registrujSeStranica.setPonoviLozinkuPolje(password);
        registrujSeStranica.prihvatiUslove1();
        registrujSeStranica.prihvatiUslove2();
        registrujSeStranica.prihvatiUslove3();
        registrujSeStranica.klikniRegistrujSe();

        BrowserUtility.openNewTabAndSwitch("https://account.proton.me/mail");
        var logovanjeNaMejlStranica = new LogovanjeNaMejlStranica();
        logovanjeNaMejlStranica.setUsernameField("marijajanicijevic@proton.me");
        logovanjeNaMejlStranica.setPasswordField("Maki123456");
        var mejlStranica = logovanjeNaMejlStranica.clickSignIn();
        var polovniAutomobiliMejlStranica = mejlStranica.otvoriMejl();
        var uspesnaRegistracijaStranica = polovniAutomobiliMejlStranica.klikniAktivacioniLink();

        BrowserUtility.switchToNewWindow();
        uspesnaRegistracijaStranica.potvrdiPregledPonude();
        var profilStranica = uspesnaRegistracijaStranica.klikniURedu();
        profilStranica.popuniPoljaPofila();
        profilStranica.sacuvajIzmene();
        var pocetnaStranica = profilStranica.odjava();
        var prijavaStranica = pocetnaStranica.idiNaPrijavu();
        prijavaStranica.setUsername(email);
        prijavaStranica.klikniDalje();
        prijavaStranica.setPassword(password);
        var pocetnaProfilStranica = prijavaStranica.konacnaPrijava();
        var oglasiStranica = pocetnaProfilStranica.postaviKriterijumePretrage();

        String actualResponse = oglasiStranica.getResponse();
        Assert.assertTrue(actualResponse.contains("Audi"),
                "\n Actual Response (" + actualResponse +
                        ")\n ne sadrzi Audi u naslovu' \n");



        delay(5000);
    }

}
