// Problem20Generic.java (Java 17)
class Order<T> {
    private final String id;
    private final T item;
    private final int quantity;
    Order(String id,T item,int q) {
        if(id==null||id.isBlank()||item==null||q<=0)throw new IllegalArgumentException();
        this.id=id;
        this.item=item;
        quantity=q;
    }
    T item() {
        return item;
    }
    int quantity() {
        return quantity;
    }
}