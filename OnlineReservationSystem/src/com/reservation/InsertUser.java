package com.reservation;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class InsertUser {

    public static void main(String[] args) {

        try {
            Connection con = DBConnection.getConnection();

            String sql =
                "INSERT INTO users(username,password) VALUES(?,?)";

            PreparedStatement ps =
                con.prepareStatement(sql);

            ps.setString(1, "admin");
            ps.setString(2, "1234");

            ps.executeUpdate();

            System.out.println("User Added!");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}