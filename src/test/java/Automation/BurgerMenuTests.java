package Automation;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utilities.BaseTest;
import utilities.Logs;

import java.time.Duration;

public class BurgerMenuTests extends BaseTest {
    @BeforeMethod(alwaysRun = true)
    public void setUp() {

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


        Logs.info("Abriendo el burger menu ");
        driver.findElement(AppiumBy.accessibilityId("test-Menu")).click();

        Logs.info("Esperando que el burger menu aparezca");
       wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("test-LOGOUT")));
    }
    @Test (groups = {regression, smoke})
    public void logoutTest(){
        Logs.info("Clicleando en el boton de logout");
        driver.findElement(AppiumBy.accessibilityId("test-LOGOUT")).click();

        Logs.info("Esperamos que cargue la pagina de shopping");
        final var wait  = new WebDriverWait(driver, Duration.ofSeconds(5));

        final var userName =  wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("test-Username")));

        Logs.info("Verificamos que se llego la pagina de login");
        Assert.assertTrue(userName.isDisplayed());
    }
        @Test (groups = {regression})
        public void botonXTest() {
        Logs.info("Clickeando el boton X");
        driver.findElement(AppiumBy.accessibilityId("test-Close")).click();

            Logs.info("Esperamos que la pagina de shopping cargue");
            final var wait  = new WebDriverWait(driver, Duration.ofSeconds(5));
           final var titulo = wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.androidUIAutomator("text(\"PRODUCTS\")")));

            Logs.info("Esperamos que cargue la pagina de shopping");
            Assert.assertTrue(titulo.isDisplayed());
        }

    }

