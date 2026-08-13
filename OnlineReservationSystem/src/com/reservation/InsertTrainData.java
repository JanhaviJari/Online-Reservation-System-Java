package com.reservation;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class InsertTrainData {

    public static void main(String[] args) {

        try {
            Connection con = DBConnection.getConnection();

            String sql =
                "INSERT INTO trains(train_no,train_name) VALUES(?,?)";

            PreparedStatement ps =
                con.prepareStatement(sql);

            ps.setInt(1, 101);
            ps.setString(2, "Rajdhani Express");
            ps.executeUpdate();

            ps.setInt(1, 102);
            ps.setString(2, "Shatabdi Express");
            ps.executeUpdate();

            ps.setInt(1, 103);
            ps.setString(2, "Duronto Express");
            ps.executeUpdate();

            System.out.println("Train Data Added!");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}