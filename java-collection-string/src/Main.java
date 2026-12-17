import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<Integer> arr = List.of(4, 1, 5, 8, 3);

//        đếm số phần tử
        System.out.println(arr.size());
//        muốn lấy phần tử
        System.out.println(arr.get(0));
//        kiểm tra xem phần tử có nam trong arr khong
        System.out.println(arr.contains(5));
//        lay 1 nhom cac phan tu trong arr
        System.out.println(arr.subList(1, 3));

//        them, xoa, sua, hien thi
//        => ArrayList vi List.of khong the sua gia tri cua array
        List<Integer> list = new ArrayList<>();
        list.add(5); // them phan tu vao cuoi array
        list.add(6);
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        System.out.println(list);

//        xoa
        list.remove(0); // xoa phan tu dau tien cua mang
        System.out.println(list);
//        vi so 2 ko phai la Object nen phai convert ve Object (Integer)
        list.remove(Integer.valueOf(2));
        System.out.println(list);

//        xoa theo dieu kien cho truoc
//        x -> x % 2 == 0 => lambda function
        list.removeIf(x -> x % 2 == 0);
        System.out.println(list);

//        sua
//        tham so 1: index cua phan tu muon sua
//        tham so 2: gia tri (value) moi
        list.set(0, 4);
        System.out.println(list);

//        sort, tim kiem
        Collections.sort(list); // default sap xep tang dan
        System.out.println(list);

        Collections.sort(list, Collections.reverseOrder()); // sort giam dan
        System.out.println(list);
//        * LUU Y: dung Collections.sort se lam thay doi thu tu phan tu của mảng
//        MUỐN GIƯ LẠI arr goc => stream
        List<Integer> copyArr = list.stream().sorted().toList();
        System.out.println("Mang goc: " + list);
        System.out.println("Mang sau khi sort: " + copyArr);

//        Xu ly chuoi
//        String => KHONG THE SUA DU LIEU
//        StringBuilder => SUA DU LIEU

        StringBuilder sb = new StringBuilder("Hello World");
        System.out.println(sb.length()); // dem ky tu
        System.out.println(sb.charAt(0)); // lay ky tu thu i trong chuoi
//        cat chuoi
//        1. lay chuoi tu vi tri thu 0 -> 4 (5 ky tu)
//        tham so 1: index bat dau lay ky tu
//        tham so 2: lay bao nhieu ky tu
        System.out.println(sb.substring(0, 5));
//        LUU Y: neu ko truyen tham so 2 => lay tu index thu i va lay het
        System.out.println(sb.substring(6));

//        in hoa, in thuong => convert String
        String str = sb.toString();
        System.out.println(str.toUpperCase());
        System.out.println(str.toLowerCase());

//        so sanh chuoi => dung equals (phan biet hoa, thuong)
//        hoac equalsIgnoreCase (khong biet hoa, thuong)
        System.out.println(str.equalsIgnoreCase("hello world"));
        System.out.println(str.equals("hello world"));
//        * trong automation test dung kha nhieu
//        dung trong truong hop la test nhieu data

//        BTVN
//        bài 1: xóa nguyên âm của 1 chuỗi
//        input: String
//        output: String
//        process: dùng vòng lặp để duyệt từng ký tự trong chuỗi
//          nếu ký tự đang xét nằm trong bộ nguyên âm (u,e,o,a,i)
//          => xóa
//          nguoc lai => bo qua
//         dùng StringBuilder để xóa, sửa chuỗi
        System.out.println("Bai 1: Xoa nguyen am");
        String str1 = "    Hello  World    ";
        System.out.println(xoaNguyenAm(str1));

//        bai 4: dem so tu cua 1 chuoi
//        VD: Xin chao cac ban => 4
//        B1: clean chuoi:
//        xoa space o 2 dau cua chuoi => trim()
//        xoa space thua giua 2 tu =>\\s+
//        split() de tach tu 1 chuoi => 1 mang cac chuoi
//        Xin chao cac ban => ["xin", "chao", "cac", "ban"]
//        size() hoac length de dem so phan tu
//        input: String
//        output: int
        System.out.println("Bai 4: dem so tu cua 1 chuoi");
        System.out.println(demSoTu(str1));
        String str2 = "        ";
        System.out.println(demSoTu(str2));

//        bai 5: in hoa chữ cái đầu tiên của mỗi từ
        String str3 = "xin chao cac ban";
        System.out.println("Bai 5");
        System.out.println(bai5(str3));

//        bai 7: kiem tra chuoi doi xung
//        input: String
//        output: boolean
//        process:
//        int trai = 0; int phai = s.length - 1
//          DK dung khi trai va phai chua dung nhau: trai < phai
//        while (trai < phai)
        System.out.println("Bai 7: kiem tra chuoi doi xung");
        String str4 = "madam";
        System.out.println(doiXung(str4));
        String str5 = "hello";
        System.out.println(doiXung(str5));
    }

    public static boolean doiXung(String str) {
        int trai = 0;
        int phai = str.length() - 1;
        while (trai < phai) {
            if (str.charAt(trai) != str.charAt(phai)) return false;
            trai++;
            phai--;
        }
        return true;
    }

    public static String bai5(String str) {
        if (str.isBlank()) return "";
        StringBuilder sb = new StringBuilder();
        String[] arrStr = str.trim().split("\\s+");
//        để duyệt từng từ trong mảng => for cải tiến
        for (String s: arrStr) {
//            lay ky tu dau tien cua moi tu va in hoa
//            char => Character
            Character c = Character.toUpperCase(s.charAt(0));
            sb.append(c).append(" ");
        }
        return sb.toString();
    }

    public static int demSoTu(String str) {
//        dung split de tach tu 1 chuoi => 1 mang cac chuoi
        if (str.isBlank()) return 0;
        String[] arr = str.trim().split("\\s+");
        return arr.length;
    }

    public static String xoaNguyenAm(String str) {
        StringBuilder sb = new StringBuilder();
        String NGUYEN_AM = "aeiouAEIOU";
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
//            -1 nghia la ko tim thay
            if(NGUYEN_AM.indexOf(c) == -1) {
                sb.append(c);
            }
        }
        return sb.toString(); // ep ve dang String
    }
}