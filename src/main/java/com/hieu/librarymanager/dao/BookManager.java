package com.hieu.librarymanager.dao;

import com.hieu.todolist.config.DatabaseConfig;
import com.hieu.librarymanager.model.Book;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookManager {

    // 1. Thêm sách
    public void addBook(Book book) throws SQLException {
        String checkSql = "SELECT COUNT(*) FROM books WHERE title = ? AND author = ?";
        String insertSql = "INSERT INTO books (title, author, published_year, price) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConfig.getConnection()) {
            // Bước 1: Kiểm tra xem sách đã tồn tại chưa
            try (PreparedStatement psCheck = conn.prepareStatement(checkSql)) {
                psCheck.setString(1, book.getTitle());
                psCheck.setString(2, book.getAuthor());
                ResultSet rs = psCheck.executeQuery();
                if (rs.next() && rs.getInt(1) > 0) {
                    System.out.println("Lỗi: Sách '" + book.getTitle() + "' của tác giả '" + book.getAuthor() + "' đã có trong thư viện!");
                    return;
                }
            }

            // Bước 2: Nếu chưa có thì mới thêm
            try (PreparedStatement psInsert = conn.prepareStatement(insertSql)) {
                psInsert.setString(1, book.getTitle());
                psInsert.setString(2, book.getAuthor());
                psInsert.setInt(3, book.getPublishedYear());
                psInsert.setBigDecimal(4, book.getPrice());
                psInsert.executeUpdate();
                System.out.println("Thêm sách thành công!");
            }
        }
    }

    // 2. Hiển thị tất cả sách
    public List<Book> listAllBooks() throws SQLException {
        List<Book> list = new ArrayList<>();
        String sql = "SELECT * FROM books ORDER BY id ASC";

        try (Connection conn = DatabaseConfig.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("published_year"),
                        rs.getBigDecimal("price")
                ));
            }
        }
        return list;
    }

    // 3. Cập nhật thông tin sách -
    public void updateBook(int id, Book book) throws SQLException {
        String sql = "UPDATE books SET title = ?, author = ?, published_year = ?, price = ? WHERE id = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setInt(3, book.getPublishedYear());
            ps.setBigDecimal(4, book.getPrice());
            ps.setInt(5, id);

            int rowsAffected = ps.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Cập nhật sách ID " + id + " thành công!");
            } else {
                System.out.println("Lỗi: Không tìm thấy sách có ID = " + id);
            }
        }
    }

    // 4. Xóa sách
    public void deleteBook(int id) throws SQLException {
        String sql = "DELETE FROM books WHERE id = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rowsAffected = ps.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Đã xóa sách ID " + id + " khỏi hệ thống.");
            } else {
                System.out.println("Lỗi: Không thể xóa, ID " + id + " không tồn tại.");
            }
        }
    }

    // 5. Tìm kiếm theo tác giả
    public List<Book> findBooksByAuthor(String author) throws SQLException {
        List<Book> list = new ArrayList<>();
        String sql = "SELECT * FROM books WHERE author ILIKE ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + author + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Book(
                            rs.getInt("id"),
                            rs.getString("title"),
                            rs.getString("author"),
                            rs.getInt("published_year"),
                            rs.getBigDecimal("price")
                    ));
                }
            }
        }
        return list;
    }
}