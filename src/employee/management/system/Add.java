package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.awt.event.*;
import java.sql.PreparedStatement;

public class Add extends JFrame implements ActionListener {

    Random ran = new Random();
    int number = ran.nextInt(999999);
    JTextField tfname, tfaddress, tfphone, tfemail, tfsalary, tfdesignation;
    JButton back, add;
    JLabel lblempId;
    JComboBox<String> cbeducation;

    public Add() {
        getContentPane().setBackground(Color.white);
        setLayout(null);

        JLabel heading = new JLabel("Add employee details");
        heading.setBounds(320, 30, 500, 50);
        heading.setFont(new Font("SAN_SERIF", Font.BOLD, 25));
        add(heading);

        JLabel lblname = new JLabel("Name:");
        lblname.setBounds(50, 150, 150, 30);
        lblname.setFont(new Font("serif", Font.PLAIN, 20));
        add(lblname);

        tfname = new JTextField();
        tfname.setBounds(140, 150, 150, 30);
        add(tfname);

        JLabel lblsalary = new JLabel("Salary:");
        lblsalary.setBounds(400, 150, 150, 30);
        lblsalary.setFont(new Font("serif", Font.PLAIN, 20));
        add(lblsalary);

        tfsalary = new JTextField();
        tfsalary.setBounds(500, 150, 150, 30);
        add(tfsalary);

        JLabel lbladdress = new JLabel("Address:");
        lbladdress.setBounds(50, 200, 150, 30);
        lbladdress.setFont(new Font("serif", Font.PLAIN, 20));
        add(lbladdress);

        tfaddress = new JTextField();
        tfaddress.setBounds(140, 200, 150, 30);
        add(tfaddress);

        JLabel lblphone = new JLabel("Phone:");
        lblphone.setBounds(400, 200, 150, 30);
        lblphone.setFont(new Font("serif", Font.PLAIN, 20));
        add(lblphone);

        tfphone = new JTextField();
        tfphone.setBounds(500, 200, 150, 30);
        add(tfphone);

        JLabel lblemail = new JLabel("Email:");
        lblemail.setBounds(50, 250, 150, 30);
        lblemail.setFont(new Font("serif", Font.PLAIN, 20));
        add(lblemail);

        tfemail = new JTextField();
        tfemail.setBounds(140, 250, 150, 30);
        add(tfemail);

        JLabel lbleducation = new JLabel("Education:");
        lbleducation.setBounds(400, 250, 150, 30);
        lbleducation.setFont(new Font("serif", Font.PLAIN, 20));
        add(lbleducation);

        String education[] = {"BCA", "BSCIT", "MSCIT", "BTECH", "MBA"};
        cbeducation = new JComboBox<>(education);
        cbeducation.setBackground(Color.WHITE);
        cbeducation.setBounds(500, 250, 150, 30);
        add(cbeducation);

        JLabel lbldesignaton = new JLabel("Designation:");
        lbldesignaton.setBounds(400, 300, 150, 30);
        lbldesignaton.setFont(new Font("serif", Font.PLAIN, 20));
        add(lbldesignaton);

        tfdesignation = new JTextField();
        tfdesignation.setBounds(500, 300, 150, 30);
        add(tfdesignation);

        JLabel labelempId = new JLabel("Employee Id:");
        labelempId.setBounds(50, 300, 150, 30);
        labelempId.setFont(new Font("serif", Font.PLAIN, 20));
        add(labelempId);

        lblempId = new JLabel("" + number);
        lblempId.setBounds(200, 300, 150, 30);
        lblempId.setFont(new Font("serif", Font.PLAIN, 20));
        add(lblempId);

        back = new JButton("Back");
        back.setBounds(200, 450, 150, 40);
        back.addActionListener(this);
        back.setBackground(Color.black);
        back.setForeground(Color.white);
        add(back);

        add = new JButton("Add Details");
        add.setBounds(400, 450, 150, 40);
        add.addActionListener(this);
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add(add);

        setSize(800, 700);
        setLocation(300, 50);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == add) {
            String name = tfname.getText();
            String salary = tfsalary.getText();
            String address = tfaddress.getText();
            String phone = tfphone.getText();
            String email = tfemail.getText();
            String education = (String) cbeducation.getSelectedItem();
            String designation = tfdesignation.getText();
            String empId = lblempId.getText();

            try {
                Conn conn = new Conn();

                String query = "INSERT INTO employee (empId, name, salary, address, phone, email, education, designation) "
                             + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

                PreparedStatement pst = conn.c.prepareStatement(query);
                pst.setInt(1, Integer.parseInt(empId));       // empId
                pst.setString(2, name);                       // name
                pst.setDouble(3, Double.parseDouble(salary)); // salary
                pst.setString(4, address);                    // address
                pst.setString(5, phone);                      // phone
                pst.setString(6, email);                      // email
                pst.setString(7, education);                  // education
                pst.setString(8, designation);                // designation

                pst.executeUpdate();
                JOptionPane.showMessageDialog(null, "Details added successfully");
                setVisible(false);
                new Home();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            setVisible(false);
            new Home();
        }
    }

    public static void main(String[] args) {
        new Add();
    }
}
