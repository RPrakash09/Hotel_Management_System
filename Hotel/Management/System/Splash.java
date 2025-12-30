package Hotel.Management.System;

import javax.swing.*;

public class Splash extends JFrame {
    Splash(){
        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/splash.gif"));
        JLabel label = new JLabel(imageIcon);
        label.setBounds(0,0,858,680);
        add(label);


        setLayout(null);
        setLocation(300, 80); // this is for frame ---> start here
        setSize(858,680); // this is also for frame ---> end here
        setVisible(true); // this is for frame visible like output visibility but visiblity by default false

        try{
            Thread.sleep(3000);
            new Login();
            setVisible(false);
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    public static void main(String[] args) {
        new Splash();
    }
}
