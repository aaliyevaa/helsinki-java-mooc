public class Product {
    private String name;
    private int stock;
    private int price;

    public Product(String name, int stock, int price){
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public String getName() {return this.name;}
    public int getStock(){return this.stock;}
    public int getPrice() {return this.price;}
}
