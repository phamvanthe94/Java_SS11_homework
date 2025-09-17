package SS11_ex04;

import java.util.*;
import java.util.stream.Collectors;
public class ProductManager {
    static Map<String, Product> products = new HashMap<>();
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        do {
            System.out.println("--- MENU ---");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Sửa sản phẩm");
            System.out.println("3. Xóa sản phẩm");
            System.out.println("4. Hiển thị tất cả sản phẩm");
            System.out.println("5. Lọc sản phẩm giá > 100");
            System.out.println("6. Tính tổng giá trị sản phẩm");
            System.out.println("7. Thoát");
            System.out.print("Chọn chức năng: ");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    addProduct(scanner);
                    break;
                case 2:
                    updateProduct(scanner);
                    break;
                case 3:
                    deleteProduct(scanner);
                    break;
                case 4:
                    displayProducts(scanner);
                    break;
                case 5:
                    filterProductsByPrice(scanner);
                    break;
                case 6:
                    calculateTotalValue(scanner);
                    break;
                case 7:
                        System.exit(0);
                        break;
                default:
                    System.err.println("Lựa chọn từ 1 - 7 !");
            }
        } while (true);
    }

    private static void addProduct(Scanner scanner) {
        System.out.println("Nhập ID:");
        String id = scanner.nextLine();
        System.out.println("Nhập tên :");
        String name = scanner.nextLine();
        System.out.println("Nhập giá :");
        double price = Double.parseDouble(scanner.nextLine());
        products.put(id, new Product(id, name, price));
        System.out.println("Đã thêm sản phẩm !");
    }
    private static void updateProduct(Scanner scanner) {
        System.out.println("Nhập ID sản phẩm cần sửa :");
        String id = scanner.nextLine();
        if (products.containsKey(id)) {
            System.out.println("Nhập tên mới :");
            String name = scanner.nextLine();
            System.out.println("Nhập giá mới :");
            double price = Double.parseDouble(scanner.nextLine());
            products.put(id, new Product(id, name, price));
            System.out.println("Đã cập nhật sản phẩm !");
        } else {
            System.err.println("Không tìm thấy sản phẩm!");
        }
    }

    private static void deleteProduct(Scanner scanner) {
        System.out.println("Nhập ID sản phẩm cần xóa :");
        String id = scanner.nextLine();
        if (products.remove(id) != null) {
            System.out.println("Đã xóa sản phẩm !");
        } else {
            System.err.println("Không tìm thấy sản phẩm !");
        }
    }
    private static  void displayProducts(Scanner scanner) {
        products.values().forEach(System.out::println);
    }

    private static void filterProductsByPrice(Scanner scanner) {
        products.values().stream()
                .filter(product -> product.getPrice() > 100)
                .forEach(System.out::println);
    }

    private static void calculateTotalValue(Scanner scanner) {
        double total = products.values().stream().mapToDouble(Product::getPrice).sum();
        System.out.println("Tổng giá trị sản phẩm : " + total);
    }

}
