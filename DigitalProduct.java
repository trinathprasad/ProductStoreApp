public class DigitalProduct extends Product {
  private String licenseKey;

  public DigitalProduct(String name, double price, String catagory, String licenseKey) {
    super(name, price, catagory);
    if (licenseKey.isBlank()) {
      System.err.println("Invalid License key!!!");
      System.exit(0);
    }
    this.licenseKey = licenseKey;
  }

  public void applyDiscount(double percentage) {
    double discount = (getPrice() * percentage) / 100;
    this.setPrice(this.getPrice() - discount);
    System.out.println("Discount applied :" + discount);
    System.out.println("New Price :" + this.getPrice());
  }

  public double calculateTax() {
    return this.getPrice() * 0.05;
  }

  @Override
  public String toString() {

    return super.toString() + "\nLicenseKey :" + licenseKey + "";
  }

}
