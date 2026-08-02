package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ProductManager manager = new ProductManager();

        Map<String, Order> orders = new HashMap<>();

        int choice;

        do {

            System.out.println("\n========== MENU ==========");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Xóa sản phẩm");
            System.out.println("3. Hiển thị sản phẩm");
            System.out.println("4. Tạo đơn hàng");
            System.out.println("5. Thêm sản phẩm vào đơn");
            System.out.println("6. Xem đơn hàng");
            System.out.println("7. Thoát");
            System.out.print("Chọn: ");

            while (!sc.hasNextInt()) {
                System.out.println("Nhập số!");
                sc.next();
            }

            choice = sc.nextInt();
            sc.nextLine();

            try {

                switch (choice) {

                    case 1:

                        System.out.print("ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Tên: ");
                        String name = sc.nextLine();

                        System.out.print("Giá: ");
                        double price = sc.nextDouble();
                        sc.nextLine();

                        manager.addProduct(new Product(id, name, price));

                        break;

                    case 2:

                        System.out.print("Nhập ID cần xóa: ");

                        manager.removeProduct(sc.nextInt());
                        sc.nextLine();

                        break;

                    case 3:

                        manager.displayProducts();

                        break;

                    case 4:

                        System.out.print("Nhập mã đơn hàng: ");

                        String orderCode = sc.nextLine();

                        System.out.print("Nhập Order ID: ");

                        int orderId = Integer.parseInt(sc.nextLine());

                        orders.put(orderCode, new Order(orderId));

                        System.out.println("Tạo đơn hàng thành công.");

                        break;

                    case 5:

                        System.out.print("Nhập mã đơn hàng: ");

                        String code = sc.nextLine();

                        Order order = orders.get(code);

                        if (order == null) {

                            throw new Exception("Đơn hàng không tồn tại.");

                        }

                        System.out.print("Nhập ID sản phẩm: ");

                        int productId = Integer.parseInt(sc.nextLine());

                        Product p = manager.findById(productId);

                        if (p == null) {

                            throw new Exception("Không tìm thấy sản phẩm.");

                        }

                        order.addProduct(p);

                        System.out.println("Đã thêm sản phẩm.");

                        break;

                    case 6:

                        System.out.print("Nhập mã đơn hàng: ");

                        String c = sc.nextLine();

                        Order o = orders.get(c);

                        if (o == null) {

                            throw new Exception("Đơn hàng không tồn tại.");

                        }

                        System.out.println(o);

                        break;

                    case 7:

                        System.out.println("Thoát chương trình.");

                        break;

                    default:

                        System.out.println("Lựa chọn không hợp lệ.");
                }

            } catch (InvalidProductException e) {

                System.out.println("Lỗi: " + e.getMessage());

            } catch (Exception e) {

                System.out.println("Lỗi: " + e.getMessage());

            } finally {

                System.out.println("----------------------------");
            }

        } while (choice != 7);

        sc.close();
    }
}
