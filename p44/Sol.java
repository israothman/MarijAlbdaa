// Problem44Wildcards.java (Java 17)
import java.util.*;
interface DataRecord {
    String key();
    String value();
}
class DataImporter {
    static Map<String,String> read(List<? extends DataRecord> xs) {
        Map<String,String> m=new LinkedHashMap<>();
        for(DataRecord x:xs)m.put(x.key(),x.value());
        return m;
    }
}