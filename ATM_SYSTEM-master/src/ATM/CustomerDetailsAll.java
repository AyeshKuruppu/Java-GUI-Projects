package ATM;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.*;
import java.util.Vector;

public class CustomerDetailsAll extends JFrame {

    JTable table;
    DefaultTableModel model;
    JTextField searchField;
    JComboBox searchColumnBox;
    JButton searchButton,refreshButton,printButton,backButton,exitButton;

    Connection conn;

    public CustomerDetailsAll(){

        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(30,30,30));

        model = new DefaultTableModel();
        table = new JTable(model);
        table.setBackground(new Color(30,30,30));
        table.setForeground(new Color(250,250,250));
        table.setFont(new Font("Serif",Font.PLAIN,18));
        table.setRowHeight(30);

        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setFont(new Font("Serif",Font.BOLD,18));
        tableHeader.setBackground(new Color(30,30,30));
        tableHeader.setForeground(new Color(250,250,250));

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane,BorderLayout.CENTER);

        JPanel searchPanel = new JPanel();
        searchPanel.setBackground(new Color(30,30,30));

        JLabel searchLabel = new JLabel("SEARCH BY");
        searchLabel.setForeground(new Color(250,250,250));
        searchLabel.setFont(new Font("Serif",Font.BOLD,18));

        searchField = new JTextField(20);
        searchField.setFont(new Font("Serif",Font.BOLD,18));

        String [] searchColum = {
                "formNo",
                "Person Name",
                "Father Name",
                "DOB",
                "Gender",
                "Email",
                "Marital",
                "Address",
                "District",
                "Phone No",
                "Provincial",
                "Postal Code",
                "Near City"
        };

        searchColumnBox = new JComboBox<>(searchColum);
        searchColumnBox.setFont(new Font("Serif",Font.BOLD,18));
        searchColumnBox.setBackground(new Color(30,30,30));
        searchColumnBox.setForeground(new Color(250,250,250));

        searchButton = new JButton("SEARCH");
        styleButton(searchButton,new Color(0,123,255));

        refreshButton = new JButton("REFRESH");
        styleButton(refreshButton,new Color(40,167,69));

        printButton = new JButton("PRINT");
        styleButton(printButton,new Color(220,53,69));

        backButton = new JButton("BACK");
        styleButton(backButton,new Color(255,193,7));

        exitButton = new JButton("EXIT");
        styleButton(exitButton,new Color(140,170,180));

        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchColumnBox);
        searchPanel.add(searchButton);
        searchPanel.add(refreshButton);
        searchPanel.add(printButton);
        searchPanel.add(backButton);
        searchPanel.add(exitButton);

        add(searchPanel,BorderLayout.NORTH);

        conn = new Conn().c;

        loadTableData(null,null);

        searchButton.addActionListener(e -> searchAction());
        refreshButton.addActionListener(e -> loadTableData(null,null));
        printButton.addActionListener(e -> {
            try{
                table.print();
            }catch(Exception ex){
                ex.printStackTrace();
            }
        });

        backButton.addActionListener(e -> {
            setVisible(false);
            new AdminPanel().setVisible(true);
        });

        exitButton.addActionListener(e -> System.exit(0));

        setTitle("Customer Details All");
        setSize(1200,700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void styleButton(JButton button,Color color){
        button.setPreferredSize(new Dimension(150,50));
        button.setBackground(color);
        button.setForeground(new Color(250,250,250));
        button.setFont(new Font("Serif",Font.BOLD,18));
    }

    private void loadTableData(String colum,String value){
        try{
            String query  = "SELECT p1.formNo, " +
                    "p1.personName AS `Full Name`, " +
                    "p1.fatherName AS `Father Name`, " +
                    "p1.gender AS `Gender`, " +
                    "p2.email AS `Email`, " +
                    "p2.marital AS `Marital`, " +
                    "p2.address AS `Address`, " +
                    "p2.district AS `District`, " +
                    "p3.phoneNo AS `Phone No`, " +
                    "p3.provincial AS `Provincial`, " +
                    "p3.postalCode AS `Postal Code`, " +
                    "p3.nearCity AS `Near City` " +
                    "FROM personaldetails1 p1 " +
                    "JOIN personaldetails2 p2 ON p1.formNo = p2.formNo " +
                    "JOIN personaldetails3 p3 ON p1.formNo = p3.formNo";


            if(colum != null && value != null && !value.isEmpty()){
                String actualColum = switch (colum){
                    case "formNo" -> "p1.formNo";
                    case "Full Name" -> "p1.personName";
                    case "Father Name" -> "p1.fatherName";
                    case "DOB" -> "p1.dob";
                    case "Gender" -> "p1.gender";
                    case "Email" -> "p2.email";
                    case "Marital" -> "p2.marital";
                    case "Address" -> "p2.address";
                    case "District" -> "p2.district";
                    case "Phone No" -> "p3.phoneNo";
                    case "Provincial" -> "p3.provincial";
                    case "Postal Code" -> "p3.postalCode";
                    case "Near City" -> "p3.nearCity";
                    default -> colum;
                };
                query += "  where " + actualColum + " Like?";

            }

            PreparedStatement ptstmt = conn.prepareStatement(query);
            if(colum != null && value != null && !value.isEmpty()){
                ptstmt.setString(1,"%"+value+"%");
            }
            ResultSet rs = ptstmt.executeQuery();
            ResultSetMetaData rsmd = rs.getMetaData();

            model.setRowCount(0);
            model.setColumnCount(0);

            int cols = rsmd.getColumnCount();
            Vector<String> colmNames = new Vector<>();
            for(int i=1; i<cols; i++){
                colmNames.add(rsmd.getColumnName(i));
            }
            model.setColumnIdentifiers(colmNames);
            while(rs.next()){
                Vector <String> row = new Vector<>();
                for(int i=0; i<cols; i++){
                    row.add(rs.getString(i+1));
                }
                model.addRow(row);
            }

        }catch(SQLException ex){
            ex.printStackTrace();
        }
    }

    private void searchAction(){
        String searchValue = searchField.getText();
        String searchColum = searchColumnBox.getSelectedItem().toString();
        loadTableData(searchColum,searchValue);
    }

    public void actionPerformed(ActionEvent e){
        if(e.getSource() == exitButton){
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new CustomerDetailsAll();
    }
}
