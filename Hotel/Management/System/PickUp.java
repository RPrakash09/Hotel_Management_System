package Hotel.Management.System;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PickUp extends JFrame {
    PickUp(){

        JPanel panel = new JPanel();
        panel.setBounds(5,5,790,590);
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel);

        JLabel pus = new JLabel("Pick Up Service");
        pus.setBounds(340,11,160,25);
        pus.setForeground(Color.WHITE);
        pus.setFont(new Font("Tahoma",Font.BOLD,20));
        panel.add(pus);

        JLabel TOC = new JLabel("Type of Car");
        TOC.setBounds(32,97,89,20);
        TOC.setForeground(Color.WHITE);
        TOC.setFont(new Font("Tahoma",Font.PLAIN,14));
        panel.add(TOC);


        Choice c = new Choice();
        c.setBounds(123,94,150,25);
        panel.add(c);

        try{
            Main C = new Main();
            ResultSet resultSet = C.statement.executeQuery("select * from driver");
            while(resultSet.next()){
                c.add(resultSet.getString("carname"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }



        JTable table = new JTable();
        table.setBounds(10,233,800,250);
        table.setBackground(new Color(3,45,48));
        table.setForeground(Color.WHITE);
        panel.add(table);

        try{
            Main C = new Main();
            String q = "select * from driver";
            ResultSet resultSet = C.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        } catch (SQLException e) {
            e.printStackTrace();
        }


        JLabel name = new JLabel("Name");
        name.setBounds(14,208,46,20);
        name.setForeground(Color.WHITE);
        name.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(name);

        JLabel age = new JLabel("Age");
        age.setBounds(130,208,46,20);
        age.setForeground(Color.WHITE);
        age.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(age);

        JLabel gender = new JLabel("Gender");
        gender.setBounds(240,208,86,20);
        gender.setForeground(Color.WHITE);
        gender.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(gender);

        JLabel company = new JLabel("Company");
        company.setBounds(355,208,86,20);
        company.setForeground(Color.WHITE);
        company.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(company);


        JLabel carname = new JLabel("Carname");
        carname.setBounds(470,208,86,20);
        carname.setForeground(Color.WHITE);
        carname.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(carname);


        JLabel available = new JLabel("Available");
        available.setBounds(585,208,86,20);
        available.setForeground(Color.WHITE);
        available.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(available);


        JLabel location = new JLabel("Location");
        location.setBounds(700,208,86,20);
        location.setForeground(Color.WHITE);
        location.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(location);


        JButton display = new JButton("Display");
        display.setBounds(200,500,120,30);
        display.setForeground(Color.WHITE);
        display.setBackground(Color.BLACK);
        panel.add(display);
        display.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String q = "select * from driver where carname = '"+c.getSelectedItem()+"'";
                try{
                    Main c = new Main();
                    ResultSet resultSet = c.statement.executeQuery(q);
                    table.setModel(DbUtils.resultSetToTableModel(resultSet));

                } catch (Exception E) {
                    E.printStackTrace();
                }
            }
        });


        JButton back = new JButton("Back");
        back.setBounds(420,500,120,30);
        back.setForeground(Color.WHITE);
        back.setBackground(Color.BLACK);
        panel.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });




        setUndecorated(true);
        setLayout(null);
        setLocation(500,100);
        setSize(800,600);
        setVisible(true);
    }
    public static void main(String[] args) {
        new PickUp();
    }
}
