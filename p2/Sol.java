// Problem2Reference.java (Java 17)
import java.math.*;
import java.util.*;
abstract class Employee  {
    final String id;
    Employee(String id) {
        if(id==null||id.isBlank())throw new IllegalArgumentException();
        this.id=id;
    }
    abstract BigDecimal calculateSalary();
}
class FullTimeEmployee extends Employee  {
    private final BigDecimal monthly;
    FullTimeEmployee(String id,BigDecimal m) {
        super(id);
        if(m.signum()<0)throw new IllegalArgumentException();
        monthly=m;
    }
    BigDecimal calculateSalary() {
        return monthly;
    }
}
class PartTimeEmployee extends Employee  {
    private final BigDecimal rate;
    private final int hours;
    PartTimeEmployee(String id,BigDecimal r,int h) {
        super(id);
        if(r.signum()<0||h<0)throw new IllegalArgumentException();
        rate=r;
        hours=h;
    }
    BigDecimal calculateSalary() {
        return rate.multiply(BigDecimal.valueOf(hours));
    }
}
class EmployeeManager  {
    private final List<Employee> staff=new ArrayList<>();
    void add(Employee e) {
        staff.add(Objects.requireNonNull(e));
    }
    BigDecimal total() {
        return staff.stream().map(Employee::calculateSalary).reduce(BigDecimal.ZERO,BigDecimal::add);
    }
}