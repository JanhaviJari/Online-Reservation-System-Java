package com.reservation;

import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class CancellationForm extends JFrame implements ActionListener {

    JLabel lblPNR, lblDetails;

    JTextField txtPNR;

    JTextArea txtDetails;

    JButton btnFetch, btnCancel, btnBack;

    public CancellationForm() {

        setTitle("Cancellation Form");

        setSize(600, 400);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        lblPNR = new JLabel("Enter PNR:");
        lblPNR.setBounds(50, 30, 100, 25);
        add(lblPNR);

        txtPNR = new JTextField();
        txtPNR.setBounds(150, 30, 200, 25);
        add(txtPNR);

        btnFetch = new JButton("Fetch");
        btnFetch.setBounds(380, 30, 100, 25);
        btnFetch.addActionListener(this);
        add(btnFetch);

        lblDetails = new JLabel("Booking Details:");
        lblDetails.setBounds(50, 80, 120, 25);
        add(lblDetails);

        txtDetails = new JTextArea();
        txtDetails.setEditable(false);

        JScrollPane scroll = new JScrollPane(txtDetails);
        scroll.setBounds(50, 110, 500, 180);
        add(scroll);

        btnCancel = new JButton("Cancel Booking");
        btnCancel.setBounds(220, 310, 150, 30);
        btnCancel.addActionListener(this);
        add(btnCancel);
        
        btnBack = new JButton("Back");
        btnBack.setBounds(400,310,100,30);
        btnBack.addActionListener(this);
        add(btnBack);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnFetch) {
            fetchBooking();
        }

        if (e.getSource() == btnCancel) {
            cancelBooking();
        }
        if(e.getSource() == btnBack) {

            new ReservationForm();
            dispose();
        }
    }

    private void fetchBooking() {

        String pnr = txtPNR.getText();

        if (pnr.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter PNR Number");
            return;
        }

        try {

            Connection con = DBConnection.getConnection();

            String sql =
                    "SELECT * FROM reservations WHERE pnr=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, pnr);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                txtDetails.setText(
                        "PNR: " + rs.getString("pnr") +
                        "\nPassenger: " + rs.getString("passenger_name") +
                        "\nTrain No: " + rs.getInt("train_no") +
                        "\nTrain Name: " + rs.getString("train_name") +
                        "\nClass: " + rs.getString("class_type") +
                        "\nJourney Date: " + rs.getString("journey_date") +
                        "\nSource: " + rs.getString("source_station") +
                        "\nDestination: " + rs.getString("destination_station"));

            } else {

                txtDetails.setText("");

                JOptionPane.showMessageDialog(this,
                        "PNR Not Found");
            }
            new ReservationForm();
            dispose();

            con.close();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void cancelBooking() {

        String pnr = txtPNR.getText();

        if (pnr.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter PNR Number");
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to cancel this reservation?",
                "Confirm Cancellation",
                JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {

            try {

                Connection con = DBConnection.getConnection();

                String sql =
                        "DELETE FROM reservations WHERE pnr=?";

                PreparedStatement ps =
                        con.prepareStatement(sql);

                ps.setString(1, pnr);

                int rows = ps.executeUpdate();

                if (rows > 0) {

                    JOptionPane.showMessageDialog(this,
                            "Reservation Cancelled Successfully");

                    txtPNR.setText("");
                    txtDetails.setText("");

                } else {

                    JOptionPane.showMessageDialog(this,
                            "PNR Not Found");
                }

                con.close();

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        new CancellationForm();
    }
}