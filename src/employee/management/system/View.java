package employee.management.system;
import java.awt.*;
import javax.swing.*;
import net.proteanit.sql.DbUtils;
import java.sql.*;
import java.awt.event.*;

public class View extends JFrame implements ActionListener {
    JTable table;
    Choice cempId;
    JButton search,update,remove,back;
    public View() {
       getContentPane().setBackground(Color.WHITE);
       setLayout(null);
        
        JLabel searchlbl = new JLabel("Search by empId");
        searchlbl.setBounds(20,20,150,20);
        add(searchlbl);
        
        cempId = new Choice();
        cempId.setBounds(180,20,150,20);
        add(cempId);
        
        try{
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from employee");
            while(rs.next()){
                cempId.add(rs.getString("empId"));
            }
        } catch(Exception e){
            e.printStackTrace();
        }

        table = new JTable();
        try{
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from employee");
            table.setModel(DbUtils.resultSetToTableModel(rs));
       
        } catch(Exception e){
            e.printStackTrace();
        }

        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(0,100,900,600);
        add(jsp);
        
        search = new JButton("Search");
        search.setBounds(20,70,80,20);
        search.addActionListener(this);
        add(search);

        update = new JButton("Update");
        update.setBounds(120,70,80,20);
        update.addActionListener(this);
        add(update);
        
        back = new JButton("Back");
        back.setBounds(220,70,80,20);
        back.addActionListener(this);
        add(back);
        
        
        setSize(900,700);
        setLocation(300, 100);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == search){
            String query = "select * from employee where empId = '"+cempId.getSelectedItem()+"'";
            try{
                Conn c = new Conn();
                ResultSet rs = c.s.executeQuery(query);
                table.setModel(DbUtils.resultSetToTableModel(rs));
            }catch(Exception e){
                e.printStackTrace();
            }
        } else if(ae.getSource() == update){
            setVisible(false);
            new Update(cempId.getSelectedItem());
        }  else{
              setVisible(false);
              new Home();
        }
    }
    
    public static void main(String[] args) {
        new View();
        
    }
}
