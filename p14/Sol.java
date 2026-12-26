// Problem14Reference.java (Java 17)
import java.time.*;
abstract class Subscription  {
    final LocalDate start;
    Subscription(LocalDate s) {
        if(s==null)throw new IllegalArgumentException();
        start=s;
    }
    abstract LocalDate endDate();
    boolean activeOn(LocalDate date) {
        return !date.isBefore(start)&&!date.isAfter(endDate());
    }
}
class MonthlySubscription extends Subscription  {
    MonthlySubscription(LocalDate s) {
        super(s);
    }
    LocalDate endDate() {
        return start.plusMonths(1).minusDays(1);
    }
}
class AnnualSubscription extends Subscription  {
    AnnualSubscription(LocalDate s) {
        super(s);
    }
    LocalDate endDate() {
        return start.plusYears(1).minusDays(1);
    }
}