import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

class InvalidProductException extends Exception {
    public InvalidProductException(String message) {
        super(message);
    }
}

class Product {
    private int id;
    private String name;
    private double price;
    private int quantity;
    private String category;

    public Product() {
    }

    public Product(int id, String name, double price, int quantity, String category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.category = category;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public void display() {
        System.out.printf("| %-5d | %-20s | %-10.2f | %-8d | %-15s |\n", id, name, price, quantity, category);
    }
}

class ProductManager {
    private List<Product> products;

    public ProductManager() {
        this.products = new ArrayList<>();
    }

    public void addProduct(Product product) throws InvalidProductException {
        boolean exists = products.stream().anyMatch(p -> p.getId() == product.getId());
        if (exists) {
            throw new InvalidProductException("Lỗi: ID " + product.getId() + " đã tồn tại trong hệ thống.");
        }
        products.add(product);
        System.out.println("Thêm sản phẩm thành công!");
    }

    public void displayProducts() {
        if (products.isEmpty()) {
            System.out.println("Danh sách sản phẩm hiện đang trống.");
            return;
        }
        System.out.println("-".repeat(70));
        System.out.printf("| %-5s | %-20s | %-10s | %-8s | %-15s |\n", "ID", "Tên SP", "Giá", "Số lượng", "Danh mục");
        System.out.println("-".repeat(70));
        products.forEach(Product::display);
        System.out.println("-".repeat(70));
    }

    public void updateQuantity(int id, int newQuantity) throws InvalidProductException {
        Optional<Product> optionalProduct = products.stream()
                .filter(p -> p.getId() == id)
                .findFirst();

        if (optionalProduct.isPresent()) {
            Product p = optionalProduct.get();
            p.setQuantity(newQuantity);
            System.out.println("Cập nhật số lượng thành công!");
        } else {
            throw new InvalidProductException("Lỗi: Không tìm thấy sản phẩm có ID " + id + " trong kho.");
        }
    }

    public void removeOutOfStock() {
        boolean removed = products.removeIf(p -> p.getQuantity() == 0);
        if (removed) {
            System.out.println("Đã xóa thành công các sản phẩm hết hàng.");
        } else {
            System.out.println("Không có sản phẩm nào hết hàng (quantity = 0) trong kho.");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ProductManager manager = new ProductManager();
        int choice = -1;

        while (choice != 5) {
            System.out.println("\nPRODUCT MANAGEMENT SYSTEM");
            System.out.println("1. Thêm sản phẩm mới");
            System.out.println("2. Hiển thị danh sách sản phẩm");
            System.out.println("3. Cập nhật số lượng theo ID");
            System.out.println("4. Xóa sản phẩm đã hết hàng");
            System.out.println("5. Thoát chương trình");
            System.out.print("Lựa chọn của bạn: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        System.out.print("Nhập ID: ");
                        int id = Integer.parseInt(scanner.nextLine());
                        System.out.print("Nhập Tên SP: ");
                        String name = scanner.nextLine();
                        System.out.print("Nhập Giá: ");
                        double price = Double.parseDouble(scanner.nextLine());
                        System.out.print("Nhập Số lượng: ");
                        int qty = Integer.parseInt(scanner.nextLine());
                        System.out.print("Nhập Danh mục: ");
                        String category = scanner.nextLine();
                        manager.addProduct(new Product(id, name, price, qty, category));
                        break;
                    case 2:
                        manager.displayProducts();
                        break;
                    case 3:
                        System.out.print("Nhập ID sản phẩm cần cập nhật: ");
                        int updateId = Integer.parseInt(scanner.nextLine());
                        System.out.print("Nhập số lượng mới: ");
                        int newQty = Integer.parseInt(scanner.nextLine());
                        manager.updateQuantity(updateId, newQty);
                        break;
                    case 4:
                        manager.removeOutOfStock();
                        break;
                    case 5:
                        System.out.println("Đang thoát chương trình...");
                        break;
                    default:
                        System.out.println("Lựa chọn không hợp lệ. Vui lòng thử lại!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập đúng định dạng số.");
            } catch (InvalidProductException e) {
                System.out.println(e.getMessage());
            } catch (Exception e) {
                System.out.println("Lỗi hệ thống không mong muốn: " + e.getMessage());
            }
        }
        scanner.close();
    }
}