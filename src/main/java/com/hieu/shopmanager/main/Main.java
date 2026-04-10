package com.hieu.shopmanager.main;

import com.hieu.shopmanager.dao.OrderManager;
import com.hieu.shopmanager.model.*;
import java.math.BigDecimal;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        OrderManager manager = new OrderManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n========= QUẢN LÝ CỬA HÀNG =========");
            System.out.println("1. Thêm sản phẩm mới");
            System.out.println("2. Cập nhật thông tin khách hàng");
            System.out.println("3. Tạo đơn hàng mới");
            System.out.println("4. Hiển thị danh sách đơn hàng");
            System.out.println("5. Tìm kiếm theo khách hàng");
            System.out.println("6. Thêm khách hàng mới");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1:
                        System.out.print("Tên SP: "); String pName = sc.nextLine();
                        System.out.print("Giá: "); BigDecimal price = new BigDecimal(sc.nextLine());
                        manager.addProduct(new Product(pName, price));
                        break;
                    case 2:
                        System.out.print("ID Khách cần sửa: "); int cId = Integer.parseInt(sc.nextLine());
                        System.out.print("Tên mới: "); String cName = sc.nextLine();
                        System.out.print("Email mới: "); String cEmail = sc.nextLine();
                        manager.updateCustomer(cId, new Customer(cName, cEmail));
                        break;
                    case 3:
                        System.out.print("ID Khách: "); int custId = Integer.parseInt(sc.nextLine());
                        System.out.print("ID Sản phẩm: "); int prodId = Integer.parseInt(sc.nextLine());
                        System.out.print("Số lượng: "); int qty = Integer.parseInt(sc.nextLine());
                        manager.createOrder(custId, prodId, qty);
                        break;
                    case 4:
                        manager.listAllOrders();
                        break;
                    case 5:
                        System.out.print("Nhập ID khách hàng: ");
                        int searchId = Integer.parseInt(sc.nextLine());
                        manager.getOrdersByCustomer(searchId);
                        break;

                    case 6:
                        System.out.print("Tên khách hàng mới: ");
                        String newCustomerName = sc.nextLine();
                        System.out.print("Email mới: ");
                        String newCustomerEmail = sc.nextLine();
                        manager.addCustomer(new Customer(newCustomerName, newCustomerEmail));
                        break;
                    case 0:
                        System.exit(0);
                }
            } catch (Exception e) {
                System.out.println("Lỗi: " + e.getMessage());
            }
        }
    }
}