import java.awt.*;
import java.awt.event.*;

public class test extends Frame implements ActionListener
{
    Label lblLogin;
    Label lblUsername;
    Label lblPassword;
    TextField tfUsername;
    TextField tfPassword;
    Button btnSubmit;
    Button btnClose;
    Button btnAdd;
    Button btnOne;
    String a = "";

    test()
    {
        lblLogin=new Label("Login Delails");
        lblUsername=new Label("Username");
        lblPassword=new Label("Password");
        tfUsername=new TextField();
        tfPassword=new TextField();
        btnSubmit = new Button("Submit");
        btnClose=new Button("Close");
        btnAdd=new Button("+");
        btnOne=new Button("1");

        setLayout(null);
        lblLogin.setBounds(200,50,100,20);
        lblUsername.setBounds(200,50,100,20);
        tfUsername.setBounds(80,100,70,20);
        lblPassword.setBounds(80,150,70,20);
        tfPassword.setBounds(180,150,70,20);
        btnSubmit.setBounds(100,200,100,20);
        btnClose.setBounds(220,200,100,20);
        btnAdd.setBounds(150,250,20,2);
        btnOne.setBounds(180,250,20,20);

        add(lblLogin);
        add(lblUsername);
        add(lblPassword);
        add(tfUsername);
        add(tfPassword);
        add(btnSubmit);
        add(btnClose);
        add(btnAdd);
        add(btnOne);
        btnOne.addActionListener(this);
        //btnTwo.addActionListener(this);
    }

    public void actionPerformed(ActionEvent ae)
    {
        a = a+btnOne.getLabel();
        tfUsername.setText(a);

        // a = a+btntwo.getLabel();
        // tfUsername.setText(a);
    }
    public static void main(String[] args) 
    {
        test f = new test();
        f.setVisible(true);
        f.setSize(400,400);   
    }

}
