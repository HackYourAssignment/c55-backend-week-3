package pizzacompany.enums;

public enum Size {
    SMALL(6.00),
    MEDIUM(9.00),
    LARGE(12.00);

    private final double basePrice;

    Size(double basePrice) {
        this.basePrice = basePrice;
    }

    public double getBasePrice() {
        return basePrice;
    }
}
