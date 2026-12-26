// Problem48Collections.java (Java 17)
import java.util.*;
record Contact(String name,String phone) {
    Contact {
        if(name==null||name.isBlank()||phone==null||phone.isBlank())throw new IllegalArgumentException();
    }
}
class ContactBook {
    private final NavigableMap<String,Contact> m=new TreeMap<>();
    private String key(String n) {
        if(n==null||n.isBlank())throw new IllegalArgumentException();
        return n.trim().toLowerCase(Locale.ROOT);
    }
    boolean add(Contact c) {
        return m.putIfAbsent(key(c.name()),c)==null;
    }
    Optional<Contact> find(String n) {
        return Optional.ofNullable(m.get(key(n)));
    }
    List<Contact> prefix(String p) {
        String k=key(p);
        return m.entrySet().stream().filter(e->e.getKey().startsWith(k)).map(Map.Entry::getValue).toList();
    }
}