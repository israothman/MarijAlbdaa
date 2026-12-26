import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import java.math.*;
import java.util.function.*;
class Problem21Test {
    record Doc(String id, String body) implements Identified { }
    @Test void saveThenFind() {
        FileRepository<Doc> r = new FileRepository<>();
        Doc d = new Doc("a", "x");
        r.save(d);
        assertSame(d, r.find("a").get());
    }
    @Test void findMissingIsEmpty() {
        FileRepository<Doc> r = new FileRepository<>();
        assertFalse(r.find("zz").isPresent());
        assertFalse(r.find(null).isPresent());
    }
    @Test void saveOverwritesSameId() {
        FileRepository<Doc> r = new FileRepository<>();
        r.save(new Doc("a", "old"));
        r.save(new Doc("a", "new"));
        assertEquals("new", r.find("a").get().body());
    }
    @Test void deleteRemovesOnce() {
        FileRepository<Doc> r = new FileRepository<>();
        r.save(new Doc("a", "x"));
        assertTrue(r.delete("a"));
        assertFalse(r.delete("a"));
        assertFalse(r.find("a").isPresent());
    }
    @Test void saveNullThrows() {
        FileRepository<Doc> r = new FileRepository<>();
        assertThrows(NullPointerException.class, () -> r.save(null));
    }
}
