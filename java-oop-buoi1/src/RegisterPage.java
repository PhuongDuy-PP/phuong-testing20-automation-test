public class RegisterPage {
    String taiKhoanInput; //  By trong Selenium - dia chi the tren page
    String passInput;
    String passAgainInput;
    String emailInput;
    String hotenInput;
    String registerBtn;

    public void goToPage() {
        System.out.println("Go to register page");
    }

    public void register(String taiKhoan, String pass, String passAgain, String email, String hoTen) {
        System.out.println("Fill taiKhoan: " + taiKhoan);
        taiKhoanInput = taiKhoan;

        System.out.println("Fill password: " + pass);
        passInput = pass;

        System.out.println("Fill passAgain: " + passAgain);
        passAgainInput = passAgain;

        System.out.println("Fill email: " + email);
        emailInput = email;

        System.out.println("Fill fullName: " + hoTen);
        hotenInput = hoTen;

        System.out.println("Click registerBtn");
    }

    public boolean checkRegisterSuccess() {
        System.out.println("Check register success");
        return true;
    }
}
