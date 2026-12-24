//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        tao đối tượng User -> object
        User user1 = new User();
        user1.email = "abc@gmail.com";
        user1.id = 1;
        user1.fullName = "Nguyen Van A";
        user1.password = "123";
        System.out.println(user1.email);
        System.out.println(user1.id);
        System.out.println("xuất thông tin");
        user1.xuatThongTin();

//        gia lap class chuyen de test
        LoginPage loginPage = new LoginPage();
        loginPage.goToPage();
        loginPage.login("admin", "123456");
        System.out.println(loginPage.checkLoginSuccess());

        RegisterPage registerPage = new RegisterPage();
        registerPage.goToPage();
        registerPage.register("admin", "123456", "123456", "admin@gmail.com", "Admin");
        System.out.println(registerPage.checkRegisterSuccess());

        System.out.println("===============");
        LoginTest loginTest = new LoginTest();
        loginTest.testLoginSuccess();
    }
}