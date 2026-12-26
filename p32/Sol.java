// Problem32Wildcards.java (Java 17)
import java.util.*;
class EmployeeBase {
}
class Manager extends EmployeeBase {
}
class ManagerTools {
    static void add(List<? super Manager> target,List<Manager> source) {
        target.addAll(source);
    }
}