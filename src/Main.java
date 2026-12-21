public class Main {
    public static void main(String[] args) {
        Product[] products = new Product[5];

        products[0] = new Product();
        products[0].setName("Mechanical Keyboard");
        products[0].setCategory("Peripherals");
        products[0].setPrice(28000.0);

        products[1] = new Product("Desk Lamp", "Lighting", 12500.0);

        products[2] = new Product();
        products[2].setName("Wireless Mouse");
        products[2].setCategory("Peripherals");
        products[2].setPrice(15000.0);

        products[3] = new Product("Coffee Mug", "Kitchenware", 3500.0);

        products[4] = new Product("USB-C Hub", "Accessories", 19000.0);

        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====\n");
        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i].toString());
        }
    }
}