import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
class Problem10Test {
    @Test void borrowAndReturnCycle() {
        Library l = new Library();
        l.add(new Book("b1", "Dune"));
        l.borrow("b1");
        l.giveBack("b1");
        l.borrow("b1");
    }
    @Test void doubleBorrowRejected() {
        Library l = new Library();
        l.add(new Book("b1", "Dune"));
        l.borrow("b1");
        assertThrows(IllegalStateException.class, () -> l.borrow("b1"));
    }
    @Test void unknownItem() {
        Library l = new Library();
        assertThrows(IllegalStateException.class, () -> l.borrow("x"));
        assertThrows(IllegalStateException.class, () -> l.giveBack("x"));
    }
    @Test void returnWithoutBorrowOrTwice() {
        Library l = new Library();
        l.add(new Book("b1", "Dune"));
        assertThrows(IllegalStateException.class, () -> l.giveBack("b1"));
        l.borrow("b1");
        l.giveBack("b1");
        assertThrows(IllegalStateException.class, () -> l.giveBack("b1"));
    }
    @Test void duplicateAndInvalid() {
        Library l = new Library();
        l.add(new Book("b1", "A"));
        assertThrows(IllegalArgumentException.class, () -> l.add(new Book("b1", "B")));
        assertThrows(IllegalArgumentException.class, () -> new Book(null, "t"));
        assertThrows(IllegalArgumentException.class, () -> new Book("i", " "));
        assertEquals("A", new Book("i", "A").title);
    }
}
