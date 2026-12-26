import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;
class Problem1Test {
    @Test void rolesAndFields() {
        assertEquals("Doctor", new Doctor("d1","Who").role());
        assertEquals("Nurse", new Nurse("n1","Joy").role());
        Person p = new Patient("p1","Pat");
        assertEquals("Patient", p.role());
        assertEquals("p1", p.id());
        assertEquals("Pat", p.name());
    }
    @Test void findAfterAdd() {
        Hospital h = new Hospital();
        Person d = new Doctor("d1","Who");
        h.add(d);
        assertSame(d, h.find("d1").get());
        assertFalse(h.find("zzz").isPresent());
        assertFalse(h.find(null).isPresent());
    }
    @Test void duplicateIdRejectedAndOriginalKept() {
        Hospital h = new Hospital();
        Person d = new Doctor("x","A");
        h.add(d);
        assertThrows(IllegalArgumentException.class, () -> h.add(new Nurse("x","B")));
        assertSame(d, h.find("x").get());
    }
    @Test void invalidConstruction() {
        assertThrows(IllegalArgumentException.class, () -> new Doctor(null,"A"));
        assertThrows(IllegalArgumentException.class, () -> new Nurse("  ","A"));
        assertThrows(IllegalArgumentException.class, () -> new Patient("1",""));
        assertThrows(IllegalArgumentException.class, () -> new Patient("1",null));
    }
    @Test void nullAddFails() {
        assertThrows(NullPointerException.class, () -> new Hospital().add(null));
    }
}
