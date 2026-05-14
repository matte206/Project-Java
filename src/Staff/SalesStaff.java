package Staff; 

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class SalesStaff extends JFrame {
    private static final long serialVersionUID = 1L;
    String url = "jdbc:sqlserver://localhost:1433;databaseName=QLSHOP;encrypt=true;trustServerCertificate=true;";
    String user = "sa";
    String password = "123456"; 

    int currentStaffId;

    JTabbedPane tabbedPane;
    JPanel pnlPersonalInfo, pnlShopping;
    JTextField txtStaffName, txtGender, txtCCCD, txtPhone;
    JTable tblProducts, tblCart;
    DefaultTableModel modelProduct, modelCart;
    JTextField txtSearch;
    JLabel lblTotal;
    double totalPrice = 0;

    Color pastelBlue = new Color(209, 233, 255);
    Color skyBlue = new Color(135, 206, 235);

    public SalesStaff(int staffId) {
        this.currentStaffId = staffId; // Lấy ID từ trang Login truyền qua

        setTitle("Sales Staff System - Pastel Edition");
        setSize(1300, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel pnlHeader = new JPanel(new GridBagLayout());
        pnlHeader.setBackground(skyBlue); // Nền xanh tone-sur-tone với giao diện

        // 1. Nút Sign Out
        JButton btnOut = new JButton("Sign out");
        btnOut.setBorder(null);
        btnOut.setBackground(new Color(100, 149, 237)); // Màu xanh đậm cho nổi bật
        btnOut.setForeground(Color.white);
        btnOut.setPreferredSize(new Dimension(100, 30));
        btnOut.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Are you sure you want to sign out?", "Sign Out Confirm", 
                JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                this.dispose(); // Đóng form bán hàng
                new Program.Login(); // Trở về màn hình Login
            }
        });

        // 2. Icon Staff và Tên
        JLabel lblStaffIcon = new JLabel("Staff");
        lblStaffIcon.setForeground(Color.white);
        lblStaffIcon.setFont(new Font("Arial", Font.BOLD, 15));
        try {
            // Tạm thời dùng icon admin.png, chị có thể đổi thành staff.png nếu có nhé
            ImageIcon icon = new ImageIcon(getClass().getResource("/image/admin.png")); 
            lblStaffIcon.setIcon(icon);
        } catch (Exception ex) {}

        GridBagConstraints gbcHeader = new GridBagConstraints();
        
        // Căn nút Sign out sang góc TRÁI
        gbcHeader.gridx = 0;
        gbcHeader.gridy = 0;
        gbcHeader.weightx = 1; 
        gbcHeader.weighty = 1; 
        gbcHeader.fill = GridBagConstraints.NONE;
        gbcHeader.anchor = GridBagConstraints.WEST;
        gbcHeader.insets = new Insets(10, 20, 10, 10); 
        pnlHeader.add(btnOut, gbcHeader);

        // Căn Icon Staff sang góc PHẢI
        gbcHeader.gridx = 1;
        gbcHeader.anchor = GridBagConstraints.EAST;
        gbcHeader.insets = new Insets(10, 10, 10, 20); 
        pnlHeader.add(lblStaffIcon, gbcHeader);

        tabbedPane = new JTabbedPane();
        tabbedPane.setBackground(skyBlue);

        initPersonalInfoTab();
        initShoppingTab();

        tabbedPane.addTab("Personal Info", pnlPersonalInfo);
        tabbedPane.addTab("Shopping", pnlShopping);

        JLabel lblTab1 = new JLabel("Personal Info", SwingConstants.CENTER);
        lblTab1.setPreferredSize(new Dimension(618,30)); 
        lblTab1.setFont(new Font("Arial", Font.BOLD, 14));
        tabbedPane.setTabComponentAt(0, lblTab1); 

        JLabel lblTab2 = new JLabel("Shopping", SwingConstants.CENTER);
        lblTab2.setPreferredSize(new Dimension(618,30));
        lblTab2.setFont(new Font("Arial", Font.BOLD, 14));
        tabbedPane.setTabComponentAt(1, lblTab2); 

        // Chia bố cục lại: Header nằm trên cùng (NORTH), TabbedPane ở giữa (CENTER)
        setLayout(new BorderLayout());
        add(pnlHeader, BorderLayout.NORTH);
        add(tabbedPane, BorderLayout.CENTER);
        
        loadStaffData();
        loadProductData("");
        
        // ✨ Lấy tên thật của nhân viên (ví dụ: Ngọc Trân) từ SQL đắp lên chữ Staff
        lblStaffIcon.setText("Staff: " + txtStaffName.getText());

        setVisible(true);
    }
    void initPersonalInfoTab() {
        pnlPersonalInfo = new JPanel(new GridBagLayout());
        pnlPersonalInfo.setBackground(pastelBlue);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        String[] labels = {"Full Name:", "Gender:", "ID Card (CCCD):", "Phone Number:"};
        JTextField[] fields = {
            txtStaffName = new JTextField(25),
            txtGender = new JTextField(25),
            txtCCCD = new JTextField(25),
            txtPhone = new JTextField(25)
        };

        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0; gbc.gridy = i;
            pnlPersonalInfo.add(new JLabel(labels[i]), gbc);
            
            fields[i].setEditable(false);
            fields[i].setBackground(Color.WHITE);
            fields[i].setFont(new Font("Arial", Font.PLAIN, 16));
            gbc.gridx = 1;
            pnlPersonalInfo.add(fields[i], gbc);
        }
    }

    void initShoppingTab() {
        pnlShopping = new JPanel(new BorderLayout());
        pnlShopping.setBackground(pastelBlue);

        JPanel pnlTop = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));
        pnlTop.setBackground(skyBlue);
        pnlTop.add(new JLabel("Search Product:"));
        txtSearch = new JTextField(30);
        pnlTop.add(txtSearch);
        JButton btnSearch = new JButton("Search");
        pnlTop.add(btnSearch);

        JPanel pnlCenter = new JPanel(new GridLayout(1, 2, 10, 0));
        pnlCenter.setBackground(pastelBlue);

        modelProduct = new DefaultTableModel(new String[]{"Var ID", "Product Name", "Size", "Color", "Price", "Stock", "Prod ID"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        tblProducts = new JTable(modelProduct);
        tblProducts.getColumnModel().getColumn(6).setMinWidth(0);
        tblProducts.getColumnModel().getColumn(6).setMaxWidth(0);
        pnlCenter.add(new JScrollPane(tblProducts));

        modelCart = new DefaultTableModel(new String[]{"Var ID", "Product Name", "Size", "Color", "Price", "Qty", "Subtotal", "Prod ID"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 2 || column == 3 || column == 5;
            }
        };
        tblCart = new JTable(modelCart);
        tblCart.getColumnModel().getColumn(7).setMinWidth(0); 
        tblCart.getColumnModel().getColumn(7).setMaxWidth(0);
        tblCart.putClientProperty("terminateEditOnFocusLost", Boolean.TRUE);
        pnlCenter.add(new JScrollPane(tblCart));
        
        JComboBox<String> cbSize = new JComboBox<>();
        tblCart.getColumnModel().getColumn(2).setCellEditor(new DefaultCellEditor(cbSize) {
            @Override
            public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
                cbSize.removeAllItems();
                String idProd = table.getValueAt(row, 7).toString(); 
                try (Connection conn = DriverManager.getConnection(url, user, password)) {
                    String sql = "SELECT DISTINCT size FROM ProductVariant WHERE id_product = ?";
                    PreparedStatement ps = conn.prepareStatement(sql);
                    ps.setString(1, idProd);
                    ResultSet rs = ps.executeQuery();
                    while (rs.next()) cbSize.addItem(rs.getString("size"));
                } catch (Exception ex) {}
                return super.getTableCellEditorComponent(table, value, isSelected, row, column);
            }
        });

        JComboBox<String> cbColor = new JComboBox<>();
        tblCart.getColumnModel().getColumn(3).setCellEditor(new DefaultCellEditor(cbColor) {
            @Override
            public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
                cbColor.removeAllItems();
                String idProd = table.getValueAt(row, 7).toString();
                String currentSize = table.getValueAt(row, 2).toString(); 
                try (Connection conn = DriverManager.getConnection(url, user, password)) {
                    String sql = "SELECT DISTINCT color FROM ProductVariant WHERE id_product = ? AND size = ?";
                    PreparedStatement ps = conn.prepareStatement(sql);
                    ps.setString(1, idProd);
                    ps.setString(2, currentSize);
                    ResultSet rs = ps.executeQuery();
                    while (rs.next()) cbColor.addItem(rs.getString("color"));
                } catch (Exception ex) {}
                return super.getTableCellEditorComponent(table, value, isSelected, row, column);
            }
        });
        
        modelCart.addTableModelListener(e -> {
            if (e.getType() == javax.swing.event.TableModelEvent.UPDATE) { 
                int row = e.getFirstRow();
                int col = e.getColumn();
                
                if (col == 2 || col == 3) {
                    try {
                        String idProd = modelCart.getValueAt(row, 7).toString();
                        String size = modelCart.getValueAt(row, 2).toString();
                        String color = modelCart.getValueAt(row, 3).toString();
                        
                        try (Connection conn = DriverManager.getConnection(url, user, password)) {
                            String sql = "SELECT id_variant, price FROM ProductVariant WHERE id_product = ? AND size = ? AND color = ?";
                            PreparedStatement ps = conn.prepareStatement(sql);
                            ps.setString(1, idProd); ps.setString(2, size); ps.setString(3, color);
                            ResultSet rs = ps.executeQuery();
                            
                            if (rs.next()) {
                                String newIdVar = rs.getString("id_variant");
                                double newPrice = rs.getDouble("price");
                                
                                SwingUtilities.invokeLater(() -> {
                                    modelCart.setValueAt(newIdVar, row, 0); 
                                    modelCart.setValueAt(newPrice, row, 4); 
                                    int qty = Integer.parseInt(modelCart.getValueAt(row, 5).toString());
                                    modelCart.setValueAt(qty * newPrice, row, 6); 
                                    updateTotalPrice();
                                });
                            } else {
                                if (col == 2) { 
                                    String sqlFix = "SELECT TOP 1 id_variant, color, price FROM ProductVariant WHERE id_product = ? AND size = ?";
                                    PreparedStatement psFix = conn.prepareStatement(sqlFix);
                                    psFix.setString(1, idProd); psFix.setString(2, size);
                                    ResultSet rsFix = psFix.executeQuery();
                                    if (rsFix.next()) {
                                        String validColor = rsFix.getString("color");
                                        String validId = rsFix.getString("id_variant"); 
                                        double validPrice = rsFix.getDouble("price");
                                        
                                        SwingUtilities.invokeLater(() -> {
                                            modelCart.setValueAt(validColor, row, 3);
                                            modelCart.setValueAt(validId, row, 0);
                                            modelCart.setValueAt(validPrice, row, 4);
                                            int qty = Integer.parseInt(modelCart.getValueAt(row, 5).toString());
                                            modelCart.setValueAt(qty * validPrice, row, 6);
                                            updateTotalPrice();
                                        });
                                    }
                                }
                            }
                        }
                    } catch (Exception ex) {}
                }
                
                if (col == 5) {
                    try {
                        int newQty = Integer.parseInt(modelCart.getValueAt(row, 5).toString());
                        double price = Double.parseDouble(modelCart.getValueAt(row, 4).toString());
                        SwingUtilities.invokeLater(() -> {
                            modelCart.setValueAt(newQty * price, row, 6); 
                            updateTotalPrice(); 
                        });
                    } catch (Exception ex) { }
                }
            }
        });

        JPanel pnlBottom = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 10));
        pnlBottom.setBackground(skyBlue);
        
        JButton btnAddCart = new JButton("Add to Cart");
        JButton btnRemoveCart = new JButton("Remove from Cart");
        JButton btnPay = new JButton("Pay & Print Invoice");
        lblTotal = new JLabel("Total: 0 VND");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 18));

        pnlBottom.add(btnAddCart);
        pnlBottom.add(btnRemoveCart);
        pnlBottom.add(lblTotal);
        pnlBottom.add(btnPay);

        pnlShopping.add(pnlTop, BorderLayout.NORTH);
        pnlShopping.add(pnlCenter, BorderLayout.CENTER);
        pnlShopping.add(pnlBottom, BorderLayout.SOUTH);

        btnSearch.addActionListener(e -> {
            String keyword = txtSearch.getText().trim().replaceAll("\\s+", " ").toLowerCase();
            loadProductData(keyword);
        });

        btnAddCart.addActionListener(e -> {
            int row = tblProducts.getSelectedRow();
            if (row != -1) {
                int stock = (int) tblProducts.getValueAt(row, 5);
                if (stock <= 0) {
                    JOptionPane.showMessageDialog(this, "Out of stock! 😭");
                    return;
                }
                addToCart(row);
            }
        });

        btnRemoveCart.addActionListener(e -> {
            int row = tblCart.getSelectedRow();
            if (row != -1) {
                modelCart.removeRow(row);
                updateTotalPrice();
            }
        });

        btnPay.addActionListener(e -> processPayment());
    }

    void loadStaffData() {
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            String sql = "SELECT * FROM Staff WHERE id_staff = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, currentStaffId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                txtStaffName.setText(rs.getString("name"));
                txtGender.setText(rs.getString("gender"));
                txtCCCD.setText(rs.getString("cccd"));
                txtPhone.setText(rs.getString("numberPhone"));
            }
        } catch (Exception e) {}
    }

    void loadProductData(String keyword) {
        modelProduct.setRowCount(0);
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            String sql = "SELECT v.id_variant, p.name, v.size, v.color, v.price, v.number, p.id_product " +
                         "FROM ProductVariant v JOIN Product p ON v.id_product = p.id_product " +
                         "WHERE LOWER(p.name) LIKE ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, "%" + keyword + "%");
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                modelProduct.addRow(new Object[]{
                    rs.getString("id_variant"), 
                    rs.getString("name"),
                    rs.getString("size"), 
                    rs.getString("color"),
                    rs.getDouble("price"), 
                    rs.getInt("number"),
                    rs.getString("id_product") 
                });
            }
        } catch (Exception e) {}
    }

    void addToCart(int row) {
        String idVar = tblProducts.getValueAt(row, 0).toString();
        String name = tblProducts.getValueAt(row, 1).toString();
        String size = tblProducts.getValueAt(row, 2).toString();
        String color = tblProducts.getValueAt(row, 3).toString();
        double price = Double.parseDouble(tblProducts.getValueAt(row, 4).toString());
        String idProd = tblProducts.getValueAt(row, 6).toString(); 

        for (int i = 0; i < modelCart.getRowCount(); i++) {
            if (modelCart.getValueAt(i, 0).toString().equals(idVar)) {
                int currentQty = Integer.parseInt(modelCart.getValueAt(i, 5).toString());
                modelCart.setValueAt(currentQty + 1, i, 5); 
                return; 
            }
        }
        modelCart.addRow(new Object[]{idVar, name, size, color, price, 1, price, idProd});
        updateTotalPrice();
    }

    void updateTotalPrice() {
        totalPrice = 0;
        for (int i = 0; i < modelCart.getRowCount(); i++) {
            totalPrice += Double.parseDouble(modelCart.getValueAt(i, 6).toString());
        }
        DecimalFormat df = new DecimalFormat("#,###");
        lblTotal.setText("Total: " + df.format(totalPrice) + " VND");
    }

    String generateBillId(Connection conn) throws SQLException {
        String datePrefix = new SimpleDateFormat("ddMMyy").format(new Date()); 
        String sql = "SELECT MAX(id) FROM Bill WHERE id LIKE ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, datePrefix + "%");
        ResultSet rs = ps.executeQuery();
        
        if (rs.next() && rs.getString(1) != null) {
            String maxId = rs.getString(1); 
            int seq = Integer.parseInt(maxId.substring(6)) + 1; 
            return datePrefix + String.format("%04d", seq); 
        }
        return datePrefix + "0001"; 
    }

    void processPayment() {
        if (modelCart.getRowCount() == 0) return;

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            conn.setAutoCommit(false);
            
            String billId = generateBillId(conn);
            
            String sqlBill = "INSERT INTO Bill (id, time, id_staff, total_price) VALUES (?, GETDATE(), ?, ?)";
            PreparedStatement psBill = conn.prepareStatement(sqlBill);
            psBill.setString(1, billId);
            psBill.setInt(2, currentStaffId);
            psBill.setDouble(3, totalPrice);
            psBill.executeUpdate();

            String sqlDetail = "INSERT INTO Bill_Product (id_product_bill, id_bill, id_variant, number, total_price) VALUES (?, ?, ?, ?, ?)";
            String sqlUpdateStock = "UPDATE ProductVariant SET number = number - ? WHERE id_variant = ?";
            
            for (int i = 0; i < modelCart.getRowCount(); i++) {
                String idVar = modelCart.getValueAt(i, 0).toString(); 
                int qty = Integer.parseInt(modelCart.getValueAt(i, 5).toString());
                double subTotal = Double.parseDouble(modelCart.getValueAt(i, 6).toString());
                
                String detailId = billId + "-" + (i + 1);

                PreparedStatement psDetail = conn.prepareStatement(sqlDetail);
                psDetail.setString(1, detailId);
                psDetail.setString(2, billId);
                psDetail.setString(3, idVar);
                psDetail.setInt(4, qty);
                psDetail.setDouble(5, subTotal);
                psDetail.executeUpdate();

                PreparedStatement psStock = conn.prepareStatement(sqlUpdateStock);
                psStock.setInt(1, qty);
                psStock.setString(2, idVar);
                psStock.executeUpdate();
            }

            conn.commit();
            printInvoice(billId); 
            modelCart.setRowCount(0);
            updateTotalPrice();
            loadProductData(""); 
            JOptionPane.showMessageDialog(this, "   Payment Successful!");

        } catch (Exception e) { 
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Payment Error: " + e.getMessage());
        }
    }

    void printInvoice(String billId) {
        java.time.LocalDateTime now = java.time.LocalDateTime.now();
        java.time.format.DateTimeFormatter dtf = java.time.format.DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm:ss");
        String formattedDate = now.format(dtf);

        StringBuilder billText = new StringBuilder();
        billText.append("====================== QL SHOP INVOICE ==============================\n");
        billText.append(" Invoice ID: ").append(billId).append("\n"); 
        billText.append(" Date & Time:").append(formattedDate).append("\n"); 
        billText.append(" Staff:      ").append(txtStaffName.getText()).append("\n");
        billText.append("----------------------------------------------------------------------\n");
        
        billText.append(String.format(" %-20s %-8s %-12s %-5s %-15s\n", 
            "Product", "Size", "Color", "Quantity", "Subtotal"));
        billText.append("-----------------------------------------------------------------------\n");
        
        for (int i = 0; i < modelCart.getRowCount(); i++) {
            String name = modelCart.getValueAt(i, 1).toString();
            String size = modelCart.getValueAt(i, 2).toString();
            String color = modelCart.getValueAt(i, 3).toString();
            int qty = Integer.parseInt(modelCart.getValueAt(i, 5).toString());
            double subTotal = Double.parseDouble(modelCart.getValueAt(i, 6).toString());
            
            billText.append(String.format(" %-20s %-8s %-12s %-5d %-15.0f\n", 
                name, size, color, qty, subTotal));
        }
        
        billText.append("------------------------------------------------------------------------\n");
        DecimalFormat df = new DecimalFormat("#,###");
        billText.append(" TOTAL: ").append(df.format(totalPrice)).append(" VND\n");
        billText.append("======================================================================== \n");

        JTextArea textArea = new JTextArea(billText.toString());
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        textArea.setEditable(false);
        textArea.setMargin(new Insets(10, 10, 10, 10)); 

        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(650, 500)); 

        JOptionPane.showMessageDialog(this, scrollPane, "Digital Invoice", JOptionPane.PLAIN_MESSAGE);
    }
}