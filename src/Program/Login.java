package Program;

import Staff.SalesStaff;
import java.awt.*;
import javax.swing.*;
import java.sql.*;

public class Login extends JFrame {
    private static final long serialVersionUID = 1L;

    String url = "jdbc:sqlserver://localhost:1433;databaseName=QLSHOP;encrypt=true;trustServerCertificate=true;";
    String user = "sa";
    String password = "123456";

    JTextField txtUsername;
    JPasswordField txtPassword;
    JComboBox<String> cbRole;

    Color pastelPink =  new Color(255, 175, 175);
    Color hotPink = new Color(255, 175, 175);

    public Login() {
        setTitle("System Login");
        setSize(500, 400); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel pnl = new JPanel(new GridBagLayout());
        pnl.setBackground(new Color(255, 215, 215));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15); 
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitle = new JLabel("GIRL FASHION STORE", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setForeground(new Color(125, 70, 150));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        pnl.add(lblTitle, gbc);

        // Role
        gbc.gridwidth = 1; gbc.gridy = 1;
        JLabel lblRole = new JLabel("Role:");
        lblRole.setFont(new Font("Arial", Font.BOLD, 14));
        pnl.add(lblRole, gbc);
        
        cbRole = new JComboBox<>(new String[]{"Staff", "Admin"});
        cbRole.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 1;
        pnl.add(cbRole, gbc);

        // User
        gbc.gridx = 0; gbc.gridy = 2;
        JLabel lblUser = new JLabel("User ID:");
        lblUser.setFont(new Font("Arial", Font.BOLD, 14));
        pnl.add(lblUser, gbc);
        
        txtUsername = new JTextField(15);
        txtUsername.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 1;
        pnl.add(txtUsername, gbc);

        // Pass
        gbc.gridx = 0; gbc.gridy = 3;
        JLabel lblPass = new JLabel("Password:");
        lblPass.setFont(new Font("Arial", Font.BOLD, 14));
        pnl.add(lblPass, gbc);
        
        txtPassword = new JPasswordField(15);
        txtPassword.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 1;
        pnl.add(txtPassword, gbc);

        JButton btnLogin = new JButton("Login");
        btnLogin.setFont(new Font("Arial", Font.BOLD, 16));
        btnLogin.setForeground(Color.BLACK);
        btnLogin.setBackground(hotPink); 
        btnLogin.setFocusPainted(false);
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        pnl.add(btnLogin, gbc);

        add(pnl);

        btnLogin.addActionListener(e -> handleLogin());
        setVisible(true);
    }

    private void handleLogin() {
        String role = cbRole.getSelectedItem().toString();
        String uname = txtUsername.getText().trim();
        String pass = new String(txtPassword.getPassword());

        if (uname.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter all information!", "Notification", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            if (role.equals("Admin")) {
                String sql = "SELECT * FROM Admin WHERE name = ? AND password = ?";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, uname);
                ps.setString(2, pass);
                if (ps.executeQuery().next()) {
                    new MainFrame().setVisible(true);
                    this.dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Wrong Admin name or password!");
                }
            } else {
                try {
                    int staffId = Integer.parseInt(uname);
                    String sql = "SELECT * FROM Staff WHERE id_staff = ? AND password = ?";
                    PreparedStatement ps = conn.prepareStatement(sql);
                    ps.setInt(1, staffId);
                    ps.setString(2, pass);
                    if (ps.executeQuery().next()) {
                        new SalesStaff(staffId).setVisible(true);
                        this.dispose();
                    } else {
                        JOptionPane.showMessageDialog(this, "Wrong Staff ID or password!");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Staff ID must be a number!");
                }
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Connection Error: " + ex.getMessage());
        }
    }
}