package Program;
import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import Admin.*;

public class MainFrame extends JFrame{
    private static final long serialVersionUID = 1L;
	Connection conn;
	private Connection getConnection()
	{
		String url = "jdbc:sqlserver://localhost:1433;databaseName=QLSHOP;encrypt=true;trustServerCertificate=true";
		String user = "sa";
		String password = "123456"; // 	

		try
		{
			Connection conn = DriverManager.getConnection(url, user, password);
			System.out.println("Kết nối thành công!");
			return conn;
		}
		catch(Exception e) 
		{
			System.out.println("Error: " + e.toString());
		}
		return null;
	}
	public MainFrame() {
		conn = getConnection();
		if (conn == null) System.exit(0);
		
        setTitle("Clothes Store");
        setSize(1500, 800);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        CardLayout cardLayout = new CardLayout();
        JPanel container = new JPanel(cardLayout);

        container.add(new ManageStaff(container, conn), "Manage Staff");
        container.add(new ManageProducts(container, conn), "Manage Product");

        add(container);
        setVisible(true);
    }
    public static void main(String[] args) {
        new Program.Login(); 
    }
}

