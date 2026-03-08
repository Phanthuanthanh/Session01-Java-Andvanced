import java.io.IOException;

public class b4 {

    public static void saveToFile() throws IOException {
        System.out.println("Method C: Đang ghi dữ liệu vào file");
        throw new IOException("Lỗi khi ghi file");
    }

    public static void processUserData() throws IOException {
        System.out.println("Method B: Đang xử lý dữ liệu người dùng");
        saveToFile();
    }

    public static void main(String[] args) {

        try {
            System.out.println("Method A (main): Bắt đầu chương trình");
            processUserData();
        } catch (IOException e) {
            System.out.println("Lỗi được bắt tại main");
            System.out.println(e.getMessage());
        }

        System.out.println("Chương trình vẫn tiếp tục");
    }
}