package PageObjects;

import Functions.funcionEsperar;
import Functions.funcionExcepciones;
import Functions.funcionVentana;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import javax.xml.xpath.XPath;

public class PaginaPrincipalPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private funcionEsperar objFuncionEsperar = new funcionEsperar();
    private funcionExcepciones objFuncionExcepciones = new funcionExcepciones();
    private String detalleError;
    private funcionVentana objFuncionVentana = new funcionVentana();

    private String ventanaUltima;

    private funcionExcepciones objLogErrores = new funcionExcepciones();

    protected static String textoLogo;
    protected static String lblMenuSuccessStories;

    protected static String lblAboutUs;

    protected static String lblKnowledgeHub;

    @FindBy(xpath = "//*[@id=\"w-dropdown-toggle-0\"]/div[1]/div[1]")
    private WebElement menuServices;


    @FindBy(xpath = "//*[@id=\"w-dropdown-list-0\"]/div/a[1]/div/div")
    private WebElement opcionHolistic;

    @FindBy(id = "Name") private WebElement txtName;

    @FindBy(id = "Email") private WebElement txtEmail;
    @FindBy(id = "purpose") private WebElement cboPurpose;

    @FindBy(id = "Message") private WebElement txtDescription;

    @FindBy(xpath = "//div[@class='w-checkbox-input w-checkbox-input--inputType-custom form_checkbox-icon']") private WebElement optAccept;

    @FindBy(xpath ="//input[@class='button is-icon w-button']") private WebElement btnContact;

    public PaginaPrincipalPage(WebDriver d) {
        driver = d;
        wait = new WebDriverWait(driver, 30);
        PageFactory.initElements(driver, this);

    }

    public void AbrirVentanaPrincipal() {
        try {
            System.out.println(driver.getWindowHandles());
            objFuncionVentana.cambiarVentanaNueva();
            ventanaUltima = driver.getWindowHandle();
        } catch (Exception Error) {
            detalleError = "Error en abrir ventana cookies";
            objFuncionExcepciones.logError(detalleError, Error);
        }
    }

    public void clickMenuServices() {
        try {
            objFuncionEsperar.EsperarTiempo(5);
            menuServices.click();

        } catch (Exception Error) {
            detalleError = "Error al seleccionar el boton Services";
            objLogErrores.logError(detalleError, Error);

        }

    }

    public void seleccionarHolistic() {
        opcionHolistic.click();

    }


    public void clickMenuContact() {
       // WebElement contactButton = driver.findElement(By.xpath("//a[@href='/contact' and @animation=\"button\"]"));
       //
        // WebElement contactButton = driver.findElement(By.xpath("//a[@href='/contact']//div[text()='Contact']"));

        WebElement contactButton = driver.findElement(By.xpath("//a[@href='/contact']//div[text()='Contact']"));
        contactButton.click();

    }

    public void validarBtnContact() {
        try {
           // WebElement btnContact = driver.findElement(By.xpath("//a[@trigger='contact_cta' and @class='button is-icon w-inline-block w--current' and @location='navbar' and @href=\"/contact\" and @location=\"navbar\"]"));

            WebElement contactButton = driver.findElement(By.xpath("//a[@href='/contact']//div[text()='Contact']"));

            if (contactButton.isDisplayed()) {
                System.out.println("El botón 'Contact' está visible.");
            } else {
                System.out.println("El botón 'Contact' está oculto.");
            }
        } catch (Exception Error) {
            detalleError = "Error al visualizar el boton contacto";
            objLogErrores.logError(detalleError, Error);
        }
    }
    public void validarLogo() {
        try {
            WebElement lblLogo = driver.findElement(By.xpath("//img[@class='navbar11_logo' and @src=\"https://cdn.prod.website-files.com/675956dcb85bc4b0c1667c15/67867fc4c286fc03a3394feb_Logo.svg\"]"));
                String srcLogo= lblLogo.getAttribute("src");

            if (srcLogo != null && !srcLogo.isEmpty()) {
                System.out.println("La imagen tiene un src válido: " + srcLogo);
            } else {
                System.out.println("La imagen no tiene src.");
            }


            //  if (lblLogo.isDisplayed()){
          //      System.out.println("El logo esta visible en la pagina");
          //  } else {
          //      System.out.println("El logo no esta visible");
         //   }
         //   textoLogo = lblLogo.getText();
         //   System.out.println(textoLogo);

        } catch (Exception Error) {
            detalleError = "Error al visualizar el logo creai";
            objLogErrores.logError(detalleError, Error);

        }

    }

        public void validarMenuSuccessStories(){
            try {
                System.out.println("Handle: " + driver.getWindowHandle());
                System.out.println("Titulo: " + driver.getTitle());
                WebElement menuSuccessStories = driver.findElement(By.xpath("//a[@href='/success-stories']//div[text()='Success stories']"));
                lblMenuSuccessStories = menuSuccessStories.getText();
                System.out.println(lblMenuSuccessStories);
                //objFuncionEsperar.EsperarTiempo(1);

            } catch (Exception Error) {
                detalleError = "Error al visualizar texto SuccessStories ";
                objLogErrores.logError(detalleError, Error);

            }

        }

    public void validarMenuAboutUs(){
        try {
            System.out.println("Handle: " + driver.getWindowHandle());
            System.out.println("Titulo: " + driver.getTitle());
            WebElement menuAboutUs = driver.findElement(By.xpath("//a[@href='/about-us']//div[text()='About us']"));
            lblAboutUs = menuAboutUs.getText();
            System.out.println(lblAboutUs);
            //objFuncionEsperar.EsperarTiempo(2);

        } catch (Exception Error) {
            detalleError = "Error al visualizar menu AboutUs ";
            objLogErrores.logError(detalleError, Error);

        }

    }

    public void validarMenuKnowledgeHub(){
        try {
            System.out.println("Handle: " + driver.getWindowHandle());
            System.out.println("Titulo: " + driver.getTitle());
            WebElement menuKnowledgeHub = driver.findElement(By.xpath("//a[@href='/knowledge-hub']//div[text()='Knowledge hub']"));
            lblKnowledgeHub = menuKnowledgeHub.getText();
            System.out.println(lblKnowledgeHub);
            //objFuncionEsperar.EsperarTiempo(2);

        } catch (Exception Error) {
            detalleError = "Error al visualizar menu KnowledgeHub";
            objLogErrores.logError(detalleError, Error);

        }

    }

    public void ingresarName(String Name) {
        try {
            txtName.clear();
            txtName.sendKeys(Name);
        } catch (Exception Error) {
            detalleError = "Error al ingresar Name";
            objLogErrores.logError(detalleError,Error);
        }
    }

    public void ingresarEmail(String Email) {
        try {
            txtEmail.clear();
            txtEmail.sendKeys(Email);
        } catch (Exception Error) {
            detalleError = "Error al ingresar Email";
            objLogErrores.logError(detalleError,Error);
        }
    }

    public void seleccionarPurpose(String Holistic_AI_Strategy) {
        try {
            cboPurpose.sendKeys(Holistic_AI_Strategy);
        } catch (Exception Error) {
            detalleError = "Error al seleccionar Holistic_AI_Strategy ";
            objLogErrores.logError(detalleError,Error);
        }
    }

    public void ingresarDescripcion(String Descripcion) {
        try {
            txtDescription.clear();
            txtDescription.sendKeys(Descripcion);
        } catch (Exception Error) {
            detalleError = "Error al ingresar Descripcion";
            objLogErrores.logError(detalleError,Error);
        }
    }

    public void seleccionarOptAccept() {
        try {
            optAccept.click();

        } catch (Exception Error) {
            detalleError = "Error al seleccionar Accept";
            objLogErrores.logError(detalleError,Error);
        }
    }

    public void seleccionarBtnContact() {
        try {
            btnContact.click();

        } catch (Exception Error) {
            detalleError = "Error al hacer click en el boton";
            objLogErrores.logError(detalleError,Error);
        }
    }
    }


