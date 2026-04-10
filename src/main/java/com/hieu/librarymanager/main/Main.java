package com.hieu.librarymanager.main;

import com.hieu.librarymanager.dao.BookManager;
import com.hieu.librarymanager.model.Book;
import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BookManager manager = new BookManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n========= QUẢN LÝ THƯ VIỆN =========");
            System.out.println("1. Thêm sách");
            System.out.println("2. Hiển thị tất cả sách");
            System.out.println("3. Cập nhật thông tin sách");
            System.out.println("4. Xóa sách");
            System.out.println("5. Tìm kiếm theo tác giả");
            System.out.println("0. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        System.out.print("Tiêu đề sách: "); String title = sc.nextLine();
                        System.out.print("Tác giả: "); String author = sc.nextLine();
                        System.out.print("Năm xuất bản: "); int year = Integer.parseInt(sc.nextLine());
                        System.out.print("Giá bán: "); BigDecimal price = new BigDecimal(sc.nextLine());

                        manager.addBook(new Book(title, author, year, price));
                        break;

                    case 2:
                        printBookList(manager.listAllBooks());
                        break;

                    case 3:
                        System.out.print("Nhập ID sách cần sửa: ");
                        int updateId = Integer.parseInt(sc.nextLine());
                        System.out.print("Tiêu đề mới: "); String ut = sc.nextLine();
                        System.out.print("Tác giả mới: "); String ua = sc.nextLine();
                        System.out.print("Năm mới: "); int uy = Integer.parseInt(sc.nextLine());
                        System.out.print("Giá mới: "); BigDecimal up = new BigDecimal(sc.nextLine());

                        manager.updateBook(updateId, new Book(ut, ua, uy, up));
                        break;

                    case 4:
                        System.out.print("Nhập ID sách cần xóa: ");
                        int delId = Integer.parseInt(sc.nextLine());
                        manager.deleteBook(delId);
                        break;

                    case 5:
                        System.out.print("Nhập tên tác giả: ");
                        String searchAuthor = sc.nextLine();
                        printBookList(manager.findBooksByAuthor(searchAuthor));
                        break;

                    case 0:
                        System.out.println("Hẹn gặp lại!");
                        System.exit(0);

                    default:
                        System.out.println("Vui lòng chọn từ 0-5.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Năm và Giá phải là số hợp lệ!");
            } catch (Exception e) {
                System.out.println("Có lỗi xảy ra: " + e.getMessage());
            }
        }
    }


    private static void printBookList(List<Book> books) {
        if (books.isEmpty()) {
            System.out.println("Danh sách trống.");
            return;
        }
        System.out.println("\n-------------------------------------------------------------------------------");
        System.out.printf("%-5s %-25s %-20s %-10s %-10s\n", "ID", "Tiêu đề", "Tác giả", "Năm XB", "Giá");
        System.out.println("-------------------------------------------------------------------------------");
        for (Book b : books) {
            System.out.printf("%-5d %-25s %-20s %-10d %-10.2f\n",
                    b.getId(), b.getTitle(), b.getAuthor(), b.getPublishedYear(), b.getPrice());
        }
    }
}