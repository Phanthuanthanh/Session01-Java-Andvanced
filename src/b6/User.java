package b6;

public class User {

    private String name;
    private int age;

    public User(String name, int age) throws InvalidAgeException {
        this.name = name;
        setAge(age);
    }

    public void setAge(int age) throws InvalidAgeException {

        if (age < 0 || age > 120) {
            throw new InvalidAgeException("Tuổi không hợp lệ cho hệ thống đăng ký");
        }

        this.age = age;
    }

    public void printUserInfo() {

        if (name != null) {
            System.out.println("Tên người dùng: " + name);
        } else {
            System.out.println("Tên người dùng chưa được thiết lập");
        }

        System.out.println("Tuổi: " + age);
    }

}