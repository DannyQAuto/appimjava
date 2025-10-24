package Pages;

import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import utilities.BasePage;
import utilities.Logs;

public class LoginPageWin extends BasePage {

    private final By TextoRevisa = AppiumBy.xpath("//android.view.View[@content-desc=\"Revisa tu correo\"]");
    private final By Texto = AppiumBy.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.ImageView[2]");
    //private final By Texto = AppiumBy.xpath("//android.widget.Button[@content-desc=\"Ingresa aquí\"]");
    private final By dniInput = AppiumBy.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.ImageView[2]");
    private final By IngresarButton = AppiumBy.accessibilityId("Ingresar");
    private final By Codigo = AppiumBy.xpath("//android.widget.EditText");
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
        //softAssert.assertTrue(find(dniInput).isDisplayed());

      //  softAssert.assertAll();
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
        find(dniInput).sendKeys(dni);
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
    @Step("Ingresando a Recibo")

            public void VerifyRecibo(String codigo) throws InterruptedException{


            Logs.info("VALIDACION DE CODIGO");
        Thread.sleep(70000);
        find(Codigo).sendKeys(codigo);
        Thread.sleep(2000);
        //find(CerrarCampana).click();

        for (int i = 0; i < 1; i++) {
            find(SmartWifi).click(); // Realiza el clic en el elemento Recibo
            Thread.sleep(1000); // Espera 1 segundo (opcional)

            find(Home).click(); // Realiza el clic en el elemento Home
            Thread.sleep(1000); // Espera 1 segundo (opcional)
        }

            }

    @Step("Validar metodo de pago")

    public void MetodoPago() throws InterruptedException{

        Logs.info("Validar Metodo de pago");
        find(MiCuenta2).click();

        for (int i = 0; i < 1; i++) {
            find(MetodoPagos).click(); // Realiza el clic en el elemento Recibo
            Thread.sleep(1000); // Espera 1 segundo (opcional)

            find(BackMetodo).click(); // Realiza el clic en el elemento Home
            Thread.sleep(1000); // Espera 1 segundo (opcional)
        }
        find(BackMetodo).click();

    }
    @Step("Validar ayudar")

    public void Ayuda() throws InterruptedException{

        Logs.info("Validar Ayuda");
        find(MiCuenta2).click();

        for (int i = 0; i < 1; i++) {
            find(Ayuda).click(); // Realiza el clic en el elemento Recibo
            Thread.sleep(1000); // Espera 1 segundo (opcional)

            find(BackMetodo).click(); // Realiza el clic en el elemento Home
            Thread.sleep(1000); // Espera 1 segundo (opcional)
        }
        find(BackMetodo).click();
    }
    @Step("Validar Recibo")

    public void Recibo() throws InterruptedException{

        Logs.info("Validar Recibo");


        for (int i = 0; i < 1; i++) {
            find(Recibo).click(); // Realiza el clic en el elemento Recibo
            Thread.sleep(1000); // Espera 1 segundo (opcional)

            find(RegresarRecibo).click(); // Realiza el clic en el elemento Home
            Thread.sleep(1000); // Espera 1 segundo (opcional)
        }

    }
    @Step("Validar Nitro")

    public void Nitro() throws InterruptedException{

        Logs.info("Validar Nitro");


        for (int i = 0; i < 1; i++) {
            find(Nitro).click(); // Realiza el clic en el elemento Recibo
            Thread.sleep(1000); // Espera 1 segundo (opcional)

            find(CerrarNitro).click(); // Realiza el clic en el elemento Home
            Thread.sleep(1000); // Espera 1 segundo (opcional)
        }

    }
    @Step("Validar Ip")

    public void Ip() throws InterruptedException{

        Logs.info("Validar Ip");


        for (int i = 0; i < 1; i++) {
            find(Ip).click(); // Realiza el clic en el elemento Recibo
            Thread.sleep(1000); // Espera 1 segundo (opcional)

            find(CerrarIp).click(); // Realiza el clic en el elemento Home
            Thread.sleep(1000); // Espera 1 segundo (opcional)
        }

    }
    @Step("Validar Banner")

    public void Banner1() throws InterruptedException{

        Logs.info("Validar Banner");


        for (int i = 0; i < 1; i++) {
            find(Banner1).click(); // Realiza el clic en el elemento Recibo
            Thread.sleep(1000); // Espera 1 segundo (opcional)

            find(SalirBanner).click(); // Realiza el clic en el elemento Home
            Thread.sleep(1000); // Espera 1 segundo (opcional)
        }

    }
    @Step("Validar campana")

    public void Campana() throws InterruptedException{

        Logs.info("Validar Banner");


        for (int i = 0; i < 2; i++) {

            find(BannerCampana).click(); // Realiza el clic en el elemento Recibo
            Thread.sleep(1000); // Espera 1 segundo (opcional)

            find(CerrarCampana).click(); // Realiza el clic en el elemento Home
            Thread.sleep(1000); // Espera 1 segundo (opcional)
        }

    }
    @Step("Cerrar Sesion")

    public String CerrarSesion(){

        Logs.info("Cerrar Sesion");
        find(MiCuenta2).click();

        softAssert.assertEquals(find(CerrarSesion), "Cerrar sesión", "El mensaje de éxito no coincide con lo esperado.");
        softAssert.assertAll();

        find(CerrarSesion).click();
        find(Salir).click();


        return null;
    }

}
