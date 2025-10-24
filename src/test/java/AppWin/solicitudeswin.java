package AppWin;

import Pages.LoginPageWin;
import Pages.Solicitudes;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utilities.BaseTest;

public class solicitudeswin extends BaseTest {


    private final LoginPageWin loginPageWin = new LoginPageWin();
    private final Solicitudes solicitudes = new Solicitudes();

    @BeforeMethod
    public void setUp(){
        solicitudes.waitPageToLoad();
        solicitudes.fillText("47620464");
    }

    @Test(groups = {regression, smoke})
    public void verifyUITest(){
        solicitudes.verifyPage();

    }

    @Test(groups = {regression, smoke})
    public void ValidarSolicitudes() throws InterruptedException{
        solicitudes.CodigoApp("123456");
        solicitudes.pagodoble("904088906","BANCO BCP","160224","S12345678999");
        solicitudes.reubicacionRouter("921001266","Solicito la reubicacion");
        solicitudes.traslado("921001266","Av. Mercenario Danny 1456","Cerca al hospital de danny");
        solicitudes.SolicitudContrato("921001266","Solicito el cambio de contrato");
        solicitudes.fonowin("921001266","Solicito el cambio de numero");
        solicitudes.cambiodeplan("921001266","Solicito el cambio de plam a uno gamer");
        solicitudes.CambiodeTitularidadNatural("910616530","Daniel Espiritu Luna","48413557","danny.ing.systems@gmail.com","921001266");
        solicitudes.CambiodeTitularidadJuridica("921001266","Win Peru","20104050805","Daniel Espiritu Luna","48413557","Espiritu1602@gmail.com",
                "904088906");

    }


}




