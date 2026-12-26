import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import java.math.*;

class Problem48Test {
    @Test void addAndFindCaseInsensitive() {
        ContactBook b = new ContactBook(); Contact c = new Contact("Alice", "111");
        assertTrue(b.add(c));
        assertEquals(Optional.of(c), b.find("  ALICE "));
    }
    @Test void duplicateNameNotReplaced() {
        ContactBook b = new ContactBook();
        b.add(new Contact("Bob", "1"));
        assertFalse(b.add(new Contact("bob", "2")));
        assertEquals("1", b.find("Bob").get().phone());
    }
    @Test void prefixSortedAndCaseInsensitive() {
        ContactBook b = new ContactBook();
        b.add(new Contact("Carl", "3")); b.add(new Contact("Cara", "2")); b.add(new Contact("Dan", "4"));
        List<Contact> r = b.prefix("CA");
        assertEquals(2, r.size());
        assertEquals("Cara", r.get(0).name());
        assertEquals("Carl", r.get(1).name());
    }
    @Test void missingAndEmptyResults() {
        ContactBook b = new ContactBook();
        assertTrue(b.find("x").isEmpty());
        assertTrue(b.prefix("z").isEmpty());
    }
    @Test void invalidInputThrows() {
        ContactBook b = new ContactBook();
        assertThrows(IllegalArgumentException.class, () -> new Contact("", "1"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("a", null));
        assertThrows(IllegalArgumentException.class, () -> b.find(null));
        assertThrows(IllegalArgumentException.class, () -> b.prefix(" "));
        assertThrows(NullPointerException.class, () -> b.add(null));
    }
}
