// Problem33Wildcards.java (Java 17)
import java.util.*;
class Student {
    final String name;
    Student(String n) {
        name=n;
    }
}
class HonorsStudent extends Student {
    HonorsStudent(String n) {
        super(n);
    }
}
class StudentReader {
    static List<String> names(List<? extends Student> xs) {
        return xs.stream().map(s->s.name).toList();
    }
}