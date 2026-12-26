// Problem4Reference.java (Java 17)
import java.util.*;
abstract class User  {
    final String id,name;
    User(String id,String n) {
        if(id==null||id.isBlank()||n==null||n.isBlank())throw new IllegalArgumentException();
        this.id=id;
        name=n;
    }
    abstract String permissions();
}
class Student extends User  {
    Student(String i,String n) {
        super(i,n);
    }
    String permissions() {
        return "LEARN";
    }
}
class Instructor extends User  {
    Instructor(String i,String n) {
        super(i,n);
    }
    String permissions() {
        return "TEACH";
    }
}
class Administrator extends User  {
    Administrator(String i,String n) {
        super(i,n);
    }
    String permissions() {
        return "ADMIN";
    }
}
class LearningPlatformManager  {
    private final Map<String,User> users=new HashMap<>();
    void register(User u) {
        if(users.putIfAbsent(u.id,u)!=null)throw new IllegalArgumentException("duplicate");
    }
    Optional<User> get(String id) {
        return Optional.ofNullable(users.get(id));
    }
}