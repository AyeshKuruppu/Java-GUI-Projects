package ATM;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CustomerDashboard extends JFrame implements ActionListener {

    JButton depositButton,fastCashButton,eStatementButton,withdrawButton,pinChangeButton,checkBalanceButton,
            signOutButton,exitButton;

    String cardNo;
    String pinNo;

    CustomerDashboard(String cardNo,String pinNo){

        this.cardNo = cardNo;
        this.pinNo = pinNo;

        ImageIcon lb1_image = new ImageIcon(ClassLoader.getSystemResource("images/lg.jpg"));
        Image lb2_image = lb1_image.getImage().getScaledInstance(900,600, Image.SCALE_DEFAULT);
        ImageIcon lb3_image = new ImageIcon(lb2_image);

        JLabel lg_image = new JLabel(lb3_image);
        lg_image.setBounds(0,0,900,600);
        add(lg_image);

        JLabel title = new JLabel("Welcome To Customer Dashboard");
        title.setBounds(200,30,550,40);
        title.setFont(new Font("Times New Roman",Font.BOLD,35));
        title.setForeground(Color.YELLOW);
        lg_image.add(title);

        depositButton = new JButton("DEPOSIT");
        depositButton.setBounds(70,150,200,50);
        depositButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        depositButton.setForeground(Color.WHITE);
        depositButton.setBackground(Color.RED);
        depositButton.addActionListener(this);
        lg_image.add(depositButton);

        fastCashButton = new JButton("FAST CASH");
        fastCashButton.setBounds(370,150,200,50);
        fastCashButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        fastCashButton.setForeground(Color.WHITE);
        fastCashButton.setBackground(Color.black);
        fastCashButton.addActionListener(this);
        lg_image.add(fastCashButton);

        eStatementButton = new JButton("E - STATEMENT");
        eStatementButton.setBounds(670,150,200,50);
        eStatementButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        eStatementButton.setForeground(Color.WHITE);
        eStatementButton.setBackground(Color.BLUE);
        eStatementButton.addActionListener(this);
        lg_image.add(eStatementButton);

        withdrawButton = new JButton("WITHDRAW");
        withdrawButton.setBounds(70,300,200,50);
        withdrawButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        withdrawButton.setForeground(Color.WHITE);
        withdrawButton.setBackground(Color.DARK_GRAY);
        withdrawButton.addActionListener(this);
        lg_image.add(withdrawButton);

        pinChangeButton = new JButton("PIN CHANGE");
        pinChangeButton.setBounds(370,300,200,50);
        pinChangeButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        pinChangeButton.setForeground(Color.WHITE);
        pinChangeButton.setBackground(Color.MAGENTA);
        pinChangeButton.addActionListener(this);
        lg_image.add(pinChangeButton);

        checkBalanceButton = new JButton("CHECK BALANCE");
        checkBalanceButton.setBounds(670,300,200,50);
        checkBalanceButton.setFont(new Font("Times New Roman",Font.BOLD,18));
        checkBalanceButton.setForeground(Color.WHITE);
        checkBalanceButton.setBackground(new Color(56,123,21));
        checkBalanceButton.addActionListener(this);
        lg_image.add(checkBalanceButton);

        signOutButton = new JButton("SIGN OUT");
        signOutButton.setBounds(170,450,150,50);
        signOutButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        signOutButton.setForeground(Color.WHITE);
        signOutButton.setBackground(Color.blue);
        signOutButton.addActionListener(this);
        lg_image.add(signOutButton);

        exitButton = new JButton("EXIT");
        exitButton.setBounds(550,450,100,50);
        exitButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        exitButton.setForeground(Color.WHITE);
        exitButton.setBackground(Color.black);
        exitButton.addActionListener(this);
        lg_image.add(exitButton);

        setTitle("Customer Dashboard - Global Trust Bank");
        setLayout(null);
        setSize(900,600);
        setLocation(300,70);
        setResizable(false);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

        if(e.getSource() == depositButton){
            setVisible(false);
            new Deposit(cardNo,pinNo).setVisible(true);

        }else if(e.getSource() == fastCashButton){
            setVisible(false);
            new FastCash(cardNo,pinNo).setVisible(true);

        }else if(e.getSource() == eStatementButton){
            setVisible(false);
            new EStatement(cardNo,pinNo).setVisible(true);

        }else if(e.getSource() == withdrawButton){
            setVisible(false);
            new WithDraw(cardNo,pinNo).setVisible(true);

        }else if(e.getSource() == pinChangeButton){
            setVisible(false);
            new PinChange(cardNo,pinNo).setVisible(true);

        }else if(e.getSource() == checkBalanceButton){
            setVisible(false);
            new CheckBalance(cardNo,pinNo).setVisible(true);

        }else if(e.getSource() == signOutButton){
            setVisible(false);
            new login().setVisible(true);

        }else if(e.getSource() == exitButton){
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new CustomerDashboard("","");
    }
}
