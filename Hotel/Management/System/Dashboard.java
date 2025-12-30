package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Dashboard extends JFrame implements ActionListener {
    JButton add,rec;
    Dashboard(){
        super("Hotel Management System");

        rec = new JButton("RECEPTION");
        rec.setBounds(425, 510,140,30);
        rec.setFont(new Font("Tahoma", Font.BOLD,15));
        rec.setBackground(new Color(255, 98,0));
        rec.setForeground(Color.WHITE);
        rec.addActionListener(this);
        add(rec);

        add = new JButton("ADMIN");
        add.setBounds(880, 510,140,30);
        add.setFont(new Font("Tahoma", Font.BOLD,15));
        add.setBackground(new Color(255, 98,0));
        add.setForeground(Color.WHITE);
        add.addActionListener(this);
        add(add);

        ImageIcon iA = new ImageIcon(ClassLoader.getSystemResource("icon/boss.png"));
        Image i2 = iA.getImage().getScaledInstance(200,195, Image.SCALE_DEFAULT);
        ImageIcon imageIconA = new ImageIcon(i2);
        JLabel labelA = new JLabel(imageIconA);
        labelA.setBounds(850,300,200,195);
        add(labelA);

        ImageIcon iR = new ImageIcon(ClassLoader.getSystemResource("icon/Reception.png"));
        Image i3 = iR.getImage().getScaledInstance(200,195, Image.SCALE_DEFAULT);
        ImageIcon imageIconR = new ImageIcon(i3);
        JLabel labelR = new JLabel(imageIconR);
        labelR.setBounds(400,300,200,195);
        add(labelR);

        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/Dashboard.gif"));
        Image i1 = imageIcon.getImage().getScaledInstance(1950,1090, Image.SCALE_DEFAULT);
        ImageIcon imageIcon1 = new ImageIcon(i1);
        JLabel label = new JLabel(imageIcon1);
        label.setBounds(0,0,1950,1090);
        add(label);


        setLayout(null);
        setSize(1950,1090);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==rec){
            new Reception();
            setVisible(false);
        }else {
            new Login2();
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Dashboard();
    }
}
