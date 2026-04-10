package com.hieu.moviemanager.dao;

import com.hieu.moviemanager.config.DatabaseConfig;
import com.hieu.moviemanager.model.Movie;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MovieDAO {

    // 1. Thêm phim
    public void addMovie(Movie m) throws SQLException {
        String sql = "CALL add_movie(?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             CallableStatement cs = conn.prepareCall(sql)) {
            cs.setString(1, m.getTitle());
            cs.setString(2, m.getDirector());
            cs.setInt(3, m.getYear());
            cs.execute();
        }
    }

    // 2. Hiển thị danh sách
    public List<Movie> listMovies() throws SQLException {
        List<Movie> list = new ArrayList<>();
        String sql = "SELECT * FROM list_movies()";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Movie(
                        rs.getInt("r_id"),
                        rs.getString("r_title"),
                        rs.getString("r_director"),
                        rs.getInt("r_year")
                ));
            }
        }
        return list;
    }

    // 3. Cập nhật phim
    public void updateMovie(Movie m) throws SQLException {
        String sql = "CALL update_movie(?, ?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             CallableStatement cs = conn.prepareCall(sql)) {
            cs.setInt(1, m.getId());
            cs.setString(2, m.getTitle());
            cs.setString(3, m.getDirector());
            cs.setInt(4, m.getYear());
            cs.execute();
        }
    }

    // 4. Xóa phim - Sửa dùng lệnh CALL
    public void deleteMovie(int id) throws SQLException {
        String sql = "CALL delete_movie(?)";
        try (Connection conn = DatabaseConfig.getConnection();
             CallableStatement cs = conn.prepareCall(sql)) {
            cs.setInt(1, id);
            cs.execute();
        }
    }
}