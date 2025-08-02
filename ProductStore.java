import java.util.Scanner;

public class ProductStore {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.println("1. Digital Product");
    System.out.println("2. Physical Product");

    System.out.println("Enter the choice.[1/2]");
    int choice = Integer.parseInt(sc.nextLine());

    switch (choice) {

      case 1: {
        System.out.println("Enter the name of the product:");
        String name = sc.nextLine();
        System.out.println("Enter the price of the product:");
        double price = Double.parseDouble(sc.nextLine());
        System.out.println("Enter the catagoty of the product:");
        String catagory = sc.nextLine();
        System.out.println("Enter the License Key :");
        String licenseKey = sc.nextLine();
        System.out.println("Enter the discount % on final bill");
        double percentage = Double.parseDouble(sc.nextLine());

        DigitalProduct dp = new DigitalProduct(name, price, catagory, licenseKey);
        System.out.println(dp);
        dp.applyDiscount(percentage);
        System.out.println("Tax Rs. :" + dp.calculateTax());
      }
        break;

      case 2: {
        System.out.println("Enter the name of the product:");
        String name = sc.nextLine();
        System.out.println("Enter the price of the product:");
        double price = Double.parseDouble(sc.nextLine());
        System.out.println("Enter the catagoty of the product:");
        String catagory = sc.nextLine();
        System.out.println("Enter Product weight :");
        double weight = Double.parseDouble(sc.nextLine());
        System.out.println("Enter the discount % on final bill");
        double percentage = Double.parseDouble(sc.nextLine());

        PhysicalProduct pp = new PhysicalProduct(name, price, catagory, weight);
        System.out.println(pp);
        pp.applyDiscount(percentage);
        System.out.println("Tax Rs." + pp.calculateTax());
        System.out.println("Shipping cost:" + pp.calculateShippingCost());

      }
        break;

      default:
        System.out.println("Invalid Input!!!");

    }
    sc.close();

  }
}
