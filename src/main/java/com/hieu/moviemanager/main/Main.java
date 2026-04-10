package com.hieu.moviemanager.main;

import com.hieu.moviemanager.dao.MovieDAO;
import com.hieu.moviemanager.model.Movie;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MovieDAO movieDAO = new MovieDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n========= QUẢN LÝ PHIM =========");
            System.out.println("1. Thêm phim");
            System.out.println("2. Liệt kê phim");
            System.out.println("3. Sửa phim");
            System.out.println("4. Xóa phim");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1:
                        System.out.print("Tiêu đề: "); String t = sc.nextLine();
                        System.out.print("Đạo diễn: "); String d = sc.nextLine();
                        System.out.print("Năm: "); int y = Integer.parseInt(sc.nextLine());
                        movieDAO.addMovie(new Movie(t, d, y));
                        System.out.println("Thêm thành công!");
                        break;
                    case 2:
                        List<Movie> list = movieDAO.listMovies();
                        System.out.printf("%-5s %-25s %-20s %-5s\n", "ID", "Tiêu đề", "Đạo diễn", "Năm");
                        for (Movie m : list) {
                            System.out.printf("%-5d %-25s %-20s %-5d\n", m.getId(), m.getTitle(), m.getDirector(), m.getYear());
                        }
                        break;
                    case 3:
                        System.out.print("ID cần sửa: "); int uId = Integer.parseInt(sc.nextLine());
                        System.out.print("Tiêu đề mới: "); String ut = sc.nextLine();
                        System.out.print("Đạo diễn mới: "); String ud = sc.nextLine();
                        System.out.print("Năm mới: "); int uy = Integer.parseInt(sc.nextLine());
                        movieDAO.updateMovie(new Movie(uId, ut, ud, uy));
                        System.out.println("Cập nhật thành công!");
                        break;
                    case 4:
                        System.out.print("ID cần xóa: "); int delId = Integer.parseInt(sc.nextLine());
                        movieDAO.deleteMovie(delId);
                        System.out.println("Xóa thành công!");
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