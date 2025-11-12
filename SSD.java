public class SSD implements Product {
    private int price;
    private int capacity;
    public SSD(int price, int capacity) {
        this.price = price;
        this.capacity = capacity;
    }
    @Override
    public void buy(Visitor visitor) {
        visitor.visit(this);
    }
    public int getPrice() {
        return price;
    }
    public int getCapacity() {
        return capacity;
    }
}
