// Problem6Reference.java (Java 17)
import java.time.*;
import java.util.*;
record Booking(String roomId,LocalDate from,LocalDate to) {
    Booking {
        if(roomId==null||roomId.isBlank()||from==null||to==null||!from.isBefore(to))throw new IllegalArgumentException();
    }
    boolean overlaps(Booking b) {
        return roomId.equals(b.roomId)&&from.isBefore(b.to)&&b.from.isBefore(to);
    }
}
class Hotel  {
    private final List<Booking> bookings=new ArrayList<>();
    void book(Booking b) {
        if(bookings.stream().anyMatch(b::overlaps))throw new IllegalStateException("room unavailable");
        bookings.add(b);
    }
}