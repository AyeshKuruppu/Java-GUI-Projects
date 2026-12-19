package ATM;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Time;
import java.util.Date;

public class WithDrawFastCash extends JFrame implements ActionListener {

    JButton HundredButton,thousandButton,fiveThousandButton,fiveHundredButton,
            twoThousandButton,tenThousandButton,signOutButton,backButton;

    String cardNo;
    String pinNo;

    public WithDrawFastCash(String cardNo,String pinNo){

        this.cardNo = cardNo;
        this.pinNo = pinNo;

        ImageIcon lb1_image = new ImageIcon(ClassLoader.getSystemResource("images/lg.jpg"));
        Image lb2_image = lb1_image.getImage().getScaledInstance(900,600, Image.SCALE_DEFAULT);
        ImageIcon lb3_image = new ImageIcon(lb2_image);

        JLabel lg_image = new JLabel(lb3_image);
        lg_image.setBounds(0,0,900,600);
        add(lg_image);

        JLabel title = new JLabel("Please Select The Transaction Amount");
        title.setBounds(200,30,550,40);
        title.setFont(new Font("Times New Roman",Font.BOLD,30));
        title.setForeground(Color.YELLOW);
        lg_image.add(title);

        HundredButton = new JButton("Rs 100/=");
        HundredButton.setBounds(70,150,200,50);
        HundredButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        HundredButton.setForeground(Color.WHITE);
        HundredButton.setBackground(Color.RED);
        HundredButton.addActionListener(this);
        lg_image.add(HundredButton);

        thousandButton = new JButton("Rs 1000/=");
        thousandButton.setBounds(370,150,200,50);
        thousandButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        thousandButton.setForeground(Color.WHITE);
        thousandButton.setBackground(Color.black);
        thousandButton.addActionListener(this);
        lg_image.add(thousandButton);

        fiveThousandButton = new JButton("Rs 5000/=");
        fiveThousandButton.setBounds(670,150,200,50);
        fiveThousandButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        fiveThousandButton.setForeground(Color.WHITE);
        fiveThousandButton.setBackground(Color.BLUE);
        fiveThousandButton.addActionListener(this);
        lg_image.add(fiveThousandButton);

        fiveHundredButton = new JButton("Rs 500/=");
        fiveHundredButton.setBounds(70,300,200,50);
        fiveHundredButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        fiveHundredButton.setForeground(Color.WHITE);
        fiveHundredButton.setBackground(Color.DARK_GRAY);
        fiveHundredButton.addActionListener(this);
        lg_image.add(fiveHundredButton);

        twoThousandButton = new JButton("Rs 2000/=");
        twoThousandButton.setBounds(370,300,200,50);
        twoThousandButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        twoThousandButton.setForeground(Color.WHITE);
        twoThousandButton.setBackground(Color.MAGENTA);
        twoThousandButton.addActionListener(this);
        lg_image.add(twoThousandButton);

        tenThousandButton = new JButton("Rs 10000/=");
        tenThousandButton.setBounds(670,300,200,50);
        tenThousandButton.setFont(new Font("Times New Roman",Font.BOLD,18));
        tenThousandButton.setForeground(Color.WHITE);
        tenThousandButton.setBackground(new Color(56,123,21));
        tenThousandButton.addActionListener(this);
        lg_image.add(tenThousandButton);

        signOutButton = new JButton("SIGN OUT");
        signOutButton.setBounds(170,450,150,50);
        signOutButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        signOutButton.setForeground(Color.WHITE);
        signOutButton.setBackground(Color.blue);
        signOutButton.addActionListener(this);
        lg_image.add(signOutButton);

        backButton = new JButton("BACK");
        backButton.setBounds(550,450,100,50);
        backButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        backButton.setForeground(Color.WHITE);
        backButton.setBackground(Color.black);
        backButton.addActionListener(this);
        lg_image.add(backButton);

        setTitle("Withdraw Fast Cash - Global Trust Bank");
        setLayout(null);
        setSize(900,600);
        setLocation(300,70);
        setResizable(false);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

        int amount = 0;

        if(e.getSource() == signOutButton){
            setVisible(false);
            new login().setVisible(true);

        }else if(e.getSource() == backButton){
            setVisible(false);
            new FastCash(cardNo,pinNo).setVisible(true);
            return;

        }else if(e.getSource() == HundredButton){
            amount = 100;

        }else if(e.getSource() == thousandButton){
            amount = 1000;

        }else if(e.getSource() == fiveThousandButton){
            amount = 5000;

        }else if(e.getSource() == fiveHundredButton){
            amount = 500;

        }else if(e.getSource() == twoThousandButton){
            amount = 2000;

        }else if(e.getSource() == tenThousandButton){
            amount = 10000;
        }

        processWithdrawal(amount);
    }

    private void processWithdrawal(int amount){

        Conn conn = new Conn();
        Date date = new Date();
        Time time  = new Time(date.getTime());

        String query = "INSERT INTO bank (cardNo,pinNo,date,time,type,amount) VALUES ("
                + "'" + cardNo + "',"
                + "'" + pinNo + "',"
                + "'" + date + "',"
                + "'" + time + "',"
                + "'Withdraw ',"
                + "'" + amount + "')";

        try{
           conn.s.executeUpdate(query);
           JOptionPane.showMessageDialog(null,"Withdraw Successfully Rs " + amount);

        }catch(Exception e){
            System.out.println(e);
        }
    }

    public static void main(String[] args) {

        new WithDrawFastCash("","");
    }
}
