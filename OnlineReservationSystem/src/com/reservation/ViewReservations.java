package com.reservation;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ViewReservations {

    public static void main(String[] args) {

        try {

            Connection con = DBConnection.getConnection();

            Statement stmt = con.createStatement();

            ResultSet rs =
                    stmt.executeQuery("SELECT * FROM reservations");

            System.out.println("===== RESERVATIONS =====");

            while(rs.next()) {

                System.out.println(
                        "PNR: " + rs.getString("pnr"));

                System.out.println(
                        "Passenger: " +
                        rs.getString("passenger_name"));

                System.out.println(
                        "Train No: " +
                        rs.getInt("train_no"));

                System.out.println(
                        "Train Name: " +
                        rs.getString("train_name"));

                System.out.println(
                        "Class: " +
                        rs.getString("class_type"));

                System.out.println(
                        "Date: " +
                        rs.getString("journey_date"));

                System.out.println(
                        "Source: " +
                        rs.getString("source_station"));

                System.out.println(
                        "Destination: " +
                        rs.getString("destination_station"));

                System.out.println(
                        "----------------------------");
            }

            con.close();

        } catch(Exception e) {

            e.printStackTrace();
        }
    }
}