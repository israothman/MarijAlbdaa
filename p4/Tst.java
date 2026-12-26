import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
class Problem4Test {
    @Test void permissionsPerRole() {
        assertEquals("LEARN", new Student("s","S").permissions());
        assertEquals("TEACH", new Instructor("i","I").permissions());
        assertEquals("ADMIN", new Administrator("a","A").permissions());
    }
    @Test void registerAndGet() {
        LearningPlatformManager m = new LearningPlatformManager();
        User u = new Student("s1","Sam");
        m.register(u);
        assertSame(u, m.get("s1").get());
        assertFalse(m.get("nope").isPresent());
        assertEquals("Sam", m.get("s1").get().name);
    }
    @Test void duplicateRegistrationKeepsFirst() {
        LearningPlatformManager m = new LearningPlatformManager();
        User u = new Student("x","A");
        m.register(u);
        assertThrows(IllegalArgumentException.class, () -> m.register(new Administrator("x","B")));
        assertEquals("LEARN", m.get("x").get().permissions());
    }
    @Test void invalidUsers() {
        assertThrows(IllegalArgumentException.class, () -> new Student(null,"A"));
        assertThrows(IllegalArgumentException.class, () -> new Instructor("1"," "));
        assertThrows(IllegalArgumentException.class, () -> new Administrator("", "A"));
        assertThrows(IllegalArgumentException.class, () -> new Student("1", null));
    }
    @Test void nullRegister() {
        assertThrows(NullPointerException.class, () -> new LearningPlatformManager().register(null));
    }
}
