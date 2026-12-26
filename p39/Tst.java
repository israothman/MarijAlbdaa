import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import java.math.*;
import java.util.function.*;
class Problem39Test {
    @Test void addsUser() {
        List<User> l = new ArrayList<>();
        User u = new User("1");
        UserRegistrar.add(l, u);
        assertEquals(1, l.size());
        assertSame(u, l.get(0));
    }
    @Test void addsToObjectList() {
        List<Object> l = new ArrayList<>(List.of("x"));
        UserRegistrar.add(l, new User("2"));
        assertEquals(2, l.size());
    }
    @Test void nullUserThrowsAndListUnchanged() {
        List<User> l = new ArrayList<>();
        assertThrows(NullPointerException.class, () -> UserRegistrar.add(l, null));
        assertTrue(l.isEmpty());
    }
    @Test void nullDestThrows() {
        assertThrows(NullPointerException.class, () -> UserRegistrar.add(null, new User("1")));
    }
    @Test void sameUserAddedTwiceKeepsDuplicates() {
        List<User> l = new ArrayList<>();
        User u = new User("1");
        UserRegistrar.add(l, u); UserRegistrar.add(l, u);
        assertEquals(2, l.size());
    }
}
