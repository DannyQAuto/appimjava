package AppWin;


import Pages.LoginPageWin;
import Pages.Solicitudes;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utilities.BaseTest;


    public class LoginTest extends BaseTest {
        private final LoginPageWin loginPageWin = new LoginPageWin();
        private final Solicitudes solicitudes = new Solicitudes();

        @BeforeMethod
        public void setUp(){
            loginPageWin.waitPageToLoad();
            loginPageWin.fillText("47620464");
        }
        @Test(groups = {regression, smoke})
        public void blockedCredentialsTest(){
            loginPageWin.fillData("47620464");

        }

        @Test(groups = {regression, smoke})
        public void verifyUITest(){
            loginPageWin.verifyPage();

        }
        @Test(groups = {regression, smoke})
        public void ValidarApp() throws InterruptedException{

                loginPageWin.VerifyRecibo("123456");

                      // loginPageWin.Banner1();
                loginPageWin.MetodoPago();
            loginPageWin.Ayuda();
            loginPageWin.Recibo();
            loginPageWin.Nitro();
          //  loginPageWin.Campana();
            loginPageWin.CerrarSesion();

        }
        @Test(groups = {regression, smoke})
        public void ValidarSolicitudes() throws InterruptedException{

            loginPageWin.VerifyRecibo("123456");

            // loginPageWin.Banner1();
            loginPageWin.MetodoPago();
            loginPageWin.Ayuda();
            loginPageWin.Recibo();
            loginPageWin.Nitro();
            //  loginPageWin.Campana();
            loginPageWin.CerrarSesion();

        }


    }




