// Problem45Wildcards.java (Java 17)
import java.util.*;
interface Exportable {
    String export();
}
class ExportService {
    static <T extends Exportable> void exportAll(List<? super T> dest,List<? extends T> src) {
        dest.addAll(src);
    }
}