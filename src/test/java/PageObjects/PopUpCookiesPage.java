package PageObjects;

import Functions.funcionExcepciones;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import Functions.funcionVentana;

import javax.xml.xpath.XPath;

public class PopUpCookiesPage {
    private WebDriver driver;
    private WebDriverWait wait;



    @FindBy(xpath = "//*[@id=\"CybotCookiebotDialogBodyLevelButtonLevelOptinAllowAll\"]") public WebElement btnAllow;

    private funcionExcepciones objFuncionExcepciones = new funcionExcepciones();
    private String detalleError;
    private funcionVentana objFuncionVentana = new funcionVentana();

    private String ventanaUltima;

    public void AbrirVentanaCookies(){
        try {
            System.out.println(driver.getWindowHandles());
            objFuncionVentana.cambiarVentanaNueva();
            ventanaUltima = driver.getWindowHandle();
        } catch (Exception Error) {
            detalleError = "Error en abrir ventana cookies";
            objFuncionExcepciones.logError(detalleError,Error);
        }
    }
    public void CerrarVentanaCookies() {
        try {
            System.out.println(driver.getWindowHandles());
            // objFuncionEsperar.EsperarCierreVentana(ventanaUltima);
            objFuncionVentana.cambiarVentanaInicial();
            // objFuncionEsperar.EsperarTiempo(5);
            System.out.println("Fin cerrar ventana");
        } catch (Exception Error) {
            detalleError = "Error al cerrar ventana cookies";
            // objLogErrores.logError(detalleError, Error);
        }
    }

    public void clickBtnAllow(){
            btnAllow.click();
    }


     public PopUpCookiesPage(WebDriver d) {
        driver = d;
        wait = new WebDriverWait(driver,30);
        PageFactory.initElements(driver,this);
    }

}
