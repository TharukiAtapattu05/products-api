package uk.ac.westminster.products_api;

public class PhysicalProduct extends Product implements Discountable{
    private double weightKg;
    private String dimensions;
    // TODO (a): empty no-arg constructor for Jackson
    // TODO (b): full constructor.
    // First line must be super(id, name, price);
    // then assign this.weightKg and this.dimensions
    // TODO (c): getWeightKg() and getDimensions()
    // A PhysicalProduct IS-A Product because it is a specialised type of Product.

    private double discountedPrice;

    @Override
    public void applyDiscount(double rate){
        //cap the rate at 0.20 with Math.min
        //apply the capped rate, not the rate
        double capped = Math.min(rate, 0.20);
        this.discountedPrice = getPrice() * (1 - capped);
    }

    @Override
    public double getDiscountedPrice(){
        //return the field
        return discountedPrice;
    }

    public PhysicalProduct(){
    }

    public PhysicalProduct(Long id,
                           String name,
                           double price,
                           double weightKg,
                           String dimensions){
        super(id, name, price);
        this.weightKg = weightKg;
        this.dimensions = dimensions;
    }

    public double getWeightKg(){
        return weightKg;
    }

    public String getDimensions(){
        return dimensions;
    }

    @Override
    public String getSummary(){
        return "Physical: " + getName() + " | Weight: " + weightKg + " | Dimensions: " + dimensions;
    }
}
