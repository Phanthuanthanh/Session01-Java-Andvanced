package b5;

public class Main {

    public static void main(String[] args) {

        User user = new User();

        try {
            user.setAge(-5);
        } catch (InvalidAgeException e) {
            e.printStackTrace();
        }

        System.out.println("Chương trình vẫn tiếp tục");
    }

}
