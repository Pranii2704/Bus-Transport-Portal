package DAO;


import model.BusPassUser;
import Util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BusPassUserDAO {

    public boolean register(BusPassUser user) {
        String sql = "INSERT INTO bus_pass_users "
                   + "(username, password, email, route, stop, boarding_time, fee) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getEmail());
            ps.setString(4, user.getRoute());
            ps.setString(5, user.getStop());
            ps.setString(6, user.getBoardingTime());
            ps.setDouble(7, user.getFee());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            // ORA-00001: unique constraint violated (duplicate username)
            if (e.getErrorCode() == 1) {
                return false;
            }
            e.printStackTrace();
            return false;
        }
    }

    public boolean login(String username, String password) {
        String sql = "SELECT id FROM bus_pass_users WHERE username = ? AND password = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<BusPassUser> getAllUsers() {
        List<BusPassUser> list = new ArrayList<>();
        // Password column deliberately excluded for security
        String sql = "SELECT id, username, email, route, stop, boarding_time, fee, created_at "
                   + "FROM bus_pass_users ORDER BY id ASC";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                BusPassUser u = new BusPassUser();
                u.setId(rs.getInt("id"));
                u.setUsername(rs.getString("username"));
                u.setEmail(rs.getString("email"));
                u.setRoute(rs.getString("route"));
                u.setStop(rs.getString("stop"));
                u.setBoardingTime(rs.getString("boarding_time"));
                u.setFee(rs.getDouble("fee"));
                u.setCreatedAt(rs.getTimestamp("created_at"));
                list.add(u);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}