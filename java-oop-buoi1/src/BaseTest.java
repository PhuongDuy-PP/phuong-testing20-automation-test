public class BaseTest {
//    thuôc tính chung
    String browser;
    String browserWait;

    public BaseTest() {
        System.out.println("setup moi truong test");
        System.out.println("Setup browser");
        System.out.println("Setup browserWait");
        System.out.println("Setup driver");
        System.out.println("kich thuoc man hinh");
        browser = "chrome";
        browserWait = "60";
    }

    public void highlight(String element) {
        System.out.println("highlight: " + element);
    }

//    chup man hinh qua moi step
    public void screenshot(String name) {
        System.out.println("screenshot: " + name);
    }

//    sau khi chay xong test case thi phai clear moi truong
    public void tearDown() {
        System.out.println("tearDown");
    }
}
