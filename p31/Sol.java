// Problem31Wildcards.java (Java 17)
import java.math.*;
import java.util.*;
interface Employee {
    BigDecimal salary();
}
class Payroll {
    static BigDecimal total(List<? extends Employee> xs) {
        return xs.stream().map(Employee::salary).reduce(BigDecimal.ZERO,BigDecimal::add);
    }
}