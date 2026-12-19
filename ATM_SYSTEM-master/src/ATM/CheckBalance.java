package ATM;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class CheckBalance extends JFrame implements ActionListener {

    JButton signOutButton,exitButton,backButton;

    String cardNo;
    String pinNo;

    CheckBalance(String cardNo,String pinNo){

        this.cardNo = cardNo;
        this.pinNo = pinNo;

        ImageIcon lb1_image = new ImageIcon(ClassLoader.getSystemResource("images/lg.jpg"));
        Image lb2_image = lb1_image.getImage().getScaledInstance(900,600, Image.SCALE_DEFAULT);
        ImageIcon lb3_image = new ImageIcon(lb2_image);

        JLabel lg_image = new JLabel(lb3_image);
        lg_image.setBounds(0,0,900,600);
        add(lg_image);

        JLabel title = new JLabel("GLOBAL TRUST BANK");
        title.setBounds(200,30,550,40);
        title.setFont(new Font("Times New Roman",Font.BOLD,45));
        title.setForeground(Color.ORANGE);
        lg_image.add(title);

        signOutButton = new JButton("SIGN OUT");
        signOutButton.setBounds(100,450,150,50);
        signOutButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        signOutButton.setForeground(Color.WHITE);
        signOutButton.setBackground(new Color(115,115,19));
        signOutButton.addActionListener(this);
        lg_image.add(signOutButton);

        exitButton = new JButton("EXIT");
        exitButton.setBounds(400,450,120,50);
        exitButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        exitButton.setForeground(Color.WHITE);
        exitButton.setBackground(new Color(56,123,21));
        exitButton.addActionListener(this);
        lg_image.add(exitButton);

        backButton = new JButton("BACK");
        backButton.setBounds(700,450,160,50);
        backButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        backButton.setForeground(Color.WHITE);
        backButton.setBackground(Color.black);
        backButton.addActionListener(this);
        lg_image.add(backButton);

        Conn conn = new Conn();

        int balance = 0;

        try{
            ResultSet rsBalance = conn.s.executeQuery("SELECT * FROM bank where cardNo = '" + cardNo +"'");
            while(rsBalance.next()){
                if(rsBalance.getString("type").equals("Deposit")){
                    balance = balance + Integer.parseInt(rsBalance.getString("amount"));
                }else if(rsBalance.getString("type").equals("Withdraw")){
                    balance = balance - Integer.parseInt(rsBalance.getString("amount"));
                }
            }
        }catch(Exception e){
            e.printStackTrace();
        }

        JLabel checkBalanceLabel = new JLabel("Your Account Balance is " + balance);
        checkBalanceLabel.setBounds(230,170,700,40);
        checkBalanceLabel.setFont(new Font("Times New Roman",Font.BOLD,40));
        checkBalanceLabel.setForeground(Color.YELLOW);
        lg_image.add(checkBalanceLabel);

        setTitle("ADMIN - Global Trust Bank");
        setLayout(null);
        setSize(900,600);
        setLocation(300,70);
        setResizable(false);
        setVisible(true);

    }

    public void actionPerformed(ActionEvent e){

        if(e.getSource() == signOutButton){
            setVisible(false);
            new login().setVisible(true);

        }else if(e.getSource() == exitButton){
            System.exit(0);

        }else if(e.getSource() == backButton){
            setVisible(false);
            new CustomerDashboard(cardNo,pinNo).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new CheckBalance("","");
    }
}
