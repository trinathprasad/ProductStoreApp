public abstract class Product {

  private String name;
  private double price;
  private String catagory;

  public Product(String name, double price, String catagory) {
    super();
    if (name.isBlank()) {
      System.err.println("Invalid name !!!");
      System.exit(0);

    }
    if (price < 0) {
      System.err.println("Invlid price.!!!");
      System.exit(0);
    }
    if (catagory.isBlank()) {
      System.err.println("Invlid catagory.!!!");
      System.exit(0);
    }
    this.name = name;
    this.price = price;
    this.catagory = catagory;
  }

  public abstract void applyDiscount(double percentage);

  public abstract double calculateTax();

  public void setPrice(double price) {
    this.price = price;
  }

  public double getPrice() {
    return price;
  }

  @Override
  public String toString() {
    return "Product Name:" + name +
        "\nPrice Rs:" + price + "" + ""
        + " \nCatagory=" + catagory + "";
  }

}
