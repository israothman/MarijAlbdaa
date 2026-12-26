// Problem38Wildcards.java (Java 17)
import java.util.*;
interface Report {
    String render();
}
class ReportCollector {
    static List<String> render(Collection<? extends Report> xs) {
        return xs.stream().map(Report::render).toList();
    }
}