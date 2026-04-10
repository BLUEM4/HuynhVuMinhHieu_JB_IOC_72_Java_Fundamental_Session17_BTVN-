package com.hieu.todolist.dao;

import com.hieu.todolist.config.DatabaseConfig;
import com.hieu.todolist.model.Task;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TaskDAO {

    // 1. Thêm công việc
    public void addTask(String name, String status) throws SQLException {
        try (Connection conn = DatabaseConfig.getConnection();
             CallableStatement cs = conn.prepareCall("CALL add_task(?, ?)")) {
            cs.setString(1, name);
            cs.setString(2, status);
            cs.execute();
        }
    }

    // 2. Liệt kê toàn bộ công việc
    public List<Task> listTasks() throws SQLException {
        List<Task> list = new ArrayList<>();
        try (Connection conn = DatabaseConfig.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM list_tasks()")) {
            while (rs.next()) {
                list.add(new Task(
                        rs.getInt("r_id"),
                        rs.getString("r_name"),
                        rs.getString("r_status")
                ));
            }
        }
        return list;
    }

    // 3. Cập nhật trạng thái
    public void updateTaskStatus(int taskId, String status) throws SQLException {
        try (Connection conn = DatabaseConfig.getConnection();
             CallableStatement cs = conn.prepareCall("CALL update_task_status(?, ?)")) {
            cs.setInt(1, taskId);
            cs.setString(2, status);
            cs.execute();
        }
    }

    // 4. Xóa công việc
    public void deleteTask(int taskId) throws SQLException {
        try (Connection conn = DatabaseConfig.getConnection();
             CallableStatement cs = conn.prepareCall("CALL delete_task(?)")) {
            cs.setInt(1, taskId);
            cs.execute();
        }
    }

    // 5. Tìm kiếm công việc
    public List<Task> searchTask(String name) throws SQLException {
        List<Task> list = new ArrayList<>();
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM search_task_by_name(?)")) {
            ps.setString(1, name);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Task(
                            rs.getInt("r_id"),
                            rs.getString("r_name"),
                            rs.getString("r_status")
                    ));
                }
            }
        }
        return list;
    }

    // 6. Thống kê công việc
    public void taskStatistics() throws SQLException {
        try (Connection conn = DatabaseConfig.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM task_statistics()")) {
            System.out.println("\n--- THỐNG KÊ CÔNG VIỆC ---");
            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                System.out.println(rs.getString("r_status") + ": " + rs.getInt("r_count") + " công việc");
            }
            if (!hasData) System.out.println("Chưa có dữ liệu thống kê.");
        }
    }
}