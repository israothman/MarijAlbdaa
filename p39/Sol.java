// Problem39Wildcards.java (Java 17)
import java.util.*;
class User {
    final String id;
    User(String i) {
        id=i;
    }
}
class UserRegistrar {
    static void add(List<? super User> dest,User u) {
        dest.add(Objects.requireNonNull(u));
    }
}