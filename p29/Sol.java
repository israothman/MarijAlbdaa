// Problem29Generic.java (Java 17)
import java.util.*;
class ApiResponse<T> {
    private final T data;
    private final String error;
    private ApiResponse(T d,String e) {
        data=d;
        error=e;
    }
    static <T> ApiResponse<T> ok(T d) {
        return new ApiResponse<>(Objects.requireNonNull(d),null);
    }
    static <T> ApiResponse<T> fail(String e) {
        if(e==null||e.isBlank())throw new IllegalArgumentException();
        return new ApiResponse<>(null,e);
    }
    Optional<T> data() {
        return Optional.ofNullable(data);
    }
    Optional<String> error() {
        return Optional.ofNullable(error);
    }
}