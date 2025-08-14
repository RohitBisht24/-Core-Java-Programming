import java.awt.*;

class Login extends Frame
{
    Label lblPassword; 
    Label lblLogin;
    Label lblUsername; 
    TextField tfUsername;
    Button btnSubmit; 
    TextField tfPassword;   
    Button btnClose;

    Login()
    {
        lblUsername=new Label("Username");
        lblLogin=new Label("Login Details"); 
        tfUsername=new TextField();
        lblPassword=new Label("Password");
        btnSubmit=new Button("Submit");
        tfPassword=new TextField();
        btnClose=new Button("Close");

        setLayout(null);
        lblLogin.setBounds (200,50,100,20); 
        lblUsername.setBounds(80,100,70,20); 
        tfUsername.setBounds (180,100,70,20); 
        lblPassword.setBounds (80,150,70,20); 
        tfPassword.setBounds(180,150,70,20); 
        btnSubmit.setBounds (100,200,100,20); 
        btnClose.setBounds (220, 200, 100,20);

        add(lblLogin); 
        add(lblUsername); 
        add(lblPassword); 
        add(tfUsername); 
        add(tfPassword); 
        add(btnSubmit);
        add(btnClose);  
    }  

    public static void main(String[] args)
    {
        Login f=new Login(); 
        f.setVisible(true); 
        f.setSize(500,400);
    }
}
