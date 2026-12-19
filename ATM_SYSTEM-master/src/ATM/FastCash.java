package ATM;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FastCash extends JFrame implements ActionListener {

    JButton depositButton,withdrawButton,signOutButton,backButton;

    String cardNo;
    String pinNo;

    FastCash(String cardNo,String pinNo){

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

        JLabel cardApproveLabel= new JLabel("Please Select Transaction Type");
        cardApproveLabel.setBounds(250,170,500,40);
        cardApproveLabel.setFont(new Font("Times New Roman",Font.BOLD,30));
        cardApproveLabel.setForeground(Color.YELLOW);
        lg_image.add(cardApproveLabel);

        depositButton = new JButton("Deposit Fast Cash");
        depositButton.setBounds(70,250,250,50);
        depositButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        depositButton.setForeground(Color.WHITE);
        depositButton.setBackground(Color.RED);
        depositButton.addActionListener(this);
        lg_image.add(depositButton);

        withdrawButton = new JButton("Withdraw Fast Cash");
        withdrawButton.setBounds(550,250,250,50);
        withdrawButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        withdrawButton.setForeground(Color.WHITE);
        withdrawButton.setBackground(new Color(130,16,189));
        withdrawButton.addActionListener(this);
        lg_image.add(withdrawButton);

        signOutButton = new JButton("SIGN OUT");
        signOutButton.setBounds(170,450,150,50);
        signOutButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        signOutButton.setForeground(Color.WHITE);
        signOutButton.setBackground(new Color(56,123,21));
        signOutButton.addActionListener(this);
        lg_image.add(signOutButton);

        backButton = new JButton("BACK");
        backButton.setBounds(550,450,100,50);
        backButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        backButton.setForeground(Color.WHITE);
        backButton.setBackground(Color.black);
        backButton.addActionListener(this);
        lg_image.add(backButton);

        setTitle("Fast Cash - Global Trust Bank");
        setLayout(null);
        setSize(900,600);
        setLocation(300,70);
        setResizable(false);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

        if(e.getSource() == depositButton){
            setVisible(false);
            new DepositFastCash(cardNo,pinNo).setVisible(true);

        }else if(e.getSource() == withdrawButton){
            setVisible(false);
            new WithDrawFastCash(cardNo,pinNo).setVisible(true);

        }else if(e.getSource() == backButton){
            setVisible(false);
            new CustomerDashboard(cardNo,pinNo).setVisible(true);

        }else if(e.getSource() == signOutButton){
            setVisible(false);
            new login().setVisible(true);
        }
    }

    public static void main(String[] args) {

        new FastCash("","");
    }
}
