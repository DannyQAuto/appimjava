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

public class ItemDetailTest extends BaseTest{
    @BeforeMethod(alwaysRun = true)


        public void setUp(){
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

            Logs.info("Haciendo click en la primera imagen para ir al detalle");
            driver.findElements(AppiumBy.androidUIAutomator("description(\"test-Item\").childSelector(className(\"android.widget.ImageView\"))"))
                    .get(0).click();

        Logs.info("Esperando que cargue el detalle del producto");
       wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.androidUIAutomator("text(\"BACK TO PRODUCTS\")")));
    }

    @Test (groups = {regression, smoke})
            public void verificarPaginaTest(){


            Logs.info("Verificando el detalle del producto");
            final var botonBackProducts = driver.findElement(AppiumBy.androidUIAutomator("text(\"BACK TO PRODUCTS\")"));
            final var imagenItem = driver.findElement(AppiumBy.androidUIAutomator("description(\"test-Image Container\").childSelector(className(\"android.widget.ImageView\"))"));

            final var listaDescripcion = driver.findElements(AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"test-Description\"]/android.widget.TextView"));
        // sleep(500);
            final var titulo = listaDescripcion.get(0);

            final var descripcion = listaDescripcion.get(1);

            final var precio = driver.findElement(AppiumBy.accessibilityId("test-Price"));

            softAssert.assertTrue(botonBackProducts.isDisplayed());
            softAssert.assertTrue(botonBackProducts.isEnabled());
            softAssert.assertTrue(imagenItem.isDisplayed());
            softAssert.assertTrue(titulo.isDisplayed());
            softAssert.assertTrue(descripcion.isDisplayed());
            softAssert.assertTrue(precio.isDisplayed());
            softAssert.assertAll();

            Logs.info("Haciendo scroll hacia arriba para ver el boton del carrito");
            final var canvas = driver.findElement(AppiumBy.androidUIAutomator("className(\"android.widget.ScrollView\")"));
        Gestures.swipeVertical(50,70,30, canvas);
        final var botonCarrito = driver.findElement(AppiumBy.accessibilityId("test-ADD TO CART"));
        softAssert.assertTrue(botonCarrito.isDisplayed());
        softAssert.assertTrue(botonCarrito.isEnabled());
        softAssert.assertAll();
}
    @Test (groups = {regression, smoke})
    public void clickBackProductsTest(){
        Logs.info("Clickeando en el boton back to products");
  driver.findElement(AppiumBy.androidUIAutomator("text(\"BACK TO PRODUCTS\")")).click();

        Logs.info("Esperando que la pagina de shooping cargue");
        final var wait =  new WebDriverWait(driver, Duration.ofSeconds(3));
        final var titulo = wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("test-PRODUCTS")));
    Logs.info("Verificando que se regreso a la pagina shooping");

    Assert.assertTrue(titulo.isDisplayed());

}
    @Test (groups = {regression})
    public void presionarBotonAtrasTest(){
        Logs.info("presionar el boton back to products");
        driver.findElement(AppiumBy.androidUIAutomator("text(\"BACK TO PRODUCTS\")")).click();
        Logs.info("Esperando que la pagina de shooping cargue");
        final var wait =  new WebDriverWait(driver, Duration.ofSeconds(3));
        final var titulo = wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("test-PRODUCTS")));
        Logs.info("Verificando que se regreso a la pagina shooping");

        Assert.assertTrue(titulo.isDisplayed());

        Logs.info("Verificando que se regreso a la pagina shooping");
        Assert.assertTrue(driver.findElement(AppiumBy.androidUIAutomator("text(\"PRODUCTS\")")).isDisplayed());
    }

}
