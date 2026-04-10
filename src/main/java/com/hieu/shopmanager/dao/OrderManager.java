package com.hieu.shopmanager.dao;

import com.hieu.todolist.config.DatabaseConfig;
import com.hieu.shopmanager.model.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderManager {

    // 1. Thêm sản phẩm (Kiểm tra trùng tên)
    public void addProduct(Product p) throws SQLException {
        String checkSql = "SELECT COUNT(*) FROM products WHERE name = ?";
        String insertSql = "INSERT INTO products (name, price) VALUES (?, ?)";
        try (Connection conn = DatabaseConfig.getConnection()) {
            try (PreparedStatement psCheck = conn.prepareStatement(checkSql)) {
                psCheck.setString(1, p.getName());
                ResultSet rs = psCheck.executeQuery();
                if (rs.next() && rs.getInt(1) > 0) {
                    System.out.println("Lỗi: Sản phẩm '" + p.getName() + "' đã tồn tại!");
                    return;
                }
            }
            try (PreparedStatement psInsert = conn.prepareStatement(insertSql)) {
                psInsert.setString(1, p.getName());
                psInsert.setBigDecimal(2, p.getPrice());
                psInsert.executeUpdate();
                System.out.println("Thêm sản phẩm thành công!");
            }
        }
    }

    // 2. Cập nhật thông tin khách hàng (Kiểm tra tồn tại)
    public void updateCustomer(int customerId, Customer customer) throws SQLException {
        String sql = "UPDATE customers SET name = ?, email = ? WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, customer.getName());
            ps.setString(2, customer.getEmail());
            ps.setInt(3, customerId);

            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println("Cập nhật khách hàng thành công!");
            else System.out.println("Lỗi: Không tìm thấy khách hàng ID: " + customerId);
        }
    }

    // 3. Tạo đơn hàng mới (Tính tổng tiền = giá sản phẩm * số lượng)
    public void createOrder(int customerId, int productId, int quantity) throws SQLException {
        String getPriceSql = "SELECT price FROM products WHERE id = ?";
        String insertOrderSql = "INSERT INTO orders (customer_id, total_amount) VALUES (?, ?)";

        try (Connection conn = DatabaseConfig.getConnection()) {
            double price = 0;
            try (PreparedStatement psPrice = conn.prepareStatement(getPriceSql)) {
                psPrice.setInt(1, productId);
                ResultSet rs = psPrice.executeQuery();
                if (rs.next()) price = rs.getDouble(1);
                else { System.out.println("Lỗi: Sản phẩm không tồn tại!"); return; }
            }

            try (PreparedStatement psOrder = conn.prepareStatement(insertOrderSql)) {
                psOrder.setInt(1, customerId);
                psOrder.setDouble(2, price * quantity);
                psOrder.executeUpdate();
                System.out.println("Tạo đơn hàng thành công! Tổng tiền: " + (price * quantity));
            }
        }
    }

    // 4. Hiển thị toàn bộ đơn hàng (
    public void listAllOrders() throws SQLException {
        String sql = "SELECT o.id, c.name, o.order_date, o.total_amount " +
                "FROM orders o JOIN customers c ON o.customer_id = c.id";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            printOrderHeader();
            while (rs.next()) {
                System.out.printf("%-5d %-20s %-15s %-10.2f\n",
                        rs.getInt(1), rs.getString(2), rs.getDate(3), rs.getDouble(4));
            }
        }
    }

    // 5. Tìm kiếm đơn hàng theo khách hàng cụ thể
    public void getOrdersByCustomer(int customerId) throws SQLException {
        String sql = "SELECT o.id, c.name, o.order_date, o.total_amount " +
                "FROM orders o JOIN customers c ON o.customer_id = c.id " +
                "WHERE c.id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, customerId);
            ResultSet rs = ps.executeQuery();
            printOrderHeader();
            while (rs.next()) {
                System.out.printf("%-5d %-20s %-15s %-10.2f\n",
                        rs.getInt(1), rs.getString(2), rs.getDate(3), rs.getDouble(4));
            }
        }
    }
    // Dềd bài không có thêm khách hàng để test chức năng 2 và 5 nên em tự bổ sung
    public void addCustomer(Customer c) throws SQLException {
        String sql = "INSERT INTO customers (name, email) VALUES (?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getName());
            ps.setString(2, c.getEmail());
            ps.executeUpdate();
            System.out.println("Thêm khách hàng mới thành công!");
        } catch (SQLException e) {
            if (e.getSQLState().equals("23505")) {
                System.out.println("Lỗi: Email này đã được sử dụng!");
            } else throw e;
        }
    }

    private void printOrderHeader() {
        System.out.printf("%-5s %-20s %-15s %-10s\n", "ID", "Khách hàng", "Ngày đặt", "Tổng tiền");
        System.out.println("------------------------------------------------------------");
    }
}