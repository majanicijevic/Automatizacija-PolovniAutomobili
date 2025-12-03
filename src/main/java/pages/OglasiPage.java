package pages;

import org.openqa.selenium.By;

import static utilities.JavaScriptUtility.scrollToElementJS;
import static utilities.WaitUtility.explicitWaitUntilVisible;

public class OglasiPage extends PocetnaProfilStranica{

    private By prviOglas = By.xpath("//div[@class='js-hide-on-filter']//article[1]//h2");

    public String getResponse() {
        explicitWaitUntilVisible(10,prviOglas);
        return find(prviOglas).getText();

    }
}
