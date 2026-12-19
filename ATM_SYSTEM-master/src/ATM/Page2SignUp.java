package ATM;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Page2SignUp extends JFrame implements ActionListener {

    JButton nextButton,clearButton,exitButton,previousButton;
    JTextField emailTextField,addressTextField,districtTextField;
    JRadioButton marriedRadioButton,unMarriedRadioButton,divorceRadioButton;

    String formNo;

    Page2SignUp(String formNo){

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

        JLabel title1 = new JLabel("Page 2 : Personal Details");
        title1.setBounds(80,80,550,40);
        title1.setFont(new Font("Times New Roman",Font.ITALIC,30));
        title1.setForeground(Color.YELLOW);
        lg_image.add(title1);

        JLabel email= new JLabel("Email");
        email.setBounds(120,140,450,40);
        email.setFont(new Font("Times New Roman",Font.BOLD,25));
        email.setForeground(Color.WHITE);
        lg_image.add(email);

        emailTextField = new JTextField();
        emailTextField.setBounds(300,140,500,40);
        emailTextField.setFont(new Font("Times New Roman",Font.BOLD,20));
        emailTextField.setForeground(Color.BLACK);
        emailTextField.setBackground(Color.GRAY);
        lg_image.add(emailTextField);

        JLabel marital = new JLabel("Marital");
        marital.setBounds(120,200,450,40);
        marital.setFont(new Font("Times New Roman",Font.BOLD,25));
        marital.setForeground(Color.WHITE);
        lg_image.add(marital);

        marriedRadioButton = new JRadioButton("Married");
        marriedRadioButton.setBounds(300,200,100,40);
        marriedRadioButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        marriedRadioButton.setForeground(Color.BLACK);
        marriedRadioButton.setBackground(Color.GRAY);
       // marriedRadioButton.setOpaque(false);
        lg_image.add(marriedRadioButton);

        unMarriedRadioButton = new JRadioButton("Unmarried");
        unMarriedRadioButton.setBounds(470,200,150,40);
        unMarriedRadioButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        unMarriedRadioButton.setForeground(Color.BLACK);
        unMarriedRadioButton.setBackground(Color.GRAY);
       // unMarriedRadioButton.setOpaque(false);
        lg_image.add(unMarriedRadioButton);

        divorceRadioButton = new JRadioButton("Divorce");
        divorceRadioButton.setBounds(700,200,100,40);
        divorceRadioButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        divorceRadioButton.setForeground(Color.BLACK);
        divorceRadioButton.setBackground(Color.GRAY);
        //divorceRadioButton.setOpaque(false);
        lg_image.add(divorceRadioButton);

        ButtonGroup buttonGroup1 = new ButtonGroup();
        buttonGroup1.add(marriedRadioButton);
        buttonGroup1.add(unMarriedRadioButton);
        buttonGroup1.add(divorceRadioButton);

        JLabel Address = new JLabel("Address");
        Address.setBounds(120,260,450,40);
        Address.setFont(new Font("Times New Roman",Font.BOLD,25));
        Address.setForeground(Color.WHITE);
        lg_image.add(Address);

        addressTextField = new JTextField();
        addressTextField.setBounds(300,260,500,40);
        addressTextField.setFont(new Font("Times New Roman",Font.BOLD,20));
        addressTextField.setForeground(Color.BLACK);
        addressTextField.setBackground(Color.GRAY);
        lg_image.add(addressTextField);

        JLabel District = new JLabel("District");
        District.setBounds(120,320,450,40);
        District.setFont(new Font("Times New Roman",Font.BOLD,25));
        District.setForeground(Color.WHITE);
        lg_image.add(District);

        districtTextField = new JTextField();
        districtTextField.setBounds(300,320,500,40);
        districtTextField.setFont(new Font("Times New Roman",Font.BOLD,20));
        districtTextField.setForeground(Color.BLACK);
        districtTextField.setBackground(Color.GRAY);
        lg_image.add(districtTextField);

        nextButton = new JButton("NEXT");
        nextButton.setBounds(50,450,100,50);
        nextButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        nextButton.setForeground(Color.WHITE);
        nextButton.setBackground(Color.RED);
        nextButton.addActionListener(this);
        lg_image.add(nextButton);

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

        String email = emailTextField.getText();

        String marital = null;

        if(marriedRadioButton.isSelected()){
            marital = "Married";
        }else if(unMarriedRadioButton.isSelected()){
            marital = "Unmarried";
        }else if(divorceRadioButton.isSelected()){
            marital = "Divorce";
        }

        String address = addressTextField.getText();
        String district = districtTextField.getText();

        if(e.getSource() == nextButton){

            try{
                if(email.equals("") || marital.equals("") || address.equals("") || district.equals("")){
                    JOptionPane.showMessageDialog(null,"Please Enter the All Fields");
                }else{
                    Conn conn = new Conn();
                    String query = "INSERT INTO personalDetails2 (formNo,email,marital,address,district) VALUES ("
                            + "'" + formNo + "',"
                            + "'" + email + "',"
                            + "'" + marital + "',"
                            + "'" + address + "',"
                            + "'" + district + "')";
                    conn.s.executeUpdate(query);
                    JOptionPane.showMessageDialog(null,"Successfully Added To The Database");

                    setVisible(false);
                    new Page3SignUp(formNo).setVisible(true);
                }

            }catch(Exception ex){
                System.out.println(e);
            }

        } else if(e.getSource() == clearButton){
            emailTextField.setText(null);
            marriedRadioButton.setSelected(false);
            unMarriedRadioButton.setSelected(false);
            divorceRadioButton.setSelected(false);
            addressTextField.setText(null);
            districtTextField.setText(null);

        }else if(e.getSource() == exitButton){
            System.exit(0);

        }else if(e.getSource() == previousButton){
            setVisible(false);
            new Page1SignUp().setVisible(true);
        }
    }

    public static void main(String[] args) {

        new Page2SignUp("");
    }
}
