public class PhysicalProduct extends Product {

  private double shippingWeight;

  public PhysicalProduct(String name, double price, String catagory, double shippingWeight) {
    super(name, price, catagory);

    this.shippingWeight = shippingWeight;
  }

  public void applyDiscount(double percentage) {
    double discount = (getPrice() * percentage) / 100;
    this.setPrice(this.getPrice() - discount);
    System.out.println("Discount applied :" + discount);
    System.out.println("New Price :" + this.getPrice());
  }

  public double calculateTax() {
    return this.getPrice() * 0.08;
  }

  public double calculateShippingCost() {
    return this.shippingWeight * 5;
  }

  @Override
  public String toString() {

    return super.toString() + "\nShippingWeight :" + shippingWeight + "";
  }

}
