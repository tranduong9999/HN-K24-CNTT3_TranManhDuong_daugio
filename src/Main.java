import database.ProductDatabase;
import factory.ProductFactory;
import java.util.Scanner;
import model.Product;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductDatabase db = ProductDatabase.getInstance();

        while (true) {
            System.out.println("\n ---------------------- QUẢN LÝ SẢN PHẨM ----------------------");
            System.out.println("1. Thêm mới sản phẩm");
            System.out.println("2. Xem danh sách sản phẩm");
            System.out.println("3. Cập nhật sản phẩm");
            System.out.println("4. Xoá sản phẩm");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    try {
                        System.out.print("Loại (1: Physical, 2: Digital): ");
                        int type = Integer.parseInt(sc.nextLine());

                        System.out.print("ID: ");
                        String id = sc.nextLine();

                        System.out.print("Tên: ");
                        String name = sc.nextLine();

                        System.out.print("Giá: ");
                        double price = Double.parseDouble(sc.nextLine());

                        System.out.print(type == 1 ? "Trọng lượng: " : "Dung lượng: ");
                        double extra = Double.parseDouble(sc.nextLine());

                        Product p = ProductFactory.createProduct(type, id, name, price, extra);
                        db.addProduct(p);

                        System.out.println("Thêm thành công!");
                    } catch (Exception e) {
                        System.out.println("Lỗi nhập dữ liệu!");
                    }
                    break;

                case 2:
                    for (Product p : db.getAll()) {
                        p.displayInfo();
                    }
                    break;

                case 3:
                    System.out.print("Nhập ID cần sửa: ");
                    String updateId = sc.nextLine();
                    Product found = db.findById(updateId);

                    if (found != null) {
                        System.out.print("Tên mới: ");
                        found.setName(sc.nextLine());

                        System.out.print("Giá mới: ");
                        found.setPrice(Double.parseDouble(sc.nextLine()));

                        System.out.println("Cập nhật thành công!");
                    } else {
                        System.out.println("Không tìm thấy!");
                    }
                    break;

                case 4:
                    System.out.print("Nhập ID cần xoá: ");
                    db.delete(sc.nextLine());
                    System.out.println("Đã xoá!");
                    break;

                case 5:
                    System.out.println("Thoát");
                    return;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}