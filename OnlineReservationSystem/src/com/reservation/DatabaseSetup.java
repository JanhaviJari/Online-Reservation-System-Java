package com.reservation;

import java.sql.Connection;
import java.sql.Statement;

public class DatabaseSetup {

    public static void main(String[] args) {

        try {
            Connection con = DBConnection.getConnection();

            Statement stmt = con.createStatement();

            // Users table
            stmt.execute(
                "CREATE TABLE IF NOT EXISTS users (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "username TEXT," +
                "password TEXT)"
            );

            // Trains table
            stmt.execute(
                "CREATE TABLE IF NOT EXISTS trains (" +
                "train_no INTEGER PRIMARY KEY," +
                "train_name TEXT)"
            );

            // Reservations table
            stmt.execute(
                "CREATE TABLE IF NOT EXISTS reservations (" +
                "pnr TEXT PRIMARY KEY," +
                "passenger_name TEXT," +
                "train_no INTEGER," +
                "train_name TEXT," +
                "class_type TEXT," +
                "journey_date TEXT," +
                "source_station TEXT," +
                "destination_station TEXT)"
            );

            System.out.println("Tables Created Successfully!");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}