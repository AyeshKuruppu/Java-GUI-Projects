package ATM;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Time;
import java.util.Date;

public class Deposit extends JFrame implements ActionListener {

    String cardNo;
    String pinNo;

    JTextField depositTextField;
    JButton depositButton,backButton;

    Deposit(String cardNo,String pinNo){

        this.cardNo = cardNo;
        this.pinNo = pinNo;

        ImageIcon lb1_image = new ImageIcon(ClassLoader.getSystemResource("images/lg.jpg"));
        Image lb2_image = lb1_image.getImage().getScaledInstance(900,600, Image.SCALE_DEFAULT);
        ImageIcon lb3_image = new ImageIcon(lb2_image);

        JLabel lg_image = new JLabel(lb3_image);
        lg_image.setBounds(0,0,900,600);
        add(lg_image);

        JLabel title = new JLabel("GLOBAL TRUST BANK - ADMIN");
        title.setBounds(200,30,550,40);
        title.setFont(new Font("Times New Roman",Font.BOLD,35));
        title.setForeground(Color.ORANGE);
        lg_image.add(title);

        JLabel cardApproveLabel= new JLabel("Please Enter Your Deposit Amount");
        cardApproveLabel.setBounds(230,170,500,40);
        cardApproveLabel.setFont(new Font("Times New Roman",Font.BOLD,30));
        cardApproveLabel.setForeground(Color.YELLOW);
        lg_image.add(cardApproveLabel);

        depositTextField = new JTextField();
        depositTextField.setBounds(350,260,250,40);
        depositTextField.setFont(new Font("Times New Roman",Font.BOLD,30));
        depositTextField.setForeground(Color.BLACK);
        depositTextField.setBackground(Color.GRAY);
        lg_image.add(depositTextField);

        depositButton = new JButton("Deposit Amount");
        depositButton.setBounds(70,400,250,50);
        depositButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        depositButton.setForeground(Color.WHITE);
        depositButton.setBackground(Color.RED);
        depositButton.addActionListener(this);
        lg_image.add(depositButton);

        backButton = new JButton("BACK");
        backButton.setBounds(550,400,100,50);
        backButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        backButton.setForeground(Color.WHITE);
        backButton.setBackground(Color.black);
        backButton.addActionListener(this);
        lg_image.add(backButton);

        setTitle("Deposit - Global Trust Bank");
        setLayout(null);
        setSize(900,600);
        setLocation(300,70);
        setResizable(false);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

        String depositAmount = depositTextField.getText();
        Date date = new Date();
        Time time  = new Time(date.getTime());

        if(e.getSource() == depositButton){

            if(depositAmount.equals("")){
                JOptionPane.showMessageDialog(null,"Please Enter the Amount You Want to Deposit");
            }else{
                try{
                    Conn conn = new Conn();
                    String query = "INSERT INTO bank (cardNo,pinNo,date,time,type,amount) VALUES ("
                            + "'" + cardNo + "',"
                            + "'" + pinNo + "',"
                            + "'" + date + "',"
                            + "'" + time + "',"
                            + "'Deposit',"
                            + "'" + depositAmount + "')";
                    conn.s.executeUpdate(query);
                    JOptionPane.showMessageDialog(null,"Rs " + depositAmount + " Successfully Deposited");

                    depositTextField.setText(null);

                }catch(Exception e1){
                    e1.printStackTrace();
                }
            }

        }else if(e.getSource() == backButton){
            setVisible(false);
            new CustomerDashboard(cardNo,pinNo).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new Deposit("","");
    }
}
