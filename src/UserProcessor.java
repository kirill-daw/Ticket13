import java.util.*;
import java.util.stream.Collectors;

public class UserProcessor {
    public static List<User> processUser(Collection<User> users) {
        if (users == null || users.isEmpty()) {
            return Collections.emptyList();
        }

        return users
                .stream()
                .filter(Objects::nonNull)
                .distinct()
                .sorted(Comparator.comparingInt(User::getAge)
                        .reversed().
                        thenComparing(User::getName))
                .limit(5)
                .collect(Collectors.toList());
    }
}
