import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<User> testUsers = Arrays.asList(
                new User("Vanya", 34),
                new User("Tanya", 42),
                new User("Andrey", 60),
                new User("Oleg", 30),
                new User("Viktorya", 53),
                new User("Polina", 24)
        );

        System.out.println("Тестирование метода processUser");
        List<User> result = UserProcessor.processUser(testUsers);
        result.forEach(System.out::println);
    }
}