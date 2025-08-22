package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.*;
import java.sql.*;

public class Update extends JFrame implements ActionListener{

    JTextField tfeducation,tfaddress,tfphone,tfemail,tfsalary,tfdesignation;
    JButton back,add;
    JLabel lblempId;
    String empId;

    public Update(String empId){
        this.empId = empId;
        getContentPane().setBackground(Color.white);
        setLayout(null);

        JLabel heading = new JLabel("Update employee details");
        heading.setBounds(320,30,500,50);
        heading.setFont(new Font("SAN_SERIF",Font.BOLD,25));
        add(heading);

        JLabel lblname = new JLabel("Name:");
        lblname.setBounds(50,150,150,30);
        lblname.setFont(new Font("serif",Font.PLAIN,20));
        add(lblname);

        JLabel labelname = new JLabel();
        labelname.setBounds(140,150,150,30);
        add(labelname);

        JLabel lblsalary = new JLabel("Salary:");
        lblsalary.setBounds(400,150,150,30);
        lblsalary.setFont(new Font("serif",Font.PLAIN,20));
        add(lblsalary);

        tfsalary = new JTextField();
        tfsalary.setBounds(500,150,150,30);
        add(tfsalary);

        JLabel lbladdress = new JLabel("Address:");
        lbladdress.setBounds(50,200,150,30);
        lbladdress.setFont(new Font("serif",Font.PLAIN,20));
        add(lbladdress);

        tfaddress = new JTextField();
        tfaddress.setBounds(140,200,150,30);
        add(tfaddress);
        
        JLabel lblphone = new JLabel("Phone:");
        lblphone.setBounds(400,200,150,30);
        lblphone.setFont(new Font("serif",Font.PLAIN,20));
        add(lblphone);

        tfphone = new JTextField();
        tfphone.setBounds(500,200,150,30);
        add(tfphone);

        JLabel lblemail = new JLabel("Email:");
        lblemail.setBounds(50,250,150,30);
        lblemail.setFont(new Font("serif",Font.PLAIN,20));
        add(lblemail);

       tfemail = new JTextField();
        tfemail.setBounds(140,250,150,30);
        add(tfemail);

        JLabel lbleducation = new JLabel("Education:");
        lbleducation.setBounds(400,250,150,30);
        lbleducation.setFont(new Font("serif",Font.PLAIN,20));
        add(lbleducation);

        
        tfeducation = new JTextField();
        tfeducation.setBackground(Color.WHITE);
        tfeducation.setBounds(500,250,150,30);
        add(tfeducation);

        JLabel lbldesignaton = new JLabel("Designation:");
        lbldesignaton.setBounds(400,300,150,30);
        lbldesignaton.setFont(new Font("serif",Font.PLAIN,20));
        add(lbldesignaton);

        tfdesignation = new JTextField();
        tfdesignation.setBounds(500,300,150,30);
        add(tfdesignation);

        JLabel labelempId = new JLabel("Employee Id:");
        labelempId.setBounds(50,300,150,30);
        labelempId.setFont(new Font("serif",Font.PLAIN,20));
        add(labelempId);

        lblempId = new JLabel();
        lblempId.setBounds(200,300,150,30);
        lblempId.setFont(new Font("serif",Font.PLAIN,20));
        add(lblempId);
        
        try{
            Conn c = new Conn();
            String query = "select * from employee where empId = '"+empId+"'";
            ResultSet rs = c.s.executeQuery(query);
            while(rs.next()){
                lblname.setText(rs.getString("name"));
                tfaddress.setText(rs.getString("address"));
                tfsalary.setText(rs.getString("salary"));
                tfphone.setText(rs.getString("phone"));
                tfemail.setText(rs.getString("email"));
                tfeducation.setText(rs.getString("education"));
                lblempId.setText(rs.getString("empId"));
                tfdesignation.setText(rs.getString("designation"));
                
                
            }
        }catch(Exception e){
            e.printStackTrace();
        }

        back = new JButton("Back");
        back.setBounds(200, 450, 150, 40);
        back.addActionListener(this);
        back.setBackground(Color.black);
        back.setForeground(Color.white);
        add(back);
        
        add = new JButton("Update Details");
        add.setBounds(400, 450, 150, 40);
        add.addActionListener(this);
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add(add);

        

        setSize(800,700);
        setLocation(300, 50);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == add){
            String salary = tfsalary.getText();
            String address = tfaddress.getText();
            String phone = tfphone.getText();
            String email = tfemail.getText();
            String education =  tfeducation.getText();
            String designation = tfdesignation.getText();
            
            try{
                Conn conn = new Conn();
                String query = "update employee set salary = '"+salary+"',address = '"+address+"',phone = '"+phone+"',email = '"+email+"',education = '"+education+"',designation = '"+designation+"' where empId = '"+empId+"' ";
                conn.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null,"Details updated successfully");
                setVisible(false);
                new Home();
            } catch(Exception e) {
                e.printStackTrace();
            }
        } else {
            setVisible(false);
            new Home();
        }
    }
    public static void main(String[] args) {
        new Update("");
    }
}
