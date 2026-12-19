package ATM;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class EStatement extends JFrame implements ActionListener {

    JButton backButton;

    String cardNo;
    String pinNo;

    EStatement(String cardNo,String pinNo){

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

        JLabel cardLabel= new JLabel();
        cardLabel.setBounds(70,100,450,40);
        cardLabel.setFont(new Font("Times New Roman",Font.BOLD,25));
        cardLabel.setForeground(Color.YELLOW);
        lg_image.add(cardLabel);

        JTextArea miniStatementArea = new JTextArea();
        miniStatementArea.setFont(new Font("Times New Roman",Font.PLAIN,16));
        miniStatementArea.setForeground(Color.WHITE);
        miniStatementArea.setBackground(Color.BLACK);
        miniStatementArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(miniStatementArea);
        scrollPane.setBounds(20,140,850,350);
        scrollPane.setBorder(BorderFactory.createLineBorder(Color.CYAN));
        lg_image.add(scrollPane);

        try{
            Conn conn = new Conn();
            ResultSet rs = conn.s.executeQuery( "SELECT * FROM personcarddetails WHERE cardNo = '" + cardNo + "'");

            if(rs.next()){
                cardNo = rs.getString("cardNo");
                cardLabel.setText("Card Number "+ cardNo.substring(0,4)+ "xxxxxxx" + cardNo.substring(12));
            }

        }catch(Exception e){
            System.out.println(e);
        }

        StringBuilder miniText = new StringBuilder();

        try{
            Conn conn = new Conn();
            ResultSet rs = conn.s.executeQuery("SELECT * FROM bank WHERE cardNo = '" + cardNo + "'"
            );

            while(rs.next()){
                miniText.append(rs.getString("date"))
                        .append(" ")
                        .append(rs.getString("type"))
                        .append(" ")
                        .append(rs.getString("amount"))
                        .append("\n");
                System.out.println(rs.getString("date") + " " + rs.getString("type") + " " + rs.getString("amount"));
            }
            miniStatementArea.setText(miniText.toString());

        }catch(Exception e){
            System.out.println(e);
        }

        backButton = new JButton("BACK");
        backButton.setBounds(550,500,100,50);
        backButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        backButton.setForeground(Color.WHITE);
        backButton.setBackground(Color.BLUE);
        backButton.addActionListener(this);
        lg_image.add(backButton);

        setTitle("E-Statement - Global Trust Bank");
        setLayout(null);
        setSize(900,600);
        setLocation(300,70);
        setResizable(false);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

        if(e.getSource() == backButton){
            setVisible(false);
            new CustomerDashboard(cardNo,pinNo).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new EStatement("","");
    }
}
