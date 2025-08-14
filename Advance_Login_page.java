import java.awt.*;
import java.awt.event.*;

class Advance_Login_page extends Frame implements ActionListener {
    Label lblLogin;
    Label lblUsername;
    Label lblPassword;
    TextField tfUsername;
    TextField tfPassword;
    Button btnSubmit;
    Button btnClose;

    Advance_Login_page() {
        lblLogin = new Label("Login Details");
        lblUsername = new Label("Username");
        lblPassword = new Label("Password");
        tfUsername = new TextField();
        tfPassword = new TextField();
        btnSubmit = new Button("Submit");
        btnClose = new Button("Close");

        // Setting password field to hide characters
        tfPassword.setEchoChar('*');

        setLayout(null);
        lblLogin.setBounds(200, 50, 100, 20);
        lblUsername.setBounds(80, 100, 70, 20);
        tfUsername.setBounds(180, 100, 100, 20);
        lblPassword.setBounds(80, 150, 70, 20);
        tfPassword.setBounds(180, 150, 100, 20);
        btnSubmit.setBounds(100, 200, 100, 20);
        btnClose.setBounds(220, 200, 100, 20);

        add(lblLogin);
        add(lblUsername);
        add(lblPassword);
        add(tfUsername);
        add(tfPassword);
        add(btnSubmit);
        add(btnClose);

        // Adding action listener to buttons
        btnSubmit.addActionListener(this);
        btnClose.addActionListener(this);

        // Handling window close event
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    // Action listener method
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSubmit) {
            // Handle submit button action
            String username = tfUsername.getText();
            String password = tfPassword.getText();
            // Perform authentication or any other action here
            System.out.println("Username: " + username);
            System.out.println("Password: " + password);
        } else if (e.getSource() == btnClose) {
            // Handle close button action
            dispose(); // Close the window
        }
    }

    public static void main(String[] args) {
        Advance_Login_page put = new Advance_Login_page();
        put.setVisible(true);
        put.setSize(500, 300);
    }
}
