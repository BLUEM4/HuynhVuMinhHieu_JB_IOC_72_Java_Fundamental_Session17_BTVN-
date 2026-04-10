package com.hieu.todolist.Main;

import com.hieu.todolist.dao.TaskDAO;
import com.hieu.todolist.model.Task;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TaskDAO taskDAO = new TaskDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n========= QUẢN LÝ TO-DO LIST =========");
            System.out.println("1. Thêm công việc");
            System.out.println("2. Liệt kê công việc");
            System.out.println("3. Cập nhật trạng thái");
            System.out.println("4. Xóa công việc");
            System.out.println("5. Tìm kiếm công việc ");
            System.out.println("6. Thống kê công việc ");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        System.out.print("Tên công việc: ");
                        String name = sc.nextLine();
                        System.out.print("Trạng thái (1: Chưa xong, 2: Đã xong): ");
                        String statusInput = sc.nextLine();
                        String status = statusInput.equals("2") ? "đã hoàn thành" : "chưa hoàn thành";

                        if (name.trim().isEmpty()) {
                            System.out.println("Lỗi: Tên công việc không được để trống!");
                        } else {
                            taskDAO.addTask(name, status);
                            System.out.println("Thêm thành công!");
                        }
                        break;

                    case 2:
                        printTasks(taskDAO.listTasks());
                        break;

                    case 3:
                        System.out.print("Nhập ID công việc cần cập nhật: ");
                        int upId = Integer.parseInt(sc.nextLine());
                        System.out.print("Trạng thái mới (1: Chưa xong, 2: Đã xong): ");
                        String newStatus = sc.nextLine().equals("2") ? "đã hoàn thành" : "chưa hoàn thành";
                        taskDAO.updateTaskStatus(upId, newStatus);
                        System.out.println("Cập nhật thành công!");
                        break;

                    case 4:
                        System.out.print("Nhập ID công việc muốn xóa: ");
                        int delId = Integer.parseInt(sc.nextLine());
                        taskDAO.deleteTask(delId);
                        System.out.println("Đã xóa công việc!");
                        break;

                    case 5:
                        System.out.print("Nhập tên công việc cần tìm: ");
                        String searchName = sc.nextLine();
                        printTasks(taskDAO.searchTask(searchName));
                        break;

                    case 6:
                        taskDAO.taskStatistics();
                        break;

                    case 0:
                        System.out.println("Tạm biệt!");
                        System.exit(0);

                    default:
                        System.out.println("Vui lòng chọn từ 0-6.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập số hợp lệ!");
            } catch (Exception e) {
                System.out.println("Có lỗi: " + e.getMessage());
            }
        }
    }

    // Hàm phụ để in danh sách cho đẹp
    private static void printTasks(List<Task> tasks) {
        if (tasks.isEmpty()) {
            System.out.println("Danh sách trống.");
            return;
        }
        System.out.printf("%-5s %-30s %-20s\n", "ID", "Tên công việc", "Trạng thái");
        for (Task t : tasks) {
            System.out.printf("%-5d %-30s %-20s\n", t.getId(), t.getName(), t.getStatus());
        }
    }
}