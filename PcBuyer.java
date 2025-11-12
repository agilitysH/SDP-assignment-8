public class PcBuyer implements Visitor {
    private int totalCost = 0;

    @Override
    public void visit(GPU gpu) {
        totalCost += gpu.getPrice();
        System.out.println("Bought GPU with power: " + gpu.getPower() + "W for price: $" + gpu.getPrice());
        System.out.println("Total cost so far: $" + totalCost);
    }

    @Override
    public void visit(SSD ssd) {
        totalCost += ssd.getPrice();
        System.out.println("Bought SSD with capacity: " + ssd.getCapacity() + "GB for price: $" + ssd.getPrice());
        System.out.println("Total cost so far: $" + totalCost);
    }

    public int getTotalCost() {
        return totalCost;
    }

}
