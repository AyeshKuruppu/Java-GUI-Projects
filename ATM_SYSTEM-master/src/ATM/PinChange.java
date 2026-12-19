package ATM;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PinChange extends JFrame implements ActionListener {

    JTextField newPinTextField,reEnterNewPinTextField;
    JButton updatePasswordButton,backButton;

    String cardNo;
    String pinNo;

    PinChange(String cardNo,String pinNo){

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

        JLabel newPin= new JLabel("Enter Your New Pin Number");
        newPin.setBounds(70,170,450,40);
        newPin.setFont(new Font("Times New Roman",Font.BOLD,30));
        newPin.setForeground(Color.YELLOW);
        lg_image.add(newPin);

        newPinTextField = new JTextField();
        newPinTextField.setBounds(510,170,250,40);
        newPinTextField.setFont(new Font("Times New Roman",Font.BOLD,20));
        newPinTextField.setForeground(Color.BLACK);
        newPinTextField.setBackground(Color.GRAY);
        lg_image.add(newPinTextField);

        JLabel reEnterPin = new JLabel("Re-Enter Your New Pin Number");
        reEnterPin.setBounds(70,270,450,40);
        reEnterPin.setFont(new Font("Times New Roman",Font.BOLD,30));
        reEnterPin.setForeground(Color.YELLOW);
        lg_image.add(reEnterPin);

        reEnterNewPinTextField = new JPasswordField();
        reEnterNewPinTextField.setBounds(510,270,250,40);
        reEnterNewPinTextField.setFont(new Font("Times New Roman",Font.BOLD,20));
        reEnterNewPinTextField.setForeground(Color.BLACK);
        reEnterNewPinTextField.setBackground(Color.GRAY);
        lg_image.add(reEnterNewPinTextField);

        updatePasswordButton = new JButton("Update PIN");
        updatePasswordButton.setBounds(70,400,250,50);
        updatePasswordButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        updatePasswordButton.setForeground(Color.WHITE);
        updatePasswordButton.setBackground(new Color(56,123,21));
        updatePasswordButton.addActionListener(this);
        lg_image.add(updatePasswordButton);

        backButton = new JButton("BACK");
        backButton.setBounds(550,400,100,50);
        backButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        backButton.setForeground(Color.WHITE);
        backButton.setBackground(Color.black);
        backButton.addActionListener(this);
        lg_image.add(backButton);

        setTitle("PIN Change - Global Trust Bank");
        setLayout(null);
        setSize(900,600);
        setLocation(300,70);
        setResizable(false);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

        if(e.getSource() == updatePasswordButton){

            try{
                String newPin = newPinTextField.getText();
                String reEnterNewPin = reEnterNewPinTextField.getText();

                if(!newPin.equals(reEnterNewPin)){
                    JOptionPane.showMessageDialog(null,"PIN Number Doesn't Match");
                    return;
                }

                if(newPin.equals("")){
                    JOptionPane.showMessageDialog(null,"Please Enter New PIN");
                    return;
                }

                if(reEnterNewPin.equals("")){
                    JOptionPane.showMessageDialog(null,"Please Re-Enter New PIN");
                    return;
                }

                Conn conn = new Conn();

                String query1 = "UPDATE personcarddetails SET pinNo = '"+ reEnterNewPin +"' where cardNo = '"+ cardNo +"'";
                String query2 = "UPDATE bank SET pinNo = '"+ reEnterNewPin +"' where cardNo = '"+ cardNo +"'";

                conn.s.executeUpdate(query1);
                conn.s.executeUpdate(query2);

                JOptionPane.showMessageDialog(null,"PIN Number Updated Successfully");
                setVisible(false);
                new CustomerDashboard(cardNo,pinNo).setVisible(true);

            }catch(Exception e1){
                e1.printStackTrace();
            }

        }else if(e.getSource() == backButton){
            setVisible(false);
            new CustomerDashboard(cardNo,pinNo).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new PinChange("","");
    }
}
