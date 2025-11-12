public class VisitorDemo {
    public static void main(String[] args) {
        Product gpu = new GPU(500, 250);
        Product ssd = new SSD(150, 1000);

        Visitor buyer = new PcBuyer();

        gpu.buy(buyer);
        ssd.buy(buyer);
    }
}
