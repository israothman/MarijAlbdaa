// Problem41Wildcards.java (Java 17)
import java.util.*;
class Employee {
}
class Manager extends Employee {
}
class Developer extends Employee {
}
class Transfer {
    static <T> void move(List<? extends T> src,List<? super T> dst) {
        dst.addAll(src);
    }
}