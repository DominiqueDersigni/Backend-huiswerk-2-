import java.util.Scanner;

public class main{
    public static void main(String[] args){
    Product bread = new Product ("bread", 2.15,20);
    Product fruit = new Product ("fruit", 1.50,30);
    Product toiletpaper = new Product("toiletpaper", 4.50,18);
    Product cheese = new Product ("cheese",3.05, 12);

    SuperMarket superMarket = new SuperMarket(bread, fruit, cheese, toiletpaper);
    Customer customer = new Customer("Dominique");
    Scanner scanner = new Scanner(System.in);

    System.out.println("Which product do you want to buy?");
    String productName = scanner.nextLine();

    System.out.println("How many do you want to buy?");
    int amount = scanner.nextInt();

    customer.goToSupermarket(superMarket);
    customer.buyItem(productName, amount);
    };
}
