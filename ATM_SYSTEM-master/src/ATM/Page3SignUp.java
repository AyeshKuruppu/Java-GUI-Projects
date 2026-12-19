package ATM;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Page3SignUp extends JFrame implements ActionListener {

    JButton submitButton,clearButton,exitButton,previousButton;
    JTextField phoneNumberTextField,provincialTextField,postalCodeTextField,nearCityTextField;

    String formNo;

    Page3SignUp(String formNo){

        this.formNo = formNo;

        ImageIcon lb1_image = new ImageIcon(ClassLoader.getSystemResource("images/lg.jpg"));
        Image lb2_image = lb1_image.getImage().getScaledInstance(900,600, Image.SCALE_DEFAULT);
        ImageIcon lb3_image = new ImageIcon(lb2_image);

        JLabel lg_image = new JLabel(lb3_image);
        lg_image.setBounds(0,0,900,600);
        add(lg_image);

        JLabel title = new JLabel("Application Form - GLOBAL TRUST BANK");
        title.setBounds(200,10,600,40);
        title.setFont(new Font("Times New Roman",Font.BOLD,27));
        title.setForeground(Color.ORANGE);
        lg_image.add(title);

        JLabel title1 = new JLabel("Page 3 : Personal Details");
        title1.setBounds(80,80,550,40);
        title1.setFont(new Font("Times New Roman",Font.ITALIC,30));
        title1.setForeground(Color.YELLOW);
        lg_image.add(title1);

        JLabel phoneNo= new JLabel("Phone No");
        phoneNo.setBounds(120,140,450,40);
        phoneNo.setFont(new Font("Times New Roman",Font.BOLD,25));
        phoneNo.setForeground(Color.WHITE);
        lg_image.add(phoneNo);

        phoneNumberTextField = new JTextField();
        phoneNumberTextField.setBounds(300,140,500,40);
        phoneNumberTextField.setFont(new Font("Times New Roman",Font.BOLD,20));
        phoneNumberTextField.setForeground(Color.BLACK);
        phoneNumberTextField.setBackground(Color.GRAY);
        lg_image.add(phoneNumberTextField);

        JLabel provincial = new JLabel("Provincial");
        provincial.setBounds(120,200,450,40);
        provincial.setFont(new Font("Times New Roman",Font.BOLD,25));
        provincial.setForeground(Color.WHITE);
        lg_image.add(provincial);

        provincialTextField = new JTextField();
        provincialTextField.setBounds(300,200,500,40);
        provincialTextField.setFont(new Font("Times New Roman",Font.BOLD,20));
        provincialTextField.setForeground(Color.BLACK);
        provincialTextField.setBackground(Color.GRAY);
        lg_image.add(provincialTextField);

        JLabel postalCode = new JLabel("Postal Code");
        postalCode.setBounds(120,260,450,40);
        postalCode.setFont(new Font("Times New Roman",Font.BOLD,25));
        postalCode.setForeground(Color.WHITE);
        lg_image.add(postalCode);

        postalCodeTextField = new JTextField();
        postalCodeTextField.setBounds(300,260,500,40);
        postalCodeTextField.setFont(new Font("Times New Roman",Font.BOLD,20));
        postalCodeTextField.setForeground(Color.BLACK);
        postalCodeTextField.setBackground(Color.GRAY);
        lg_image.add(postalCodeTextField);

        JLabel NearCity = new JLabel("Near City");
        NearCity.setBounds(120,320,450,40);
        NearCity.setFont(new Font("Times New Roman",Font.BOLD,25));
        NearCity.setForeground(Color.WHITE);
        lg_image.add(NearCity);

        nearCityTextField = new JTextField();
        nearCityTextField.setBounds(300,320,500,40);
        nearCityTextField.setFont(new Font("Times New Roman",Font.BOLD,20));
        nearCityTextField.setForeground(Color.BLACK);
        nearCityTextField.setBackground(Color.GRAY);
        lg_image.add(nearCityTextField);

        submitButton = new JButton("SUBMIT");
        submitButton.setBounds(50,450,160,50);
        submitButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        submitButton.setForeground(Color.WHITE);
        submitButton.setBackground(Color.RED);
        submitButton.addActionListener(this);
        lg_image.add(submitButton);

        clearButton = new JButton("CLEAR");
        clearButton.setBounds(270,450,120,50);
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

        previousButton = new JButton("PREVIOUS");
        previousButton.setBounds(700,450,160,50);
        previousButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        previousButton.setForeground(Color.WHITE);
        previousButton.setBackground(Color.black);
        previousButton.addActionListener(this);
        lg_image.add(previousButton);

        setTitle("Sign UP - Global Trust Bank");
        setLayout(null);
        setSize(900,600);
        setLocation(300,70);
        setResizable(false);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

        String phoneNo = phoneNumberTextField.getText();
        String provincial = provincialTextField.getText();
        String postalCode = postalCodeTextField.getText();
        String nearCity = nearCityTextField.getText();

        if(e.getSource() == submitButton){
            try{
                if(phoneNo.equals("") || provincial.equals("") || postalCode.equals("") || nearCity.equals("")){
                    JOptionPane.showMessageDialog(null,"Please Enter The all Fields");
                }else{
                    Conn conn = new Conn();
                    String query = "INSERT INTO personalDetails3 (formNo,phoneNo,provincial,postalCode,nearCity) VALUES ("
                            + "'" + formNo + "',"
                            + "'" + phoneNo + "',"
                            + "'" + provincial + "',"
                            + "'" + postalCode + "',"
                            + "'" + nearCity + "')";
                    conn.s.executeUpdate(query);
                    JOptionPane.showMessageDialog(null,"Successfully Added To The Database");

                    setVisible(false);
                    new login().setVisible(true);

                    JOptionPane.showMessageDialog(null,"Your Data Successfully Added To Database \n Your Form Number is " + formNo);
                    JOptionPane.showMessageDialog(null,"Please log to Admin Panel \n to Approve Your card \n Admin password is \n admin123");
                    JOptionPane.showMessageDialog(null,"Thank You");
                }
            }catch(Exception ex){
                System.out.println(e);
            }
        }else if(e.getSource() == clearButton){
            phoneNumberTextField.setText(null);
            provincialTextField.setText(null);
            postalCodeTextField.setText(null);
            nearCityTextField.setText(null);

        }else if(e.getSource() == exitButton){
            System.exit(0);

        }else if(e.getSource() == previousButton){
            setVisible(false);
            new Page2SignUp(formNo).setVisible(true);
        }
    }

    public static void main(String[] args) {

        new Page3SignUp("");
    }

}
