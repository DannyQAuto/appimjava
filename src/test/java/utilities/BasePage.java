package utilities;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.List;

public abstract class BasePage {
    private final static int dafultTimeout = 5;
    protected final SoftAssert softAssert;
    private final int timeOut;

    public BasePage(int timeOut){
        softAssert = new SoftAssert();
        this.timeOut = timeOut;
    }
    public BasePage(){
        this(dafultTimeout); //llamo al constructor de arriba con el default timeOut
    }
    protected AndroidDriver getDriver(){
        return new DriverProvider().get();
    }
    protected WebElement waitForDisplayed(By locator, int time){
        final var wait = new WebDriverWait(getDriver(), Duration.ofSeconds(time));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitForDisplayed(By locator){
       return waitForDisplayed(locator, dafultTimeout);
    }

    protected void waitPage(By locator, String pageName){
        Logs.info("Esperando que la pagina %s cargue", pageName);
        waitForDisplayed(locator,timeOut);
        Logs.info("%s ha cargado satisfactoriamente", pageName);
    }
    protected WebElement find(By locator){
        return getDriver().findElement(locator);
    }
    protected List<WebElement> findAll(By locator){
        return getDriver().findElements(locator);
    }
    public void PressBack() {
            Logs.info("Presionando atras en el dispositivo movil");
            getDriver().pressKey(new KeyEvent(AndroidKey.BACK));
    }

    protected void Sleep(int timeMs){
        try {
            Thread.sleep(timeMs);
        } catch (InterruptedException interruptedException){
            Logs.error("InterruptedException: %s", interruptedException);
        }
    }


    public abstract void waitPageToLoad(); //esperando que cargue la pagina
    public abstract void verifyPage();//verificar a ui de la pagina


}
