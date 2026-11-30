package Creational.Builder;

public class Main {
    public static void main(String[] args) {
        User user = new User.Builder(1, "Joe")
                            .age(10).isAdmin(true)
                            .country("Hungary")
                            .build();
        System.out.println(user.getName());
        System.out.println(user.getGender());
        System.out.println(user.getCountry());
    }
}