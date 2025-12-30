package Hotel.Management.System;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class CustomerInfo extends JFrame {
    CustomerInfo (){


        JPanel panel = new JPanel();
        panel.setBounds(5,5,890,590);
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel);

        JTable table = new JTable();
        table.setBounds(10,40,900,450);
        table.setBackground(new Color(3,45,48));
        table.setForeground(Color.WHITE);
        panel.add(table);


        try{
            Main c = new Main();
            String q = "select * from customer";
            ResultSet resultSet = c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
        }catch (Exception e){
            e.printStackTrace();
        }


        JLabel id = new JLabel("ID");
        id.setBounds(16,11,46,14);
        id.setForeground(Color.WHITE);
        id.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(id);

        JLabel AN = new JLabel("Aadhar No.");
        AN.setBounds(126,11,96,14);
        AN.setForeground(Color.WHITE);
        AN.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(AN);


        JLabel name = new JLabel("Name");
        name.setBounds(236,11,76,14);
        name.setForeground(Color.WHITE);
        name.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(name);


        JLabel gender = new JLabel("Gender");
        gender.setBounds(346,11,76,14);
        gender.setForeground(Color.WHITE);
        gender.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(gender);


        JLabel country = new JLabel("Country");
        country.setBounds(464,11,76,14);
        country.setForeground(Color.WHITE);
        country.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(country);

        JLabel Rn = new JLabel("Room No.");
        Rn.setBounds(574,11,76,14);
        Rn.setForeground(Color.WHITE);
        Rn.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(Rn);

        JLabel CT = new JLabel("CheckInTime");
        CT.setBounds(684,11,120,14);
        CT.setForeground(Color.WHITE);
        CT.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(CT);

        JLabel deposit = new JLabel("Deposit");
        deposit.setBounds(800,11,120,14);
        deposit.setForeground(Color.WHITE);
        deposit.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(deposit);


        JButton back = new JButton("Back");
        back.setBounds(400,510,120,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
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
        setSize(900,600);
        setVisible(true);
    }
    public static void main(String[] args) {
        new CustomerInfo();
    }
}
