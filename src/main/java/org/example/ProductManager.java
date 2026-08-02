package org.example;

import java.util.ArrayList;
import java.util.List;

public class ProductManager {

    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product)
            throws InvalidProductException {

        if (product.getPrice() <= 0) {
            throw new InvalidProductException(
                    "Giá sản phẩm phải lớn hơn 0.");
        }

        products.add(product);

        System.out.println("Thêm sản phẩm thành công.");
    }

    public Product findById(int id) {

        for (Product p : products) {

            if (p.getId() == id) {
                return p;
            }
        }

        return null;
    }

    public void removeProduct(int id)
            throws Exception {

        Product p = findById(id);

        if (p == null) {
            throw new Exception("Không tìm thấy sản phẩm.");
        }

        products.remove(p);

        System.out.println("Xóa sản phẩm thành công.");
    }

    public void displayProducts() {

        if (products.isEmpty()) {

            System.out.println("Danh sách sản phẩm trống.");
            return;
        }

        System.out.println("\n===== DANH SÁCH SẢN PHẨM =====");

        for (Product p : products) {
            System.out.println(p);
        }
    }
}