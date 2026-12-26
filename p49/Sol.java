// Problem49Collections.java (Java 17)
import java.util.*;
enum Priority {
    EMERGENCY,URGENT,NORMAL
}
record PatientRequest(String id,String name,Priority priority,long order) {
}
class PatientQueue {
    private final Set<String> ids=new HashSet<>();
    private final PriorityQueue<PatientRequest> q=new PriorityQueue<>(Comparator.comparing(PatientRequest::priority).thenComparingLong(PatientRequest::order));
    private long seq;
    void register(String id,String name,Priority p) {
        if(id==null||id.isBlank()||name==null||name.isBlank()||p==null||!ids.add(id))throw new IllegalArgumentException();
        q.add(new PatientRequest(id,name,p,seq++));
    }
    Optional<PatientRequest> next() {
        PatientRequest x=q.poll();
        if(x==null)return Optional.empty();
        ids.remove(x.id());
        return Optional.of(x);
    }
}