package SS11_ex04;

public class Product {
    // Field
    private String id;
    private String name;
    private double price;
    // Constructor

    public Product() {
    }

    public Product(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
// Method

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }


    @Override
    public String toString() {
        return "Sản phẩm :" + "id: " + id + ", Tên: " + name + ", Giá :" + price ;
    }
}
