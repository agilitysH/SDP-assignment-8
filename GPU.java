public class GPU implements Product {
    private int price;
    private int power;
    public GPU(int price, int power) {
        this.price = price;
        this.power = power;
    }
    public int getPrice() {
        return price;
    }
    public int getPower() {
        return power;
    }
    @Override
    public void buy(Visitor visitor) {
        visitor.visit(this);
    }
}
