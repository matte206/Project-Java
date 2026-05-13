package Program;
import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import Admin.*;

public class MainFrame extends JFrame{
	Connection conn;
	private Connection getConnection()
	{
		//Trong folder Java\Lý Thuyết
		String url = "jdbc:sqlserver://localhost:1433;databaseName=QLSHOP;encrypt=true;trustServerCertificate=true";
		String user = "sa";
		String password = "Sa@1234567890"; // 	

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
	public static void main(String[] args)
	{
		new MainFrame();
	}
}

