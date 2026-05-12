public class Customer {
    private String customername;
    private SuperMarket supermarket;

    public Customer(String customername) {
        this.customername = customername;
    }

    public void goToSupermarket(SuperMarket superMarket) {
        this.supermarket = supermarket;
    }

    public void buyItem(String productname, int amount) {
        if (this.supermarket == null) {
            System.out.println("Select a supermarket to go to first");
            return;
        }
        if (productname.equals("bread")) {
            this.supermarket.buyBread(amount);
        } else if (productname.equals("fruit")) {
            this.supermarket.buyFruit(amount);
        } else if (productname.equals("toiletpaper")) {
            this.supermarket.buyToiletpaper(amount);
        } else if (productname.equals("cheese")) {
            this.supermarket.buyCheese(amount);
        } else {
            System.out.println("Unknown product");
        }
    }
}