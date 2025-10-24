package Pages;

import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import utilities.BasePage;
import utilities.Logs;

public class PageReporteria extends BasePage {

    private final By Recibo = AppiumBy.xpath("//android.view.View[@content-desc=\"Pagar\n" +
            "Recibos\"]/android.widget.ImageView");

    private final By Datos = AppiumBy.xpath("//android.widget.ImageView[@content-desc=\"Mi cuenta\"]");


    @Override
    @Step("Esperando que la pagina de shooping cargue")
    public void waitPageToLoad(){
        waitPage(Recibo, this.getClass().getSimpleName());

    }

    @Override
    @Step("Verificando la pagina de Shooping")

    public void verifyPage(){
        Logs.info("Verificar recibos");
        find(Datos).click();

    }


    @Step("Verificando el plan gamer")

    public void verifyPlanGamer(){
        Logs.info("Verificar el plan gamer");
        find(Datos).click();

    }

}
