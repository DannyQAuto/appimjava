package Automation;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import utilities.BaseTest;
import utilities.Logs;

import java.time.Duration;

public class DeepLinkTest extends BaseTest{

@Test (groups = {regression})
    public void completarComprobarDeepLinkTest(){
        final var deepLink = "swaglabs://complete";

        Logs.info("Navegando a la pagina de compra completada usando el deepLink", deepLink);
        driver.get(deepLink);

        Logs.info("Esperando que cargue la pagina de compra completada");
        final var wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        final var botonBackHome = wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("test-BACK HOME")));
        Logs.info("Clicleando en el boton back home");
        driver.findElement(AppiumBy.accessibilityId("test-BACK HOME")).click();
Logs.info("Clickeando en el boton back home");
botonBackHome.click();
    Logs.info("Esperando que cargue la pagina de shopping");
    final var titulo = wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.androidUIAutomator("text(\"PRODUCTS\")")));

        Logs.info("Verificando que se regreseo a la pagina de shooping");
    Assert.assertTrue(titulo.isDisplayed());

}
    @Test (groups = {regression, smoke})
    public void ItemDetalleDeepLinkTest(){
        final var deepLink = "swaglabs://swag-item/4";

        Logs.info("Navegando a la pagina del detalle del item usando el deeplink %s", deepLink);
        driver.get(deepLink);


        Logs.info("Esperando que cargue la pagina del detalle del item cargue");
        final var wait = new WebDriverWait(driver, Duration.ofSeconds(3));
      wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("test-BACK TO PRODUCTS")));


        Logs.info("Verificando que el item sea sauce labsonesie");
        final var listaDescripcion = driver.findElements(AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"test-Description\"]/android.widget.TextView"));
        // sleep(500);
        final var titulo = listaDescripcion.get(0);

        Assert.assertEquals(titulo.getText(),"Sauce Labs Onesie");

}
}
