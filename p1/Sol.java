// Problem1Reference.java (Java 17)
import java.util.*;
abstract class Person  {
    private final String id, name;
    protected Person(String id,String name) {
        if(id==null||id.isBlank()||name==null||name.isBlank()) throw new IllegalArgumentException();
        this.id=id;
        this.name=name;
    }
    public String id() {
        return id;
    }
    public String name() {
        return name;
    }
    public abstract String role();
}
class Doctor extends Person  {
    Doctor(String id,String name) {
        super(id,name);
    }
    public String role() {
        return "Doctor";
    }
}
class Nurse extends Person  {
    Nurse(String id,String name) {
        super(id,name);
    }
    public String role() {
        return "Nurse";
    }
}
class Patient extends Person  {
    Patient(String id,String name) {
        super(id,name);
    }
    public String role() {
        return "Patient";
    }
}
class Hospital  {
    private final Map<String,Person> people=new LinkedHashMap<>();
    public void add(Person p) {
        if(people.putIfAbsent(p.id(),p)!=null) throw new IllegalArgumentException("duplicate");
    }
    public Optional<Person> find(String id) {
        return Optional.ofNullable(people.get(id));
    }
}