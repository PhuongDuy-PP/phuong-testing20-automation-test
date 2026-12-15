import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        vòng lặp
//        for (khuyen dung cho automation test), while, do...while
//        b1: dieu kien bat dau vong lap
//        b2: tim dieu kien ket thuc vong lap (QUAN TRONG)
//        b3: buoc nhay de tien toi dieu kien dung (QUAN TRONG)
//        for(<dieu kien bat dau vong lap>; <dieu kien dung>; <buoc nhay>){
//              // code o day
//        }
//        bai 1: in các số từ 1 -> 50
//        có biến chạy (i) để chạy xuyên suốt vòng lặp
//        b1: dieu kien bat dau vong lap: i = 1
//        b2: dieu kien dung: i <= 50
//        b3: buoc nhay: i = i + 1 => i++
//        for (int i = 1; i <= 50; i++) {}
//        => TẠO FUNCTION CHO BAI 1
        inSo1Den50();

//        bai 2: tinh tong cac so tu 1 den 50
//        b1: i = 1
//        b2: i <= 50
//        b3: i++
//        bien sum de cong don cac so tu 1 -> 50
        tong1Den50();

//        bai 3: tinh tong cac so chan tu 1 -> 100
        tongChan1Den100();

//        bai 4: in bang cuu chuong bat ky (n: 2 -> 9)
//        2 x 1 = 2
//        2 x 2 = 4
//        2 x 3 = 6
//        b1: i = 1
//        b2: i <= 10
//        b3: i++
//        input: n nhap tu ban phim
//        output: in bang cuu chuong -> void
        inBangCuuChuong(7);


//        mảng-array
        int[] arr = {4, 1, 5, 8, 9, 10};
//        bai 1: in cac so trong arr
        for(int i = 0; i < arr.length; i++){
            System.out.println(arr[i]);
        }

        System.out.println("---------------------------");

//        bai 2: in cac so chan trong arr
        for(int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                System.out.println(arr[i]);
            }
        }
        System.out.println("---------------------------");

//        bai 3: tim so lon nhat trong arr
//        lay phan tu dau tien lam so "lon nhat"
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println("So lon nhat trong arr: " + max);

        System.out.println("---------------------------");
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.println(arr[i]);
        }

//        bai 5: sap xep arr theo thu tu tang dan
//        dung thu vien java de ho tro sap xep
//        => Arrays co san cua java
//        => sort()
//        LUU Y: ham sort se thay doi vi tri cac phan tu cua mang
//        KHUYEN: sao chep ra mang moi roi su dung => copyOf
//        sao chep bao nhieu phan tu cua mang cũ
        int[] copyArr = Arrays.copyOf(arr, arr.length);
        Arrays.sort(copyArr);
//        in cac phan tu cua copyArr => toString()
        System.out.println(Arrays.toString(copyArr));

//        load dữ liệu lên từ file csv, excel và lưu vào java
//        hiểu cách lưu trữ đối tượng vào java => object, json
//        đối tượng Users: taiKhoan, matKhau, expected
//        {"admin", "123456", "success"},
//        {"user", "123456", "fail"}
//        => LƯU THEO DẠNG MA TRẬN (MATRIX) => M (số hàng)xN (số cột)
//        String[][]
        String[][] duLieu = {
                {"admin", "123456", "success"},
                {"user", "123456", "fail"}
        };
//        dùng 2 vòng for lồng nhau
//        vòng for 1 => số hàng
//        vòng for 2 => số cột
        for (int hang = 0; hang < duLieu.length; hang++){
            for (int cot = 0; cot < duLieu[hang].length; cot++) {
                System.out.println(duLieu[hang][cot]);
            }
        }

//        ánh xạ automation test - selenium
//        TestNG
//        load dữ liệu => Object[][] của TestNG
    }

//    bai 4: dao nguoc mang
//    4, 1, 5, 8, 9, 10
//    10, 9, 8, 5, 1, 4
//    b1: i = arr.length - 1 (index cuoi cua arr)
//    b2: i >= 0
//    b3: i--

    public static void inBangCuuChuong(int n) {
        if (n < 2 || n > 9) {
            System.out.println("Nhap vao so tu 2 den 9");
            return; // dung ngay tai day vi n khong nam trong 2 -> 9
        }

        for (int i = 1; i <= 10; i++) {
//            cach 1: noi chuoi => hoi phuc tap
//            System.out.println(n + " x " + i + " = " + n * i);

//            cach 2: dung String.format()
//            %d => so nguyen
//            %s => chuoi
//            %f => so thuc
//            %b => boolean
//            %n => xuong dong
//            %c => ky tu (char)
//            flag thuong gap
//            - => can trai => String.format("%-5d|", 42) =>"42     |
//            0 => dem so 0 =>String.format("%05d", 42) => "00042"
            String format = String.format("%d x %d = %d", n, i, n * i);
            System.out.println(format);
        }
    }

    public static void tongChan1Den100() {
        int sum = 0;
        for (int i = 2; i <= 100; i += 2) {
            sum += i;
        }
        System.out.println("Tong cac so chan tu 1 den 100: " + sum);
    }

    public static void tong1Den50() {
        int sum = 0;
        for (int i = 1; i <= 50; i++) {
            sum = sum + i; // sum += i
        }
        System.out.println("Tong cac so tu 1 den 50: " + sum);
    }



    public static void inSo1Den50() {
        System.out.println("In cac so tu 1 den 50:");
        for (int i = 1; i <= 50; i++) {
            System.out.println(i);
        }
    }
}