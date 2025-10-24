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

public class LoginTest extends BaseTest{
    @BeforeMethod(alwaysRun = true)
    public void setUp (){
        Logs.info("Esperamos que la aplicacion cargue");
        final var wait  = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("test-Username")));

    }
    @Test (groups = {regression, smoke})
    public void credencialesBloqueadasTest() {
        Logs.info("Escribiendo el username");
        driver.findElement(AppiumBy.accessibilityId("test-Username")).sendKeys("locked_out_user");

        Logs.info("Escribiendo el pasword");
        driver.findElement(AppiumBy.accessibilityId("test-Password")).sendKeys("secret_sauce");

        Logs.info("Haciendo click en el boton de login");
        driver.findElement(AppiumBy.accessibilityId("test-LOGIN")).click();

        Logs.info("Esperamos que salga el mensaje de error");
        final var wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        final var mensajeError = wait.until(
                ExpectedConditions.visibilityOfElementLocated(AppiumBy.androidUIAutomator("description(\"test-Error message\").childSelector(className(\"android.widget.TextView\"))")));



        Logs.info("Verificamos el mensaje de errior");


        softAssert.assertTrue(mensajeError.isDisplayed());
        softAssert.assertEquals(mensajeError.getText(), "Sorry, this user has been locked out.");
        softAssert.assertAll();
    }
    @Test (groups = {regression, smoke})
    public void VerificarPaginaTest(){
        Logs.info("Verificar la pagina de login");
        final var usernameInput = driver.findElement(AppiumBy.accessibilityId("test-Username"));
        final var paswordInput = driver.findElement(AppiumBy.accessibilityId("test-Password"));
        final var botonLogin =driver.findElement(AppiumBy.accessibilityId("test-LOGIN"));


        softAssert.assertTrue(usernameInput.isDisplayed());
        softAssert.assertTrue(paswordInput.isDisplayed());
        softAssert.assertTrue(botonLogin.isDisplayed());
        softAssert.assertTrue(botonLogin.isEnabled());
        softAssert.assertAll();
    }
    @Test(groups = {regression})
    public void tabStandarUserTest(){
    Logs.info("Haciendo tap en el label de standard_user");
        Gestures.tap(driver.findElement(AppiumBy.accessibilityId("test-standard_user")));

        Logs.info("Haciendo tap en el boton de login");
        Gestures.tap(driver.findElement(AppiumBy.accessibilityId("test-LOGIN")));

        Logs.info("Esperamos que cargue la pagina de shooping ");
        final var wait = new WebDriverWait(driver, Duration.ofSeconds(3));

        final var titlle = wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("test-PRODUCTS")));

        Logs.info("Verificando que se llegue a la pagina de shopping");
        Assert.assertTrue(titlle.isDisplayed());
    }
    @Test(groups = {regression})
    public void VerificarLabelCredecialesTest(){
        Logs.info("Haciendo scroll hacia arriba");
        final var mainCanvas = driver.findElement(AppiumBy.id("android:id/content"));
        Gestures.swipeVertical(50,50,20,mainCanvas);

        Logs.info("Verificando los label de credenciales");
        final var standardUserLabel = driver.findElement(AppiumBy.accessibilityId("test-standard_user"));
        final var lockedUserLabel = driver.findElement(AppiumBy.accessibilityId("test-locked_out_user"));
        final var problem_user = driver.findElement(AppiumBy.accessibilityId("test-problem_user"));
        final var secret_sauce = driver.findElement(AppiumBy.androidUIAutomator("text(\"secret_sauce\")"));

        softAssert.assertTrue(standardUserLabel.isDisplayed());
        softAssert.assertTrue(lockedUserLabel.isDisplayed());
        softAssert.assertTrue(problem_user.isDisplayed());
        softAssert.assertTrue(secret_sauce.isDisplayed());
        softAssert.assertAll();
    }
}
