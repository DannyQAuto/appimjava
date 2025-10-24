package Automation;

import com.github.javafaker.App;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utilities.BaseTest;
import utilities.Gestures;
import utilities.Logs;

import java.time.Duration;

public class ShoppingTests extends BaseTest {
    @BeforeMethod(alwaysRun = true)
    public void setUp (){

        Logs.info("Esperamos que la aplicacion cargue");
        final var wait  = new WebDriverWait(driver, Duration.ofSeconds(5));

       final var userName =  wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("test-Username")));


        Logs.info("Escribiendo el username");
        userName.sendKeys("standard_user");

        Logs.info("Escribiendo el pasword");
        driver.findElement(AppiumBy.accessibilityId("test-Password")).sendKeys("secret_sauce");

        Logs.info("Haciendo click en el boton de login");
        driver.findElement(AppiumBy.accessibilityId("test-LOGIN")).click();

        Logs.info("esperando que cargue la pagina shooping");
        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.androidUIAutomator("text(\"PRODUCTS\")")));


}
    @Test (groups = {regression, smoke})
    public void VerificarPaginaTest(){
        // Logs.info("Verificando la pagina de shopping");
        // sleep(1000);
        final var tituloProductos = driver.findElement(AppiumBy.androidUIAutomator("text(\"PRODUCTS\")"));


        final var botonFiltro = driver.findElement(AppiumBy.accessibilityId("test-Modal Selector Button"));

        final var botonVistaLista = driver.findElement(AppiumBy.accessibilityId("test-Toggle"));

        final var listaItems = driver.findElement(AppiumBy.accessibilityId("test-PRODUCTS"));

        softAssert.assertTrue(tituloProductos.isDisplayed());
        softAssert.assertTrue(botonFiltro.isDisplayed());
        softAssert.assertTrue(botonFiltro.isEnabled());
        softAssert.assertTrue(botonVistaLista.isDisplayed());
        softAssert.assertTrue(botonVistaLista.isEnabled());
        softAssert.assertTrue(listaItems.isDisplayed());
        softAssert.assertAll();
    }
    @Test (groups = {regression, smoke})
    public void filtroPrecioTest(){
        //sleep(1000);
        Logs.info("Clickeando en el boton de filtro");
        driver.findElement(AppiumBy.accessibilityId("test-Modal Selector Button")).click();

        Logs.info("Esperar que se muestre los filtros");
        final var wait = new WebDriverWait(driver, Duration.ofSeconds(3));

        final var opcionLowHigh = wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.androidUIAutomator("text(\"Price (low to high)\")")));

        Logs.info("Seleccionando la opcion de low to high");
       opcionLowHigh.click();

        Logs.info("Esperarndo que se refresque la lista");
        sleep(1000);

        Logs.info("Verificando la informacion del primer elemento");
        final var listaTitulos = driver.findElements(AppiumBy.accessibilityId("test-Item title"));
        final var   listaPrecios = driver.findElements(AppiumBy.accessibilityId("test-Price"));

        final var primerTitulo = listaTitulos.get(0).getText();
        final var primerPrecio = Double.parseDouble(listaPrecios.get(0).getText().replace("$", ""));

        softAssert.assertEquals(primerTitulo, "Sauce Labs Onesie");
        softAssert.assertEquals(primerPrecio, 7.99);
        softAssert.assertAll();

    }


    @Test (groups = {regression})
    public void dragDropItemTest(){
        Logs.info("Haciendo tap en el boton de formato lista");
        Gestures.tap(driver.findElement(AppiumBy.accessibilityId("test-Toggle")));

        Logs.info("Esperando que se ordene en formato lista");
        sleep(1500);

        final var listaBotonesArrastre = driver.findElements(
                AppiumBy.accessibilityId("test-Drag Handle"));

        final var elementoOrigen = listaBotonesArrastre.get(2); //3er elemento


        final var elementoDestino = driver.findElement(
                AppiumBy.accessibilityId("test-Cart drop zone"));

        Logs.info("Arrastrando el item hacia la barra para agregar al carrito ");
        Gestures.dragTo(elementoOrigen,elementoDestino);

        Logs.info("Verificando que haya un item en el carrito");
        final var labelTexto = driver.findElement(AppiumBy.androidUIAutomator("description(\"test-Cart\").childSelector(className(\"android.widget.TextView\"))"));

    Assert.assertEquals(Integer.parseInt(labelTexto.getText()),1);

    }


}
