public class LoginTest extends BaseTest{

    public void testLoginSuccess() {
//        LUU Y: VI CHUA APPLY SELENIUM
//        GOI HAM KHOI TAO CUA CLASS CHA
        LoginTest loginTest = new LoginTest();

        LoginPage loginPage = new LoginPage();
        loginPage.goToPage();
        loginPage.login("admin", "admin123");
//        screenshot la ham cua class cha
        screenshot("login success");
        System.out.println(loginPage.checkLoginSuccess());

        loginTest.tearDown();
    }
}
