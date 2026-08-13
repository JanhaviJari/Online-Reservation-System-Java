package com.reservation;

import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Random;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javax.swing.table.DefaultTableModel;
import java.io.FileWriter;
import java.io.PrintWriter;
import javax.swing.ImageIcon;

public class ReservationForm extends JFrame
        implements FocusListener, ActionListener {
	
	
	
	JLabel lblPassenger, lblTrainNo, lblTrainName,
    lblClass, lblDate, lblSource,
    lblDestination, lblCount,
    lblSearchPNR;

	JTextField txtPassenger, txtTrainNo,
    txtTrainName, txtDate,
    txtSource, txtDestination,
    txtSearchPNR;

    JComboBox<String> cmbClass;

    JButton btnBook, btnCancelForm,
    btnLogout, btnSearch,
    btnReceipt;

    JTable table;
    DefaultTableModel model;

    public ReservationForm() {

        setTitle("Online Reservation System");
        setSize(850, 550);
        setLayout(null);
        getContentPane().setBackground(
                new java.awt.Color(240,248,255));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Heading
        JLabel heading =
                new JLabel("ONLINE RESERVATION SYSTEM");

        heading.setBounds(180, 10, 400, 30);

        heading.setFont(
                new java.awt.Font(
                        "Arial",
                        java.awt.Font.BOLD,
                        24));
        heading.setForeground(
                new java.awt.Color(0,70,140));

        add(heading);

        lblPassenger = new JLabel("Passenger Name:");
        lblPassenger.setBounds(50, 80, 120, 25);
        add(lblPassenger);

        txtPassenger = new JTextField();
        txtPassenger.setBounds(200, 80, 200, 25);
        add(txtPassenger);

        lblTrainNo = new JLabel("Train Number:");
        lblTrainNo.setBounds(50, 130, 120, 25);
        add(lblTrainNo);

        txtTrainNo = new JTextField();
        txtTrainNo.setBounds(200, 130, 200, 25);
        txtTrainNo.addFocusListener(this);
        add(txtTrainNo);

        lblTrainName = new JLabel("Train Name:");
        lblTrainName.setBounds(50, 180, 120, 25);
        add(lblTrainName);

        txtTrainName = new JTextField();
        txtTrainName.setBounds(200, 180, 200, 25);
        txtTrainName.setEditable(false);
        add(txtTrainName);

        lblClass = new JLabel("Class Type:");
        lblClass.setBounds(50, 230, 120, 25);
        add(lblClass);
        
        lblCount = new JLabel("Total Reservations: 0");

        lblCount.setBounds(
                500,
                40,
                200,
                25);

        add(lblCount);
        
        lblSearchPNR =
                new JLabel("Search PNR:");

        lblSearchPNR.setBounds(
                430,
                350,
                100,
                25);

        add(lblSearchPNR);

        txtSearchPNR =
                new JTextField();

        txtSearchPNR.setBounds(
                520,
                350,
                120,
                25);

        add(txtSearchPNR);

        btnSearch =
                new JButton("Search");

        btnSearch.setBounds(
                650,
                350,
                90,
                25);

        btnSearch.addActionListener(this);

        add(btnSearch);
        btnSearch.setBackground(
                new java.awt.Color(255,143,0));

        btnSearch.setForeground(
                java.awt.Color.WHITE);

        String classes[] = {
                "First AC",
                "Second AC",
                "Third AC",
                "Sleeper"
        };

        cmbClass = new JComboBox<>(classes);
        cmbClass.setBounds(200, 230, 200, 25);
        add(cmbClass);

        lblDate = new JLabel("Journey Date:");
        lblDate.setBounds(50, 280, 120, 25);
        add(lblDate);

        txtDate = new JTextField();

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");

        txtDate.setText(
                LocalDate.now().format(formatter));

        txtDate.setBounds(200, 280, 200, 25);
        add(txtDate);

        lblSource = new JLabel("Source:");
        lblSource.setBounds(50, 330, 120, 25);
        add(lblSource);

        txtSource = new JTextField();
        txtSource.setBounds(200, 330, 200, 25);
        add(txtSource);

        lblDestination = new JLabel("Destination:");
        lblDestination.setBounds(50, 380, 120, 25);
        add(lblDestination);

        txtDestination = new JTextField();
        txtDestination.setBounds(200, 380, 200, 25);
        add(txtDestination);

        btnLogout = new JButton("Logout");
        btnLogout.setBounds(30, 430, 120, 30);
        btnLogout.addActionListener(this);
        add(btnLogout);
        btnLogout.setBackground(
                new java.awt.Color(97,97,97));

        btnLogout.setForeground(
                java.awt.Color.WHITE);

        btnBook = new JButton("Book Ticket");
        btnBook.setBounds(220, 430, 150, 30);
        btnBook.addActionListener(this);
        add(btnBook);
        btnBook.setBackground(
                new java.awt.Color(46,125,50));

        btnBook.setForeground(
                java.awt.Color.WHITE);

        btnCancelForm = new JButton("Cancellation Form");
        btnCancelForm.setBounds(420, 430, 180, 30);
        btnCancelForm.addActionListener(this);
        add(btnCancelForm);
        btnCancelForm.setBackground(
                new java.awt.Color(211,47,47));

        btnCancelForm.setForeground(
                java.awt.Color.WHITE);
        
        btnReceipt = new JButton("Generate Receipt");

        btnReceipt.setBounds(
                620,
                430,
                170,
                30);

        btnReceipt.addActionListener(this);

        add(btnReceipt);
        btnReceipt.setBackground(
                new java.awt.Color(25,118,210));

        btnReceipt.setForeground(
                java.awt.Color.WHITE);
        
        String columns[] = {
                "PNR",
                "Passenger",
                "Train",
                "Source",
                "Destination"
        };

        model = new DefaultTableModel(columns, 0);

        table = new JTable(model);

        JScrollPane tableScroll =
                new JScrollPane(table);

        tableScroll.setBounds(
                430,
                80,
                280,
                250);

        add(tableScroll);

        loadReservations();
        updateReservationCount();

        setVisible(true);
    }

    private void updateReservationCount() {

        try {

            Connection con =
                    DBConnection.getConnection();

            Statement stmt =
                    con.createStatement();

            ResultSet rs =
                    stmt.executeQuery(
                    "SELECT COUNT(*) FROM reservations");

            if(rs.next()) {

                lblCount.setText(
                        "Total Reservations: "
                        + rs.getInt(1));
            }

            con.close();

        } catch(Exception e) {

            e.printStackTrace();
        }
    }
    
    private void searchReservation() {

        String pnr =
                txtSearchPNR.getText();

        if(pnr.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Enter PNR");

            return;
        }

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * FROM reservations WHERE pnr=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, pnr);

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next()) {

                JOptionPane.showMessageDialog(
                        this,

                        "PNR: "
                        + rs.getString("pnr")

                        + "\nPassenger: "
                        + rs.getString("passenger_name")

                        + "\nTrain: "
                        + rs.getString("train_name")

                        + "\nSource: "
                        + rs.getString("source_station")

                        + "\nDestination: "
                        + rs.getString("destination_station")

                        + "\nDate: "
                        + rs.getString("journey_date")
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "PNR Not Found");
            }

            con.close();

        } catch(Exception e) {

            e.printStackTrace();
        }
    }
    
    private void generateReceipt() {

        try {

            String passenger =
                    txtPassenger.getText();

            String trainNo =
                    txtTrainNo.getText();

            String trainName =
                    txtTrainName.getText();

            String classType =
                    cmbClass.getSelectedItem().toString();

            String date =
                    txtDate.getText();

            String source =
                    txtSource.getText();

            String destination =
                    txtDestination.getText();

            if(passenger.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Book or enter details first");

                return;
            }

            String fileName =
                    "Receipt_" +
                    passenger +
                    ".txt";

            PrintWriter pw =
                    new PrintWriter(
                            new FileWriter(fileName));

            pw.println(
                    "================================");

            pw.println(
                    "ONLINE RESERVATION RECEIPT");

            pw.println(
                    "================================");

            pw.println(
                    "Passenger Name : "
                    + passenger);

            pw.println(
                    "Train Number   : "
                    + trainNo);

            pw.println(
                    "Train Name     : "
                    + trainName);

            pw.println(
                    "Class Type     : "
                    + classType);

            pw.println(
                    "Journey Date   : "
                    + date);

            pw.println(
                    "Source         : "
                    + source);

            pw.println(
                    "Destination    : "
                    + destination);

            pw.println(
                    "================================");

            pw.close();

            JOptionPane.showMessageDialog(
                    this,
                    "Receipt Saved Successfully\n\n"
                    + fileName);

        } catch(Exception e) {

            e.printStackTrace();
        }
    }
    
    @Override
    public void focusGained(FocusEvent e) {
    }

    @Override
    public void focusLost(FocusEvent e) {

        try {

            int trainNo =
                    Integer.parseInt(txtTrainNo.getText());

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "SELECT train_name FROM trains WHERE train_no=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, trainNo);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                txtTrainName.setText(
                        rs.getString("train_name"));

            } else {

                txtTrainName.setText("Not Found");
            }

            con.close();

        } catch (Exception ex) {

            txtTrainName.setText("");
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnLogout) {

            new LoginForm();
            dispose();
            return;
        }

        if (e.getSource() == btnCancelForm) {

            new CancellationForm();
            dispose();
            return;
        }

        String passenger = txtPassenger.getText();
        String trainNoText = txtTrainNo.getText();
        String trainName = txtTrainName.getText();
        String classType = cmbClass.getSelectedItem().toString();
        String date = txtDate.getText();
        String source = txtSource.getText();
        String destination = txtDestination.getText();

        // Validation
        if (passenger.isEmpty() ||
                trainNoText.isEmpty() ||
                trainName.isEmpty() ||
                date.isEmpty() ||
                source.isEmpty() ||
                destination.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill all fields");

            return;
        }

        if (source.equalsIgnoreCase(destination)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Source and Destination cannot be same");

            return;
        }

        if (!date.matches("\\d{2}-\\d{2}-\\d{4}")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Date format should be DD-MM-YYYY");

            return;
        }

        try {

            int trainNo =
                    Integer.parseInt(trainNoText);

            Random r = new Random();

            String pnr =
                    "PNR" +
                    (100000 + r.nextInt(900000));

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "INSERT INTO reservations VALUES(?,?,?,?,?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, pnr);
            ps.setString(2, passenger);
            ps.setInt(3, trainNo);
            ps.setString(4, trainName);
            ps.setString(5, classType);
            ps.setString(6, date);
            ps.setString(7, source);
            ps.setString(8, destination);

            ps.executeUpdate();
            
            if(e.getSource() == btnSearch) {

                searchReservation();

                return;
            }
            
            if(e.getSource() == btnReceipt) {

                generateReceipt();

                return;
            }

            JOptionPane.showMessageDialog(
                    this,
                    "Booking Successful\n\n" +
                            "PNR: " + pnr +
                            "\nPassenger: " + passenger +
                            "\nTrain: " + trainName +
                            "\nFrom: " + source +
                            "\nTo: " + destination);

            clearFields();
            
            loadReservations();
            
            updateReservationCount();

            txtDate.setText(
                    LocalDate.now().format(
                            DateTimeFormatter.ofPattern("dd-MM-yyyy")));

            con.close();

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Train Number must be numeric");

        } catch (Exception ex) {

            ex.printStackTrace();
        }
    }

    private void clearFields() {

        txtPassenger.setText("");
        txtTrainNo.setText("");
        txtTrainName.setText("");
        txtSource.setText("");
        txtDestination.setText("");
    }

    private void loadReservations() {

        try {

            model.setRowCount(0);

            Connection con =
                    DBConnection.getConnection();

            Statement stmt =
                    con.createStatement();

            ResultSet rs =
                    stmt.executeQuery(
                            "SELECT * FROM reservations");

            while (rs.next()) {

                model.addRow(
                        new Object[] {

                                rs.getString("pnr"),

                                rs.getString("passenger_name"),

                                rs.getString("train_name"),

                                rs.getString("source_station"),

                                rs.getString("destination_station")
                        });
            }

            con.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
    public static void main(String[] args) {

        new ReservationForm();
    }
}