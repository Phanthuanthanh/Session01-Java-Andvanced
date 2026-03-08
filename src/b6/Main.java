package b6;
public class Main {

    public static void main(String[] args) {

        try {

            User user = new User("Nguyen Van A", -5);
            user.printUserInfo();

        } catch (InvalidAgeException e) {

            Logger.logError(e.getMessage());
            e.printStackTrace();

        }

        System.out.println("Chương trình vẫn tiếp tục chạy");
    }

}