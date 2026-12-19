package ATM;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AdminPanel extends JFrame implements ActionListener {

    JButton signOutButton,TransActionButton,CusDetailButton,CardApproveButton;

    AdminPanel(){

        ImageIcon lb1_image = new ImageIcon(ClassLoader.getSystemResource("images/lg.jpg"));
        Image lb2_image = lb1_image.getImage().getScaledInstance(900,600, Image.SCALE_DEFAULT);
        ImageIcon lb3_image = new ImageIcon(lb2_image);

        JLabel lg_image = new JLabel(lb3_image);
        lg_image.setBounds(0,0,900,600);
        add(lg_image);

        JLabel title = new JLabel("GLOBAL TRUST BANK - ADMIN");
        title.setBounds(200,30,550,40);
        title.setFont(new Font("Times New Roman",Font.BOLD,35));
        title.setForeground(Color.YELLOW);
        lg_image.add(title);

        signOutButton = new JButton("SIGN OUT");
        signOutButton.setBounds(700,100,160,50);
        signOutButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        signOutButton.setForeground(Color.WHITE);
        signOutButton.setBackground(Color.DARK_GRAY);
        signOutButton.addActionListener(this);
        lg_image.add(signOutButton);

        TransActionButton = new JButton("Transaction History");
        TransActionButton.setBounds(70,200,300,50);
        TransActionButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        TransActionButton.setForeground(Color.WHITE);
        TransActionButton.setBackground(Color.RED);
        TransActionButton.addActionListener(this);
        lg_image.add(TransActionButton);

        CusDetailButton = new JButton("Customer Details");
        CusDetailButton.setBounds(550,200,300,50);
        CusDetailButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        CusDetailButton.setForeground(Color.WHITE);
        CusDetailButton.setBackground(Color.black);
        CusDetailButton.addActionListener(this);
        lg_image.add(CusDetailButton);

        CardApproveButton = new JButton("Card Approve");
        CardApproveButton.setBounds(330,300,300,50);
        CardApproveButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        CardApproveButton.setForeground(Color.WHITE);
        CardApproveButton.setBackground(new Color(115,115,19));
        CardApproveButton.addActionListener(this);
        lg_image.add(CardApproveButton);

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

        }else if(e.getSource() == TransActionButton){
            setVisible(false);
            new TransactionHistory().setVisible(true);

        }else if(e.getSource() == CusDetailButton){
            setVisible(false);
            new CustomerDetailsAll().setVisible(true);

        }else if(e.getSource() == CardApproveButton){
            setVisible(false);
            new CardApprove().setVisible(true);
        }
    }

    public static void main(String[] args) {
        new AdminPanel();
    }
}
