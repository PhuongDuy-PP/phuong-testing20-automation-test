public class LoginPage {
//    thuộc tính: thẻ trên login page: inputUsername
//    inputPassword, loginBtn,...
    String inputUsername;
    String inputPassword;
    String loginBtn;

//    ham khoi tao doi tuong
//    gan gia tri cho casc thuoc tinh
//    chuc nang (automation test)
//    - thiet lap cai dat moi truong de chay test case
//      + browser nao
//      + kich thuoc man hinh
//      + device nao (desktop, android, iOS,...)
//      + chay ngam (CI pipeline) hay muon tao browser chay test
//    ham khoi tao khong tham so
    public LoginPage() {
        System.out.println("setup moi truong test");
    }

//    ham khoi tao co tham so
    public LoginPage(String username, String password) {
        System.out.println("setup moi truong test");
        inputUsername = username;
        inputPassword = password;
    }

    public void goToPage() {
        System.out.println("Go to login page");
    }

//   tao tham so username, password de LoginTest truyen thong tin vao
    public void login(String username, String password) {
        System.out.println("Fill username: " + username);
        inputUsername = username;

        System.out.println("Fill password: " + password);
        inputPassword = password;

        System.out.println("Click loginBtn");
    }

//    ham de kiem tra ket qua thuc te (actual) va ket qua mong doi (expected)
//    ket qua tra ve => boolean
    public boolean checkLoginSuccess() {
        System.out.println("Check login success");
        return true;
    }
}
