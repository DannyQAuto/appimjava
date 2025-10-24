package Pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import utilities.BasePage;
import utilities.Gestures;
import utilities.Logs;

public class Solicitudes extends BasePage {

    private final By TextoRevisa = AppiumBy.xpath("//android.view.View[@content-desc=\"Revisa tu correo\"]");
    private final By Texto = AppiumBy.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.ImageView[2]");
    //private final By Texto = AppiumBy.xpath("//android.widget.Button[@content-desc=\"Ingresa aquí\"]");
    private final By dniInput = AppiumBy.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.ImageView[2]");
    private final By IngresarButton = AppiumBy.accessibilityId("Ingresar");
    private final By Codigo = AppiumBy.androidUIAutomator(
            "new UiSelector().className(\"android.widget.EditText\").index(4)");
    //private final By Codigo = AppiumBy.xpath("//android.widget.EditText[@index='4']");
    //private final By Codigo = AppiumBy.xpath("//android.widget.EditText[@bounds='[98,1328][1342,1496]']");
    private final By MiCuenta = AppiumBy.xpath("//android.widget.ImageView[@content-desc=\"Mi cuenta\"]");
    private final By MetodoPagos = AppiumBy.xpath("//android.view.View[@content-desc=\"Métodos de pago\"]");
    //private  final By errorMessage = AppiumBy.androidUIAutomator("description(\"test-Error message\").childSelector(className(\"android.widget.TextView\"))");
    private final By SmartWifi = AppiumBy.xpath("//android.widget.ImageView[@content-desc=\"Smart WiFi\"]");
    private final By Home = AppiumBy.xpath("//android.widget.ImageView[@content-desc=\"Inicio\"]");
    private final By MiCuenta2 = AppiumBy.xpath("//android.widget.ImageView[@content-desc=\"Mi cuenta\"]");
    private final By MetodoPago = AppiumBy.xpath("//android.view.View[@content-desc=\"Métodos de pago\"]");
    private final By BackMetodo = AppiumBy.xpath("//android.widget.Button[@content-desc=\"Back\"]");
    private final By Ayuda = AppiumBy.xpath("//android.view.View[@content-desc=\"Ayuda\"]");
    private final By Recibo = AppiumBy.xpath("//android.view.View[@content-desc=\"Pagar\n" +
            "Recibos\"]/android.widget.ImageView");
    private final By CerrarRecibo = AppiumBy.xpath("//android.widget.Button[@content-desc=\"Cerrar\"]");
    private final By RegresarRecibo = AppiumBy.xpath("//android.widget.Button[@content-desc=\"Back\"]");
    private final By Nitro = AppiumBy.xpath("//android.view.View[@content-desc=\"Activar\n" +
            "Nitro\"]/android.widget.ImageView");
    private final By Ip = AppiumBy.xpath("//android.view.View[@content-desc=\"Cambiar\n" +
            "IP\"]/android.widget.ImageView");
    private final By CerrarNitro = AppiumBy.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View[2]/android.view.View/android.view.View/android.widget.ImageView");
    private final By CerrarIp = AppiumBy.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View[2]/android.view.View/android.view.View/android.widget.ImageView");
    private final By CerrarSesion = AppiumBy.xpath("//android.widget.Button[@content-desc=\"Cerrar sesión\"]");
    private final By Salir = AppiumBy.xpath("//android.widget.Button[@content-desc=\"Salir\"]");
    private final By Banner1 = AppiumBy.androidUIAutomator("new UiSelector().className(\"android.view.View\").instance(19)");
    private final By Banner2 = AppiumBy.androidUIAutomator("new UiSelector().className(\"android.view.View\").instance(22)");
    private final By BannerCampana = AppiumBy.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.view.View/android.view.View[6]/android.view.View/android.view.View[1]");
    private final By SalirBanner = AppiumBy.xpath("//android.view.View[@content-desc=\"Dismiss\"]/android.view.View");
    private final By CerrarCampana = AppiumBy.xpath("//android.widget.ImageView");


    private final By IngresarSolicitudes =  AppiumBy.androidUIAutomator(
            "new UiSelector().description(\"Mis Solicitudes\")");
    private final By AgregarSolicitud = AppiumBy.xpath(
            "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView");

    private final By CelularPrincipal = AppiumBy.androidUIAutomator(
            "new UiSelector().className(\"android.widget.EditText\")");

    private final By CelularJuridica = AppiumBy.xpath("//android.widget.ScrollView/android.widget.EditText[1]");
    private final By comboTipoSolicitud = AppiumBy.androidUIAutomator(
            "new UiSelector().description(\"Tipo de solicitud\")");
    private final By CambioDePlan =  AppiumBy.xpath("//android.widget.Button[@content-desc=\"Cambio de titularidad\"]");

    private final By TipoCambio = AppiumBy.xpath("//android.widget.ImageView[@content-desc=\"Tipo de cambio\n" +
            "Persona natural\"]");
    private final By Juridica = AppiumBy.xpath("//android.widget.Button[@content-desc=\"Persona jurídica\"]");

    private final By RazonSocial = AppiumBy.xpath("//android.widget.ScrollView/android.widget.EditText[2]");
    private final By NumeroRuc = AppiumBy.xpath("//android.widget.ScrollView/android.widget.EditText[3]");
    private final By NombreYApellidoJuridica = AppiumBy.xpath("//android.widget.ScrollView/android.widget.EditText[4]");
    private final By DniJuridica =  AppiumBy.xpath("//android.widget.ScrollView/android.widget.EditText[5]");
    private final By EmailJuridica = AppiumBy.xpath(("//android.widget.ScrollView/android.widget.EditText[6]"));
    private final By NumeroJuridica = AppiumBy.xpath("//android.widget.ScrollView/android.widget.EditText[7]");

    private final By NombreYApellido =  AppiumBy.xpath("//android.widget.ScrollView/android.widget.EditText[2]");

    private final By DniSolicitud =  AppiumBy.xpath("//android.widget.ScrollView/android.widget.EditText[3]");

    private final By EmailSolicitud = AppiumBy.xpath(("//android.widget.ScrollView/android.widget.EditText[4]"));

    private final By NCelular =  AppiumBy.xpath("//android.widget.ScrollView/android.widget.EditText[5]");


    private final By VerDocumentos = AppiumBy.xpath(
            "//android.widget.ImageView[contains(@content-desc, 'Documentos requeridos')]");

    private final By DocumentoIdentidad = AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.ImageView\").instance(2)");

    private final By SelectPdf = By.xpath("//android.widget.ImageView[@resource-id=\"com.google.android.documentsui:id/icon_thumb\"]");

    private final By DocumentoNewTitutlar = AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.ImageView\").instance(4)");

    private final By DocumentoRuc = AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.ImageView\").instance(6)");

    private final By GuardarArchivo = AppiumBy.xpath("//android.widget.Button[@content-desc=\"Guardar\"]");

    private final By Terminos = By.xpath("//android.widget.CheckBox");
    private final By EnviarCambio = By.xpath("//android.widget.Button[@content-desc=\"Enviar\"]");

    private final By Finalizar = By.xpath("//android.widget.Button[@content-desc=\"Finalizar\"]");

    private final By Traslado = By.xpath("//android.widget.Button[@content-desc=\"Traslado\"]");
    private final By Departamento = By.xpath("//android.widget.ImageView[@content-desc=\"Departamento\"]");
    private final By Lima = By.xpath("//android.view.View[@content-desc=\"Lima\"]");
    private final By Provincia =   By.xpath("//android.widget.ImageView[@content-desc=\"Provincia\"]");
    private final By Lima2 = By.xpath("//android.view.View[@content-desc=\"Lima\"]");
    private final By Distrito = By.xpath("//android.widget.ImageView[@content-desc=\"Distrito\"]");
    private final By Brena = By.xpath("//android.view.View[@content-desc=\"Breña\"]");
    private final By NuevaDireccion = By.xpath("//android.widget.ScrollView/android.widget.EditText[2]");
    private final By Referencia = By.xpath("//android.widget.ScrollView/android.widget.EditText[3]");
    private final By cambiodeplan1 = By.xpath("//android.widget.Button[@content-desc=\"Cambio de plan\"]");
    private final By Detalle = By.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.widget.EditText[2]");
    private final By Reubicacion = By.xpath("//android.widget.Button[@content-desc=\"Reubicación de router\"]");
    private final By Contrato = By.xpath("//android.widget.Button[@content-desc=\"Solicitud de contrato\"]");
    private final By fonowin = By.xpath("//android.widget.Button[@content-desc=\"Cambio de número FONOWIN\"]");

    private final By Terminos1 = By.xpath("//android.widget.CheckBox");

private final By Termino2 = AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.CheckBox\")");

    private By PagoDoble = By.xpath("//android.widget.Button[@content-desc=\"Problemas con pago\"]");
    private By PagoOtraCuenta = By.xpath("//android.widget.Button[@content-desc=\"Realizó pago a otra cuenta\"]");
    private By NoSeActualiza = By.xpath("//android.widget.Button[@content-desc=\"No se actualizó el pago realizado\"]");
    private By Entidad = By.xpath("//android.widget.ScrollView/android.widget.EditText[2]");
    private By Operacion = By.xpath("//android.widget.ScrollView/android.widget.EditText[3]");
    private By ReciboPago = By.xpath("//android.widget.ScrollView/android.view.View[3]/android.widget.EditText");
    private By Fecha = By.xpath("//android.widget.ImageView[@content-desc=\"Fecha\"]");
    private By SelectFecha = By.xpath("//android.widget.Button[@content-desc=\"19, Thursday, June 19, 2025, Today\"]");
    private By OkFecha = By.xpath("//android.widget.Button[@content-desc=\"OK\"]");
    private By Hora = By.xpath("//android.widget.ImageView[@content-desc=\"Hora\"]");
    private By OkHora = By.xpath("//android.widget.Button[@content-desc=\"OK\"]");
    private By Adjuntar = By.xpath("//android.view.View[@content-desc=\"Adjunta la foto del pago realizado\"]/android.widget.ImageView[2]");
    private By SelectFoto = By.xpath("//android.widget.ImageView[@resource-id=\"com.google.android.providers.media.module:id/icon_thumbnail\"]");


    @Override
    @Step("Esperando que cargue la pagina de Login")
    public void waitPageToLoad(){
        waitPage(dniInput, this.getClass().getSimpleName());
    }

    public void waitPageToLoad0(){
        waitPage(Codigo, this.getClass().getSimpleName());
    }

    @Step("Esperando que cargue la pagina de codigo")
    public void waitPageToLoad1(){
        waitPage(SmartWifi, this.getClass().getSimpleName());
    }

    @Override
    @Step("Verificando la pagina de login")
    public void verifyPage(){
        Logs.info("Verificando la pagina de login");

    }
    @Step("Rellenando el formulario de login win")
    public void fillData(String dni){
        Logs.info("Escribiendo el dni");
        find(dniInput).sendKeys(dni);
        Logs.info("Haciendo click en ingresar");
        find(IngresarButton).click();


    }
    @Step("Logeando y autenticandose")

    public void fillText(String dni){

        Logs.info("LOGIN");
        find(Texto).click();
        Logs.info("Escribiendo el dni");
        find(dniInput).sendKeys(dni);
        Logs.info("Clic en ingresar dni");
        find(IngresarButton).click();

        //find(Recibo).click();
        //find(MiCuenta).click();
        //find(MetodoPagos).click();
        // find(Codigo).sendKeys(codigo);

        // softAssert.assertEquals(find(TextoRevisa),"Trabajo");
        //softAssert.assertEquals(find(Codigo), "CODIGOOO");
        //  softAssert.assertTrue(find(Texto).isDisplayed());
        // softAssert.assertEquals(find(Texto),"winner");
        //  softAssert.assertAll();
    }
    @Step("Validando Codigo")
    public void CodigoApp(String codigo) throws InterruptedException{

        Logs.info("Click al codigo");
        find(Codigo).click();
        Thread.sleep(2000);
        Logs.info("Escribiendo el codigo");
        find(Codigo).sendKeys(codigo);
        Thread.sleep(7000);

    }
    @Step("Cambio de Titularidad")

    public void CambiodeTitularidadNatural(String Celular1,String nombre,String Dni,String Email,String Celular) throws InterruptedException{

        Logs.info("Clic en solicitudes");
        find(IngresarSolicitudes).click();
        Thread.sleep(3000);
        Logs.info("Agregar solicitud");
        find(AgregarSolicitud).click();
        Thread.sleep(3000);
        find(CelularPrincipal).click();
        Thread.sleep(2000);
        Logs.info("Escribir celular principal");
        find(CelularPrincipal).sendKeys(Celular1);
        Thread.sleep(2000);
        Logs.info("Seleccionar el combo");
        find(comboTipoSolicitud).click();
        Thread.sleep(3000);
        Logs.info("Seleccionar cambio de titularidad");
        find(CambioDePlan).click(); // Realiza el clic en el elemento Home
        Thread.sleep(2000); // Espera 1 segundo (opcional)
        find(NombreYApellido).click(); // Realiza el clic en el elemento Home
        Thread.sleep(2000); // Espera 1 segundo (opcional)
        Logs.info("Escribir nombre y apellido");
        find(NombreYApellido).sendKeys(nombre);
        Thread.sleep(2000);
        find(DniSolicitud).click(); // Realiza el clic en el elemento Homex
        Thread.sleep(2000); // Espera 1 segundo (opcional)
        Logs.info("Escribir dni");
        find(DniSolicitud).sendKeys(Dni); // Realiza el clic en el elemento Home
        Thread.sleep(2000); // Espera 1 segundo (opcional)
        find(EmailSolicitud).click(); // Realiza el clic en el elemento Home
        Thread.sleep(2000); // Espera 1 segundo (opcional)
        Logs.info("Escribir email");
        find(EmailSolicitud).sendKeys(Email); // Realiza el clic en el elemento Home
        Thread.sleep(5000); // Espera 1 segundo (opcional)
        find(NCelular).click(); // Realiza el clic en el elemento Home
        Thread.sleep(2000); // Espera 1 segundo (opcional)
        Logs.info("Escribir celular");
        find(NCelular).sendKeys(Celular);
        Thread.sleep(3000);
        getDriver().pressKey(new KeyEvent(AndroidKey.ENTER));
       // Realiza el clic en el elemento Home
        Thread.sleep(2000); // Espera 1 segundo (opcional)
        Logs.info("clic en agregar documentos");
        find(VerDocumentos).click(); // Realiza el clic en el elemento Home
        Thread.sleep(2000); // Espera 1 segundo (opcional)
        Logs.info("Agregando documento 1");
        find(DocumentoIdentidad).click();
        Thread.sleep(3000);
        find(SelectPdf).click();
        Thread.sleep(3000);
        Logs.info("Agregando documento 2");

        find(DocumentoNewTitutlar).click();
        Thread.sleep(3000);
        find(SelectPdf).click();
        Thread.sleep(3000);
        find(GuardarArchivo).click();
        Thread.sleep(2000);
        find(Terminos).click();
        Thread.sleep(3000);
        find(EnviarCambio).click();
        Thread.sleep(3000);
        find(Finalizar).click();

    }
    public void CambiodeTitularidadJuridica(String Celular1,String Razon,String Ruc,String nombre,String Dni,String Email,String Celular) throws InterruptedException{

        Logs.info("VALIDAR SOLICITUD 3");
        find(IngresarSolicitudes).click();
        Thread.sleep(3000);
        find(AgregarSolicitud).click();
        Thread.sleep(3000);
        find(CelularPrincipal).click();
        Thread.sleep(2000);
        find(CelularPrincipal).sendKeys(Celular1);
        Thread.sleep(2000);
        find(comboTipoSolicitud).click();
        Thread.sleep(3000);
        find(CambioDePlan).click(); // Realiza el clic en el elemento Home
        Thread.sleep(2000); // Espera 1 segundo (opcional)
        find(TipoCambio).click();
        Thread.sleep(2000);
        find(Juridica).click();
        Thread.sleep(2000);
        find(RazonSocial).click();
        Thread.sleep(2000);
        find(RazonSocial).sendKeys(Razon);
        Thread.sleep(2000);
        find(NumeroRuc).click();
        Thread.sleep(2000);
        find(NumeroRuc).sendKeys(Ruc);
        Thread.sleep(2000);
        find(NombreYApellidoJuridica).click(); // Realiza el clic en el elemento Home
        Thread.sleep(2000); // Espera 1 segundo (opcional)
        find(NombreYApellidoJuridica).sendKeys(nombre);
        Thread.sleep(2000);
        find(DniJuridica).click(); // Realiza el clic en el elemento Homex
        Thread.sleep(2000); // Espera 1 segundo (opcional)
        find(DniJuridica).sendKeys(Dni); // Realiza el clic en el elemento Home
        Thread.sleep(2000); // Espera 1 segundo (opcional)
        find(EmailJuridica).click(); // Realiza el clic en el elemento Home
        Thread.sleep(2000); // Espera 1 segundo (opcional)
        find(EmailJuridica).sendKeys(Email); // Realiza el clic en el elemento Home
        Thread.sleep(5000); // Espera 1 segundo (opcional)
        find(NumeroJuridica).click(); // Realiza el clic en el elemento Home
        Thread.sleep(2000); // Espera 1 segundo (opcional)
        find(NumeroJuridica).sendKeys(Celular);
        Thread.sleep(3000);
        getDriver().pressKey(new KeyEvent(AndroidKey.ENTER));
        // Realiza el clic en el elemento Home
        Thread.sleep(2000); // Espera 1 segundo (opcional)
        final var maninCanvas = find(AppiumBy.xpath("//android.widget.ScrollView"));
        Gestures.swipeVertical(50,50,20,maninCanvas);
        find(VerDocumentos).click(); // Realiza el clic en el elemento Home
        Thread.sleep(2000); // Espera 1 segundo (opcional)
        find(DocumentoIdentidad).click();
        Thread.sleep(3000);
        find(SelectPdf).click();
        Thread.sleep(3000);
        find(DocumentoNewTitutlar).click();
        Thread.sleep(3000);
        find(SelectPdf).click();
        Thread.sleep(3000);
        find(DocumentoRuc).click();
        Thread.sleep(3000);
        find(SelectPdf).click();
        Thread.sleep(3000);
        find(GuardarArchivo).click();
        Thread.sleep(2000);
        Gestures.swipeVertical(50,50,20,maninCanvas);
        find(Terminos).click();
        Thread.sleep(3000);
        find(EnviarCambio).click();
        Thread.sleep(3000);
        find(Finalizar).click();


    }
    public void traslado(String Celular1,String NewDireccion,String NewReferencia) throws InterruptedException{

        Logs.info("Solicitud traslado");
        find(IngresarSolicitudes).click();
        Thread.sleep(3000);
        find(AgregarSolicitud).click();
        Thread.sleep(3000);
        find(CelularPrincipal).click();
        Thread.sleep(2000);
        find(CelularPrincipal).sendKeys(Celular1);
        Thread.sleep(2000);
        find(comboTipoSolicitud).click();
        Thread.sleep(3000);
        find(Traslado).click(); // Realiza el clic en el elemento Home
        Thread.sleep(2000); // Espera 1 segundo (opcional)
        find(Departamento).click();
        Thread.sleep(3000);
        find(Lima).click();
        Thread.sleep(3000);
        find(Provincia).click();
        Thread.sleep(3000);
        find(Lima2).click();
        Thread.sleep(3000);
        find(Distrito).click();
        Thread.sleep(3000);
        find(Brena).click();
        Thread.sleep(3000);

        find(NuevaDireccion).click();
        Thread.sleep(3000);
        find(NuevaDireccion).sendKeys(NewDireccion);
        Thread.sleep(3000);
        find(Referencia).click();
        Thread.sleep(3000);
        find(Referencia).sendKeys(NewReferencia);
        Thread.sleep(3000);
        final var maninCanvas = find(AppiumBy.xpath("//android.widget.ScrollView"));
        Gestures.swipeVertical(50,50,20,maninCanvas);
        Thread.sleep(3000);
        find(Terminos).click();
        Thread.sleep(3000);
        find(EnviarCambio).click();
        Thread.sleep(3000);
        find(Finalizar).click();
    }
    public void cambiodeplan(String Celular1,String Detalle1) throws InterruptedException{


        Logs.info("Solicitud cambio de plan");
        find(IngresarSolicitudes).click();
        Thread.sleep(3000);
        find(AgregarSolicitud).click();
        Thread.sleep(3000);
        find(CelularPrincipal).click();
        Thread.sleep(2000);
        find(CelularPrincipal).sendKeys(Celular1);
        Thread.sleep(2000);
        find(comboTipoSolicitud).click();
        Thread.sleep(3000);
        find(cambiodeplan1).click(); // Realiza el clic en el elemento Home
        Thread.sleep(2000); // Espera 1 segundo (opcional)
        find(Detalle).click();
        Thread.sleep(3000);
        find(Detalle).sendKeys(Detalle1);
        Thread.sleep(2000);
        find(Terminos1).click();
        Thread.sleep(3000);
        find(Terminos1).click();
        Thread.sleep(3000);
        find(EnviarCambio).click();
        Thread.sleep(3000);
        find(Finalizar).click();
    }
    public void reubicacionRouter(String Celular1,String Detalle1) throws InterruptedException{


        Logs.info("ReubicaciondeRouter");
        find(IngresarSolicitudes).click();
        Thread.sleep(3000);
        find(AgregarSolicitud).click();
        Thread.sleep(3000);
        find(CelularPrincipal).click();
        Thread.sleep(2000);
        find(CelularPrincipal).sendKeys(Celular1);
        Thread.sleep(2000);
        find(comboTipoSolicitud).click();
        Thread.sleep(3000);
        find(Reubicacion).click(); // Realiza el clic en el elemento Home
        Thread.sleep(2000); // Espera 1 segundo (opcional)
        find(Detalle).click();
        Thread.sleep(3000);
        find(Detalle).sendKeys(Detalle1);
        Thread.sleep(3000);
        find(Termino2).click();
        Thread.sleep(3000);
        find(Termino2).click();
        Thread.sleep(3000);
        find(EnviarCambio).click();
        Thread.sleep(3000);
        find(Finalizar).click();
    }
    public void SolicitudContrato(String Celular1,String Detalle1) throws InterruptedException{


        Logs.info("Contrato");
        find(IngresarSolicitudes).click();
        Thread.sleep(3000);
        find(AgregarSolicitud).click();
        Thread.sleep(3000);
        find(CelularPrincipal).click();
        Thread.sleep(2000);
        find(CelularPrincipal).sendKeys(Celular1);
        Thread.sleep(2000);
        find(comboTipoSolicitud).click();
        Thread.sleep(3000);
        find(Contrato).click(); // Realiza el clic en el elemento Home
        Thread.sleep(2000); // Espera 1 segundo (opcional)
        find(Detalle).click();
        Thread.sleep(3000);
        find(Detalle).sendKeys(Detalle1);
        Thread.sleep(2000);
        find(Terminos1).click();
        Thread.sleep(3000);
        find(Terminos1).click();
        Thread.sleep(3000);
        find(EnviarCambio).click();
        Thread.sleep(3000);
        find(Finalizar).click();
    }
    public void fonowin(String Celular1,String Detalle1) throws InterruptedException{


        Logs.info("Contrato");
        find(IngresarSolicitudes).click();
        Thread.sleep(3000);
        find(AgregarSolicitud).click();
        Thread.sleep(3000);
        find(CelularPrincipal).click();
        Thread.sleep(2000);
        find(CelularPrincipal).sendKeys(Celular1);
        Thread.sleep(2000);
        find(comboTipoSolicitud).click();
        Thread.sleep(3000);
        find(fonowin).click(); // Realiza el clic en el elemento Home
        Thread.sleep(2000); // Espera 1 segundo (opcional)
        find(Detalle).click();
        Thread.sleep(3000);
        find(Detalle).sendKeys(Detalle1);
        Thread.sleep(2000);
        find(Terminos1).click();
        Thread.sleep(3000);
        find(Terminos1).click();
        Thread.sleep(3000);
        find(EnviarCambio).click();
        Thread.sleep(3000);
        find(Finalizar).click();
    }
    public void pagodoble(String Celular1,String Entidad1,String Operacion1,String Recibo1) throws InterruptedException{


        Logs.info("PagoDoble");
        find(IngresarSolicitudes).click();
        Thread.sleep(3000);
        find(AgregarSolicitud).click();
        Thread.sleep(3000);
        find(CelularPrincipal).click();
        Thread.sleep(2000);
        find(CelularPrincipal).sendKeys(Celular1);
        Thread.sleep(2000);
        find(comboTipoSolicitud).click();
        Thread.sleep(4000);
        find(PagoDoble).click(); // Realiza el clic en el elemento Home
        Thread.sleep(2000); // Espera 1 segundo (opcional)
        find(Entidad).click();
        Thread.sleep(3000);
        find(Entidad).sendKeys(Entidad1);
        Thread.sleep(3000);
        find(Operacion).click();
        Thread.sleep(3000);
        find(Operacion).sendKeys(Operacion1);
        Thread.sleep(2000);
        find(ReciboPago).click();
        Thread.sleep(3000);
        find(ReciboPago).sendKeys(Recibo1);
        Thread.sleep(2000);
        find(Fecha).click();
        Thread.sleep(3000);
        find(SelectFecha).click();
        Thread.sleep(3000);
        find(OkFecha).click();
        Thread.sleep(3000);
        find(Hora).click();
        Thread.sleep(3000);
        find(OkHora).click();
        Thread.sleep(3000);
        find(Adjuntar).click();
        Thread.sleep(3000);
        find(SelectFoto).click();
        Thread.sleep(3000);
        final var maninCanvas = find(AppiumBy.xpath("//android.widget.ScrollView"));
        Gestures.swipeVertical(50,50,20,maninCanvas);
        find(Terminos1).click();
        Thread.sleep(3000);
        find(EnviarCambio).click();
        Thread.sleep(3000);
        find(Finalizar).click();
    }
}
