package ATM;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class login extends JFrame implements ActionListener {

    JTextField cardTextField;
    JPasswordField passwordTextField;
    JButton loginButton,clearButton,exitButton,signUPButton,adminButton;

    public login(){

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

        JLabel cardLabel= new JLabel("Card Number");
        cardLabel.setBounds(180,170,450,40);
        cardLabel.setFont(new Font("Times New Roman",Font.BOLD,30));
        cardLabel.setForeground(Color.YELLOW);
        lg_image.add(cardLabel);

        cardTextField = new JTextField();
        cardTextField.setBounds(400,170,250,40);
        cardTextField.setFont(new Font("Times New Roman",Font.BOLD,20));
        cardTextField.setForeground(Color.BLACK);
        cardTextField.setBackground(Color.GRAY);
        lg_image.add(cardTextField);

        JLabel pinNumberLabel = new JLabel("PIN Number");
        pinNumberLabel.setBounds(180,270,450,40);
        pinNumberLabel.setFont(new Font("Times New Roman",Font.BOLD,30));
        pinNumberLabel.setForeground(Color.YELLOW);
        lg_image.add(pinNumberLabel);

        passwordTextField = new JPasswordField();
        passwordTextField.setBounds(400,270,250,40);
        passwordTextField.setFont(new Font("Times New Roman",Font.BOLD,20));
        passwordTextField.setForeground(Color.BLACK);
        passwordTextField.setBackground(Color.GRAY);
        lg_image.add(passwordTextField);

        loginButton = new JButton("LOGIN");
        loginButton.setBounds(50,450,100,50);
        loginButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        loginButton.setForeground(Color.WHITE);
        loginButton.setBackground(Color.RED);
        loginButton.addActionListener(this);
        lg_image.add(loginButton);

        clearButton = new JButton("CLEAR");
        clearButton.setBounds(250,450,120,50);
        clearButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        clearButton.setForeground(Color.WHITE);
        clearButton.setBackground(Color.BLUE);
        clearButton.addActionListener(this);
        lg_image.add(clearButton);

        exitButton = new JButton("EXIT");
        exitButton.setBounds(470,450,120,50);
        exitButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        exitButton.setForeground(Color.WHITE);
        exitButton.setBackground(new Color(56,123,21));
        exitButton.addActionListener(this);
        lg_image.add(exitButton);

        signUPButton = new JButton("SIGN UP");
        signUPButton.setBounds(700,450,160,50);
        signUPButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        signUPButton.setForeground(Color.WHITE);
        signUPButton.setBackground(Color.black);
        signUPButton.addActionListener(this);
        lg_image.add(signUPButton);

        adminButton = new JButton("ADMIN");
        adminButton.setBounds(700,100,160,50);
        adminButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        adminButton.setForeground(Color.WHITE);
        adminButton.setBackground(Color.DARK_GRAY);
        adminButton.addActionListener(this);
        lg_image.add(adminButton);

        setTitle("Login - Global Trust Bank");
        setLayout(null);
        setSize(900,600);
        setLocation(300,70);
        setResizable(false);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

        String cardNo = cardTextField.getText();
        String pinNo = passwordTextField.getText();

        if(e.getSource() == loginButton){

            if(cardNo.equals("") || pinNo.equals("")){
                JOptionPane.showMessageDialog(null,"Please Enter the all Fields");
            }else{
                Conn conn = new Conn();
                String query = "SELECT * FROM personcarddetails WHERE cardNo = '"+cardNo+"' and '"+ pinNo +"'";

                try{
                    ResultSet resultSet = conn.s.executeQuery(query);
                    if(resultSet.next()){
                        setVisible(false);
                        new CustomerDashboard(cardNo,pinNo).setVisible(true);
                    }else{
                        JOptionPane.showMessageDialog(null,"Invalid Card Number");
                    }
                }catch(Exception ex){
                    System.out.println(e);
                }
            }

        }else if(e.getSource() == clearButton){
            cardTextField.setText(null);
            passwordTextField.setText(null);

        }else if(e.getSource() == exitButton){
            System.exit(0);

        }else if(e.getSource() == signUPButton){
            setVisible(false);
            new Page1SignUp().setVisible(true);

        }else if(e.getSource() == adminButton){

            String adminPassword = JOptionPane.showInputDialog(null,"Please Enter The Admin Password","Admin Access",JOptionPane.PLAIN_MESSAGE);

            if(adminPassword.equals("admin123")){
                setVisible(false);
                new AdminPanel().setVisible(true);
            }else{
                JOptionPane.showMessageDialog(null,"Invalid Admin Password","Error Message",JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        new login();
    }
}
