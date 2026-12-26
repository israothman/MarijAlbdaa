// Problem47Collections.java (Java 17)
import java.util.*;
class EnrollmentService {
    private final Map<String,Set<String>> m=new HashMap<>();
    boolean enroll(String c,String s) {
        check(c);
        check(s);
        return m.computeIfAbsent(c,k->new HashSet<>()).add(s);
    }
    int count(String c) {
        check(c);
        return m.getOrDefault(c,Set.of()).size();
    }
    private static void check(String x) {
        if(x==null||x.isBlank())throw new IllegalArgumentException();
    }
}