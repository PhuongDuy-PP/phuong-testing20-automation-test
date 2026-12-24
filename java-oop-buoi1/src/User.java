public class User {
//    liet ke cac thuoc tinh - biến
    int id;
    String fullName;
    String email;
    String password;

//    method - hàm
//    mặc định hàm đang ở chế độ private (nội bộ)
//    muốn nơi khác dùng => public (công khai)
    public void xuatThongTin() {
        System.out.println("ID: " + id);
        System.out.println("Full name: " + fullName);
        System.out.println("Email: " + email);
        System.out.println("Password: " + password);
    }
}
