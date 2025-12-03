package Definitions;

import PageObjects.*;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.concurrent.TimeUnit;

public class PaginaPrincipalDefinition {

   //Creando variables de la pagina principal
   PaginaPrincipalPage formulario;
   PopUpCookiesPage popupCookies;

    public PaginaPrincipalDefinition(){
        formulario = new PaginaPrincipalPage(Hooks.driver);
        popupCookies = new PopUpCookiesPage(Hooks.driver);

    }


    @Given("la web creai este disponible")
    public void la_web_creai_este_disponible() {
    Hooks.driver.get("https://www.creai.mx/");
        System.out.println("la pagina carga correctamente");


    }

    @When("muestra popup cookies y doy click en el boton allow all")
    public void muestraPopupCookiesYDoyClickEnElBotonAllowAll() {
        popupCookies.AbrirVentanaCookies();
        popupCookies.clickBtnAllow();
        popupCookies.CerrarVentanaCookies();
    }



    @And("validar el logo de la marca este visible")
    public void validarElLogoDeLaMarcaEsteVisible() {
        formulario.validarLogo();

    }
    @And("validar que exista un boton de contacto")
    public void validarQueExistaUnBotonDeContacto() {
        formulario.validarBtnContact();
    }

    @And("validar que exista la opcion Success stories")
    public void validarQueExistaLaOpcionSuccessStories() {
        formulario.validarMenuSuccessStories();

    }

    @And("validar que exista la opcion About us")
    public void validarQueExistaLaOpcionAboutUs() {
        formulario.validarMenuAboutUs();
    }

    @And("validar que exista la opcion Knowledge hub")
    public void validarQueExistaLaOpcionKnowledgeHub() {
        formulario.validarMenuKnowledgeHub();
    }

    @And("posicionarse en el menu services y hacer clic en Holistic AI Strategy")
    public void posicionarseEnElMenuServicesYHacerClicEnHolisticAIStrategy() {
        formulario.AbrirVentanaPrincipal();
        formulario.clickMenuServices();
        formulario.seleccionarHolistic();

    }


    @And("posicionarse en el menu contact")
    public void posicionarseEnElMenuContact() {
        formulario.AbrirVentanaPrincipal();
        formulario.clickMenuContact();
    }


    @And("en el formulario contact llenar todos los campos correspondientes para registrar")
    public void enElFormularioContactLlenarTodosLosCamposCorrespondientesParaRegistrar() {
        formulario.ingresarName("Magaly");
        formulario.ingresarEmail("magaly.churata@gmail.com");
        formulario.seleccionarPurpose("Holistic AI Strategy");
        formulario.ingresarDescripcion("Creai muchas gracias por contactarme y por la oportunidad de conocerlos");
        formulario.seleccionarOptAccept();
        formulario.seleccionarBtnContact();

    }
}
