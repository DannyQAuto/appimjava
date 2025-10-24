package Automation;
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

public class YourCartTests  extends BaseTest{
    @BeforeMethod(alwaysRun = true)
    public void setUp(){
        final var deeplink = "swaglabs://cart/0,1";
        Logs.info("Navegando a la pagina del carrito usando el deeplink: %s",deeplink);
        driver.get(deeplink);

        Logs.info("Esperando que la pagina de your cart sea visible");
            final var wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("test-Item")));
    }
    @Test(groups = {regression})
    public void deleteSwipeTest(){
        Logs.info("Haciendo scroll en el primer elemento para que aparezca e tacho");
        final var listaItems = driver.findElements(AppiumBy.accessibilityId("test-Item"));
        final var canvas = listaItems.get(0);
        Gestures.swipeHorizontal(50,60,20,canvas);

        Logs.info("Haciendo tap en el boton del tacho");
        Gestures.tap(driver.findElement(AppiumBy.accessibilityId("test-Delete")));

        Logs.info("Verificando que haya un item en el carrito");
        final var labelTexto = driver.findElement(AppiumBy.androidUIAutomator("description(\"test-Cart\").childSelector(className(\"android.widget.TextView\"))"));

        Assert.assertEquals(Integer.parseInt(labelTexto.getText()),1);


    }
}
