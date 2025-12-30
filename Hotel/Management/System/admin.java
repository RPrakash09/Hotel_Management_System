package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayDeque;

public class admin extends JFrame implements ActionListener {
    JButton add_Employee, add_Room, add_Drivers, logout, back;
    admin(){

        add_Employee = new JButton("ADD EMPLOYEE");
        add_Employee.setBounds(250, 230, 200,30);
        add_Employee.setBackground(Color.WHITE);
        add_Employee.setForeground(Color.BLACK);
        add_Employee.setFont(new Font("Tahoma", Font.BOLD,15));
        add_Employee.addActionListener(this);
        add(add_Employee);


        add_Room = new JButton("ADD ROOM");
        add_Room.setBounds(250, 380, 200,30);
        add_Room.setBackground(Color.WHITE);
        add_Room.setForeground(Color.BLACK);
        add_Room.setFont(new Font("Tahoma", Font.BOLD,15));
        add_Room.addActionListener(this);
        add(add_Room);


        add_Drivers = new JButton("ADD DRIVER");
        add_Drivers.setBounds(250, 530, 200,30);
        add_Drivers.setBackground(Color.WHITE);
        add_Drivers.setForeground(Color.BLACK);
        add_Drivers.setFont(new Font("Tahoma", Font.BOLD,15));
        add_Drivers.addActionListener(this);
        add(add_Drivers);

        logout = new JButton("Logout");
        logout.setBounds(40,720,95,30);
        logout.setBackground(Color.BLACK);
        logout.setForeground(Color.WHITE);
        logout.setFont(new Font("Tahoma", Font.BOLD,15));
        logout.addActionListener(this);
        add(logout);

        back = new JButton("Back");
        back.setBounds(160,720,95,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Tahoma", Font.BOLD,15));
        back.addActionListener(this);
        add(back);


        ImageIcon l1 = new ImageIcon(ClassLoader.getSystemResource("icon/employees.png"));
        Image l11 = l1.getImage().getScaledInstance(120,120,Image.SCALE_DEFAULT);
        ImageIcon imageIcon = new ImageIcon(l11);
        JLabel label = new JLabel(imageIcon);
        label.setBounds(70,180,120,120);
        add(label);


        ImageIcon l2 = new ImageIcon(ClassLoader.getSystemResource("icon/room.png"));
        Image l12 = l2.getImage().getScaledInstance(120,120,Image.SCALE_DEFAULT);
        ImageIcon imageIcon1 = new ImageIcon(l12);
        JLabel label1 = new JLabel(imageIcon1);
        label1.setBounds(70,340,120,120);
        add(label1);

        ImageIcon l3 = new ImageIcon(ClassLoader.getSystemResource("icon/driver.png"));
        Image l13 = l3.getImage().getScaledInstance(120,120,Image.SCALE_DEFAULT);
        ImageIcon imageIcon2 = new ImageIcon(l13);
        JLabel label2 = new JLabel(imageIcon2);
        label2.setBounds(70,500,120,120);
        add(label2);


        ImageIcon l4 = new ImageIcon(ClassLoader.getSystemResource("icon/login.gif"));
        Image l14 = l4.getImage().getScaledInstance(400,400,Image.SCALE_DEFAULT);
        ImageIcon imageIcon3 = new ImageIcon(l14);
        JLabel label3 = new JLabel(imageIcon3);
        label3.setBounds(1000,250,400,400); // y 250 chutiye ne krwaya hai pr mereko 200 sahi laga check once
        add(label3);


        getContentPane().setBackground(new Color(3,45,48));
        setLayout(null);
        setSize(1950,1090);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==add_Employee){
            new AddEmployee();
        } else if (e.getSource()==add_Room) {
            new AddRoom();
        }else if (e.getSource()==add_Drivers){
            new addDriver();
        } else if (e.getSource()==logout) {
            System.exit(404);
        } else if (e.getSource()==back) {
            new Dashboard();
            setVisible(false); // this.setVisible(false) v likh sakte hai
        }
    }

    public static void main(String[] args) {
        new admin();
    }
}
