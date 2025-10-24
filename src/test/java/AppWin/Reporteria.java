package AppWin;

import Pages.LoginPageWin;
import Pages.PageReporteria;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utilities.BaseTest;

public class Reporteria extends BaseTest {
    private final LoginPageWin loginPageWin = new LoginPageWin();
    private final PageReporteria Reporteria = new PageReporteria();
    @BeforeMethod
    public void setUp(){
        loginPageWin.waitPageToLoad();
        loginPageWin.fillText("");
        Reporteria.waitPageToLoad();
    }
    @Test(groups = {regression, smoke})
    public void verificarRecibo(){
        Reporteria.verifyPage();

    }

}
