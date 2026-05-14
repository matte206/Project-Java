package Admin;
import Models.*;

import java.awt.*;
import java.awt.event.*;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.Normalizer;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ManageProducts extends JPanel implements ActionListener, MouseListener{
	Connection conn;
	JPanel container;
    JButton btn1, btn2, btn3, btnOut, btnClear;
    JButton btnAdd1, btnUpd1, btnDel1;
    JButton btnAdd2, btnUpd2, btnDel2;
    JTable tableList, tableProduct, tableProductVariant;
    JLabel lbl1, lbl2, lblCon;
    JTextField txt1;
    JRadioButton rdList, rdPro;
    ButtonGroup group;
    
    private void getAllCategories() {
		try {
			Statement stm = conn.createStatement();
			ResultSet re = stm.executeQuery("SELECT * FROM Category");
			DefaultTableModel model = (DefaultTableModel)tableList.getModel();
			model.setRowCount(0);
			while (re.next()) {
				model.addRow(new Object[]{re.getInt(1), re.getNString(2)});
			}
		}
		catch (Exception e){
			System.out.println("Lỗi: " + e.toString());
		}
		
		getProducts(0);
		getProductVariants("");
	}
	
	private void insertCategory(Category c) {
		try {
	        PreparedStatement ps = conn.prepareStatement("INSERT INTO Category(name) VALUES (?)");
	        
	        //String name = Normalizer.normalize(s.name.substring(0, 2), Normalizer.Form.NFD).replaceAll("\\p{InCombiningDiacriticalMarks}+", "").toUpperCase();
	        
            ps.setString(1, c.name);
 
            ps.executeUpdate();
            
            ps.close();
		}
		catch (Exception e){
			System.out.println("Lỗi: " + e.toString());
			lblCon.setText("Thêm danh mục thất bại");

			Timer timer = new Timer(3000, e1 -> {
			    lblCon.setText("");
			});
			timer.setRepeats(false);
			timer.start();
		}
		
		getAllCategories();
		getProducts(0);
		getProductVariants("");
		lblCon.setText("Thêm danh mục thành công");
		lblCon.setForeground(Color.green.darker().darker());

		Timer timer = new Timer(3000, e1 -> {
		    lblCon.setText("");
		    lblCon.setForeground(Color.red);
		});
		timer.setRepeats(false);
		timer.start();
	}
	
	private void updateCategory(Category c) {
		try {
			PreparedStatement ps = conn.prepareStatement("UPDATE Category SET name = ? WHERE category_id = ?");
			
			ps.setString(1, c.name);
			ps.setInt(2, c.category_id);
			
			ps.executeUpdate();
			
			ps.close();
		}
		catch (Exception e){
			System.out.println("Lỗi: " + e.toString());
			lblCon.setText("Cập nhật thông tin danh mục thất bại");

			Timer timer = new Timer(3000, e1 -> {
			    lblCon.setText("");
			});
			timer.setRepeats(false);
			timer.start();
		}
		
		getAllCategories();
		getProducts(0);
		getProductVariants("");
		lblCon.setText("Đã cập nhập thông tin danh mục");
		lblCon.setForeground(Color.green.darker().darker());

		Timer timer = new Timer(3000, e1 -> {
		    lblCon.setText("");
		    lblCon.setForeground(Color.red);
		});
		timer.setRepeats(false);
		timer.start();
	}
	
	private void deleteCategory(Category c) {
		try {
			Statement stm = conn.createStatement();

			stm.executeUpdate("DELETE FROM Category WHERE category_id = " + c.category_id);

		}
		catch (Exception e){
			System.out.println("Lỗi: " + e.toString());
			lblCon.setText("Xóa danh mục thất bại");

			Timer timer = new Timer(3000, e1 -> {
			    lblCon.setText("");
			});
			timer.setRepeats(false);
			timer.start();
		}
		
		getAllCategories();
		getProducts(c.category_id);
		getProductVariants("");
		lblCon.setText("Xóa danh mục thành công");
		lblCon.setForeground(Color.green.darker().darker());

		Timer timer = new Timer(3000, e1 -> {
		    lblCon.setText("");
		    lblCon.setForeground(Color.red);
		});
		timer.setRepeats(false);
		timer.start();
	}
	
	private void getProducts(int category_id) {
		try {
			Statement stm = conn.createStatement();
			ResultSet re = stm.executeQuery("SELECT * FROM Product WHERE category_id = " + Integer.toString(category_id));
			DefaultTableModel model = (DefaultTableModel)tableProduct.getModel();
			model.setRowCount(0);
			while (re.next()) {
				model.addRow(new Object[]{re.getString(1), re.getNString(2), re.getNString(3), re.getInt(4)});
			}
		}
		catch (Exception e){
			System.out.println("Lỗi: " + e.toString());
		}
		getProductVariants("");
	}
	
	private void getAllProducts() {
		try {
			Statement stm = conn.createStatement();
			ResultSet re = stm.executeQuery("SELECT * FROM Product");
			DefaultTableModel model = (DefaultTableModel)tableProduct.getModel();
			model.setRowCount(0);
			while (re.next()) {
				model.addRow(new Object[]{re.getString(1), re.getNString(2), re.getNString(3), re.getInt(4)});
			}
		}
		catch (Exception e){
			System.out.println("Lỗi: " + e.toString());
		}
		getProductVariants("");
	}
	
	private void insertProduct(Product p) {
		try {
			String sql =
				    "SELECT c.category_id, c.name, COUNT(p.id_product) AS total_product " +
				    "FROM Category c " +
				    "LEFT JOIN Product p ON c.category_id = p.category_id " +
				    "WHERE c.category_id = ? " +
				    "GROUP BY c.category_id, c.name";

				PreparedStatement psQuery = conn.prepareStatement(sql);
				psQuery.setInt(1, p.category_id);

				ResultSet re = psQuery.executeQuery();

				if (!re.next()) {
				    throw new Exception("Không có id danh mục");
				}

				String name = re.getString(2);
				int count = re.getInt(3);

				String prefix = Normalizer.normalize(name.substring(0, 2),
				        Normalizer.Form.NFD)
				        .replaceAll("\\p{InCombiningDiacriticalMarks}+", "")
				        .toUpperCase();

				String id = prefix + (count + 1);

				PreparedStatement ps = conn.prepareStatement(
				    "INSERT INTO Product(id_product, name, brand, category_id) VALUES (?, ?, ?, ?)"
				);

				ps.setString(1, id);
				ps.setString(2, p.name);
				ps.setString(3, p.brand);
				ps.setInt(4, p.category_id);

				ps.executeUpdate();

				ps.close();
				psQuery.close();
		}
		catch (Exception e){
			System.out.println("Lỗi: " + e.toString());
			lblCon.setText("Thêm sản phẩm thất bại");

			Timer timer = new Timer(3000, e1 -> {
			    lblCon.setText("");
			});
			timer.setRepeats(false);
			timer.start();
		}
		
		getProducts(p.category_id);
		getProductVariants("");
		lblCon.setText("Thêm sản phẩm thành công");
		lblCon.setForeground(Color.green.darker().darker());

		Timer timer = new Timer(3000, e1 -> {
		    lblCon.setText("");
		    lblCon.setForeground(Color.red);
		});
		timer.setRepeats(false);
		timer.start();
	}
	
	private void updateProduct(Product p) {
		try {
			PreparedStatement ps = conn.prepareStatement("UPDATE Product SET name = ?, brand = ? WHERE id_product = ?");
			
			ps.setNString(1, p.name);
			ps.setNString(2, p.brand);
			ps.setString(3, p.id_product);
			
			ps.executeUpdate();
			
			ps.close();
		}
		catch (Exception e){
			System.out.println("Lỗi: " + e.toString());
			lblCon.setText("Cập nhật thông tin sản phẩm thất bại");

			Timer timer = new Timer(3000, e1 -> {
			    lblCon.setText("");
			});
			timer.setRepeats(false);
			timer.start();
		}
		
		getProducts(p.category_id);
		getProductVariants("");
		lblCon.setText("Đã cập nhập thông tin sản phẩm");
		lblCon.setForeground(Color.green.darker().darker());

		Timer timer = new Timer(3000, e1 -> {
		    lblCon.setText("");
		    lblCon.setForeground(Color.red);
		});
		timer.setRepeats(false);
		timer.start();
	}
	
	private void deleteProduct(Product p) {
		try {
			Statement stm = conn.createStatement();

			stm.executeUpdate("DELETE FROM Product WHERE id_product = '" + p.id_product + "'"); 

		}
		catch (Exception e){
			System.out.println("Lỗi: " + e.toString());
			lblCon.setText("Xóa sản phẩm thất bại");

			Timer timer = new Timer(3000, e1 -> {
			    lblCon.setText("");
			});
			timer.setRepeats(false);
			timer.start();
		}
		
		getProducts(p.category_id);
		getProductVariants(p.id_product);
		lblCon.setText("Xóa sản phẩm thành công");
		lblCon.setForeground(Color.green.darker().darker());

		Timer timer = new Timer(3000, e1 -> {
		    lblCon.setText("");
		    lblCon.setForeground(Color.red);
		});
		timer.setRepeats(false);
		timer.start();
	}
	
	private void getProductVariants(String id_product) {
		try {
			Statement stm = conn.createStatement();
			ResultSet re = stm.executeQuery("SELECT * FROM ProductVariant WHERE id_product = '" + id_product + "'");
			DefaultTableModel model = (DefaultTableModel)tableProductVariant.getModel();
			model.setRowCount(0);
			while (re.next()) {
				model.addRow(new Object[]{re.getString(1), re.getString(2), re.getNString(3), re.getNString(4), re.getBigDecimal(5), re.getInt(6)});
			}
		}
		catch (Exception e){
			System.out.println("Lỗi: " + e.toString());
		}
	}
	
	
	private void insertProductVariant(ProductVariant p) {
		try {
			String sql = "SELECT COUNT(*) FROM ProductVariant WHERE id_product = ?";

			PreparedStatement psCount = conn.prepareStatement(sql);
			psCount.setString(1, p.id_product);

			ResultSet re = psCount.executeQuery();

			if (!re.next()) {
			    throw new Exception("Không có dữ liệu");
			}

			int count = re.getInt(1);

			String id = p.id_product + "-" + (count + 1);

			PreparedStatement ps = conn.prepareStatement(
			    "INSERT INTO ProductVariant(id_variant, id_product, size, color, price, number) VALUES (?, ?, ?, ?, ?, ?)"
			);

			ps.setString(1, id);
			ps.setString(2, p.id_product);
			ps.setString(3, p.size);
			ps.setString(4, p.color);
			ps.setBigDecimal(5, p.price);
			ps.setInt(6, p.number);

			ps.executeUpdate();

			ps.close();
			psCount.close();
		}
		catch (Exception e){
			System.out.println("Lỗi: " + e.toString());
			lblCon.setText("Thêm biến thể sản phẩm thất bại");

			Timer timer = new Timer(3000, e1 -> {
			    lblCon.setText("");
			});
			timer.setRepeats(false);
			timer.start();
		}
		
		getProductVariants(p.id_product);
		lblCon.setText("Thêm biến thể sản phẩm thành công");
		lblCon.setForeground(Color.green.darker().darker());

		Timer timer = new Timer(3000, e1 -> {
		    lblCon.setText("");
		    lblCon.setForeground(Color.red);
		});
		timer.setRepeats(false);
		timer.start();
	}
	
	private void updateProductVariant(ProductVariant p) {
		try {
			PreparedStatement ps = conn.prepareStatement("UPDATE ProductVariant SET size = ?, color = ?, price = ?, number = ? WHERE id_variant = ?");
			
			ps.setString(1, p.size);
            ps.setString(2, p.color);
            ps.setBigDecimal(3, p.price);
            ps.setInt(4, p.number);
            ps.setString(5, p.id_variant);
			
			ps.executeUpdate();
			
			ps.close();
		}
		catch (Exception e){
			System.out.println("Lỗi: " + e.toString());
			lblCon.setText("Cập nhật thông tin biến thể sản phẩm thất bại");

			Timer timer = new Timer(3000, e1 -> {
			    lblCon.setText("");
			});
			timer.setRepeats(false);
			timer.start();
		}
		
		getProductVariants(p.id_product);
		lblCon.setText("Đã cập nhập biến thể thông tin sản phẩm");
		lblCon.setForeground(Color.green.darker().darker());

		Timer timer = new Timer(3000, e1 -> {
		    lblCon.setText("");
		    lblCon.setForeground(Color.red);
		});
		timer.setRepeats(false);
		timer.start();
	}
	
	private void deleteProductVariant(ProductVariant p) {
		try {
			Statement stm = conn.createStatement();

			stm.executeUpdate("DELETE FROM ProductVariant WHERE id_variant = '" + p.id_variant + "'");

		}
		catch (Exception e){
			System.out.println("Lỗi: " + e.toString());
			lblCon.setText("Xóa sản phẩm thất bại");

			Timer timer = new Timer(3000, e1 -> {
			    lblCon.setText("");
			});
			timer.setRepeats(false);
			timer.start();
		}
		
		getProductVariants(p.id_product);
		lblCon.setText("Xóa sản phẩm thành công");
		lblCon.setForeground(Color.green.darker().darker());

		Timer timer = new Timer(3000, e1 -> {
		    lblCon.setText("");
		    lblCon.setForeground(Color.red);
		});
		timer.setRepeats(false);
		timer.start();
	}

    void styleTable(JTable table) {
        table.setShowGrid(true);
        table.setGridColor(new Color(220, 220, 220));
        table.setBackground(Color.WHITE);
        table.setRowHeight(25);

        table.getTableHeader().setBackground(Color.white);
        table.getTableHeader().setForeground(Color.pink.darker().darker());
        table.addMouseListener(this);
    }

    JButton createButton(String text) {
        JButton b = new JButton(text);
        b.setForeground(Color.pink.darker());
        b.setBackground(Color.white);
        b.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, Color.pink.darker()));
        b.setPreferredSize(new Dimension(120, 30));
        b.addActionListener(this);
        return b;
    }
    
    boolean isEqual(String name1, String name2) {
		String[] name1s = name1.toLowerCase().split(" ");
	    String[] name2s = name2.toLowerCase().split(" ");
		
		if (name1s.length < name2s.length || name1s.length == 0) return false;
		int i = 0;
		for ( ; i < name1s.length; i++) if (name1s[i].equals(name2s[0])) break;
		if (i == name1s.length) return false;
		for (int j = 0 ; j < name2s.length; i++, j++) if (!(name1s[i].equals(name2s[j]))) return false;
		return true;
		
	}
	
	private void findList(String name) {
		getAllCategories();
		
		DefaultTableModel model = (DefaultTableModel) tableList.getModel();
		for (int i = tableList.getRowCount() - 1; i >= 0; i--) {
	        String _name = tableList.getValueAt(i, 1).toString();
	        if (!isEqual(_name, name)) {
	            model.removeRow(i);
	        }
	    }
	}
	
	private void findProduct(String name) {
		getAllProducts();
		
		DefaultTableModel model = (DefaultTableModel) tableProduct.getModel();
		for (int i = tableProduct.getRowCount() - 1; i >= 0; i--) {
	        String _name = tableProduct.getValueAt(i, 1).toString();
	        if (!isEqual(_name, name)) {
	            model.removeRow(i);
	        }
	    }
	}


    void GUI() {
        setSize(1500, 800);

        // ===== MENU =====
        btn1 = new JButton("Manage Staffs");
        btn1.addActionListener(this);
        btn2 = new JButton("Manage Products");
        btn2.addActionListener(this);
        btn3 = new JButton("Statistic");
        btn3.addActionListener(this);

        btn1.setForeground(Color.pink.darker());
		btn1.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 0, Color.pink.darker()));
		btn1.setBackground(Color.white);
        btn2.setBorder(BorderFactory.createMatteBorder(4,4,4,4,new Color(255,120,160)));
        btn2.setForeground(new Color(255,120,160));
        btn2.setBackground(Color.white);
        btn3.setForeground(Color.pink.darker());
		btn3.setBorder(BorderFactory.createMatteBorder(2, 0, 2, 2, Color.pink.darker()));
		btn3.setBackground(Color.white);

        // ===== TABLE LIST =====
        tableList = new JTable();
        DefaultTableModel model1 = new DefaultTableModel();
        model1.addColumn("Category ID");
        model1.addColumn("Name");
        tableList.setModel(model1);
        styleTable(tableList);

        // ===== TABLE PRODUCT =====
        tableProduct = new JTable();
        DefaultTableModel model2 = new DefaultTableModel();
        model2.addColumn("ID");
        model2.addColumn("Name");
        model2.addColumn("Brand");
        model2.addColumn("Category ID");
        tableProduct.setModel(model2);
        styleTable(tableProduct);
        
        // ===== TABLE PRODUCT =====
        tableProductVariant = new JTable();
        DefaultTableModel model3 = new DefaultTableModel();
        model3.addColumn("ID");
        model3.addColumn("Product ID");
        model3.addColumn("Size");
        model3.addColumn("Color");
        model3.addColumn("Price");
        model3.addColumn("Quantity");
        tableProductVariant.setModel(model3);
        styleTable(tableProductVariant);

        // ===== BUTTON =====
        btnAdd1 = createButton("Add");
        btnUpd1 = createButton("Update");
        btnDel1 = createButton("Delete");

        btnAdd2 = createButton("Add");
        btnUpd2 = createButton("Update");
        btnDel2 = createButton("Delete");

        // ===== PANEL TABLE 1 =====
        JPanel ptableProduct = new JPanel(new BorderLayout());
        ptableProduct.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 0));
        ptableProduct.setBackground(Color.pink);

        JScrollPane sp1_1 = new JScrollPane(tableList);
        sp1_1.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        sp1_1.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        sp1_1.getViewport().setBackground(Color.white);
        
        JScrollPane sp1_2 = new JScrollPane(tableProduct);
        sp1_2.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        sp1_2.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        sp1_2.getViewport().setBackground(Color.white);
        
        JPanel pLeft1 = new JPanel(new BorderLayout(50, 0));
        pLeft1.add(sp1_1, BorderLayout.WEST);
        pLeft1.add(sp1_2, BorderLayout.CENTER);
        pLeft1.setBackground(Color.pink);

        JPanel pRight1 = new JPanel(new GridBagLayout());
        pRight1.setBackground(Color.pink);

        GridBagConstraints gbcR1 = new GridBagConstraints();
        gbcR1.gridy = 0;
        gbcR1.insets = new Insets(10, 10, 10, 10);

        pRight1.add(btnAdd1, gbcR1);
        gbcR1.gridy++;
        pRight1.add(btnUpd1, gbcR1);
        gbcR1.gridy++;
        pRight1.add(btnDel1, gbcR1);

        ptableProduct.add(pLeft1, BorderLayout.CENTER);
        ptableProduct.add(pRight1, BorderLayout.EAST);

        // ===== PANEL TABLE 2 =====
        JPanel pTable2 = new JPanel(new BorderLayout());

        JScrollPane sp2 = new JScrollPane(tableProductVariant);
        sp2.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        sp2.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        sp2.getViewport().setBackground(Color.white);

        JPanel pRight2 = new JPanel(new GridBagLayout());
        pRight2.setBackground(Color.pink);

        GridBagConstraints gbcR2 = new GridBagConstraints();
        gbcR2.gridy = 0;
        gbcR2.insets = new Insets(10, 10, 10, 10);

        pRight2.add(btnAdd2, gbcR2);
        gbcR2.gridy++;
        pRight2.add(btnUpd2, gbcR2);
        gbcR2.gridy++;
        pRight2.add(btnDel2, gbcR2);

        pTable2.add(sp2, BorderLayout.CENTER);
        pTable2.add(pRight2, BorderLayout.EAST);
        pTable2.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 0));
        pTable2.setBackground(Color.pink);

        // ===== GỘP 2 BẢNG =====
        JPanel pTables = new JPanel(new GridLayout(2,1,0,20)); // khoảng cách giữa 2 bảng = 20
        pTables.add(ptableProduct);
        pTables.add(pTable2);
        pTables.setBackground(Color.pink);

        // ===== HEADER =====
        lbl1 = new JLabel("Admin");
        lbl1.setForeground(Color.white);
        ImageIcon icon = new ImageIcon(getClass().getResource("/image/admin.png"));
		lbl1.setIcon(icon);

		btnOut = new JButton("Sign out");
		btnOut.setBorder(null);
		btnOut.setBackground(Color.pink.darker());
		btnOut.setForeground(Color.white);
		btnOut.setPreferredSize(new Dimension(100, 30));
		btnOut.addActionListener(this);
		btnClear = new JButton("Clear");
		btnClear.setBorder(null);
		btnClear.setBackground(Color.pink.darker());
		btnClear.setForeground(Color.white);
		btnClear.setPreferredSize(new Dimension(100, 30));
		btnClear.setVisible(false);
		btnClear.addActionListener(this);

        JPanel p1 = new JPanel(new GridBagLayout());
		GridBagConstraints gbc1 = new GridBagConstraints();
		gbc1.gridx = 1;
		gbc1.gridy = 0;
		gbc1.weightx = 1; // để dãn ngang 
		gbc1.weighty = 1; // để căn giữa dọc
		gbc1.fill = GridBagConstraints.NONE;
		gbc1.anchor = GridBagConstraints.EAST;
		gbc1.insets = new Insets(0, 10, 0, 20); // top, left, bottom, right
		p1.add(lbl1, gbc1);
		gbc1.gridx = 0;
		gbc1.anchor = GridBagConstraints.WEST;
		p1.add(btnOut, gbc1);
		p1.setBackground(Color.pink);

        // ===== MENU BAR =====
        JPanel p2 = new JPanel(new GridLayout(1,3));
        p2.add(btn1);
        p2.add(btn2);
        p2.add(btn3);
        p2.setBackground(new Color(255,209,220));

        // ===== SEARCH =====
        lbl2 = new JLabel("Search");
        lbl2.setForeground(Color.pink.darker().darker());
        lblCon = new JLabel("");
        lblCon.setForeground(Color.red);

        txt1 = new JTextField();
		txt1.setPreferredSize(new Dimension(400, 25));
		txt1.setFont(new Font("Arial", Font.PLAIN, 20));
		txt1.setBorder(null);
		txt1.addActionListener(this);

        rdList = new JRadioButton("List");
        rdPro = new JRadioButton("Product");

        rdList.setBackground(Color.pink);
        rdPro.setBackground(Color.pink);
        
        rdList.setForeground(Color.pink.darker().darker());
        rdPro.setForeground(Color.pink.darker().darker());

        group = new ButtonGroup();
        group.add(rdList);
        group.add(rdPro);
        rdPro.setSelected(true);

        JPanel p3= new JPanel(new GridBagLayout());
		GridBagConstraints gbc2 = new GridBagConstraints();
		gbc2.gridx = 0;
		gbc2.gridy = 0;
		gbc2.weightx = 0;
		gbc2.weighty = 1;
		gbc2.fill = GridBagConstraints.NONE;
		gbc2.anchor = GridBagConstraints.WEST;
		gbc2.insets = new Insets(0, 20, 0, 0);
		p3.add(lbl2, gbc2);
		gbc2.gridx = 1;
		gbc2.weightx = 1;
		//gbc2.fill = GridBagConstraints.HORIZONTAL;
		p3.add(txt1, gbc2);
		gbc2.gridx = 2;
		JPanel p3_1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 0));
		p3_1.add(rdList);
		p3_1.add(rdPro);
		p3_1.setBackground(Color.pink);
		p3.add(p3_1, gbc2);
		gbc2.gridx = 3;
		gbc2.weightx = 1;
		gbc2.insets = new Insets(0, 50, 0, 0);
		gbc2.fill = GridBagConstraints.HORIZONTAL;
		p3.add(lblCon, gbc2);
		gbc2.gridx = 4;
		gbc2.weightx = 0;
		gbc2.insets = new Insets(0, 50, 0, 50);
		gbc2.anchor = GridBagConstraints.EAST;
		p3.add(btnClear, gbc2);
		p3.setBackground(Color.pink);

        // ===== MAIN =====
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 0;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.BOTH;

        gbc.gridy = 0;
        gbc.weighty = 1;
        add(p1, gbc);

        gbc.gridy = 1;
        add(p2, gbc);

        gbc.gridy = 2;
        add(p3, gbc);

        gbc.gridy = 3;
        gbc.weighty = 16;
        add(pTables, gbc);
        
        getAllCategories();
    }

    public ManageProducts(JPanel container, Connection conn) {
		this.container = container;
		this.conn = conn;
		GUI();
	}

    @Override
	public void actionPerformed(ActionEvent e) {
		CardLayout cardLayout = (CardLayout)container.getLayout();
		Object o = e.getSource();
		
		if (o == btn2) return;
		if (o == btn1) cardLayout.show(container, "Manage Staff");
		
		else if (o == btnOut) {
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Are you sure you want to log out, Admin? 🎀", "Sign Out Confirm", 
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
                
            if (confirm == JOptionPane.YES_OPTION) {
                JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(this);
                if (frame != null) {
                    frame.dispose(); 
                    new Program.Login();
                }
            }
		}
		
		else if (o == btnAdd1) {
			int row = tableList.getSelectedRow();
			if (row == -1) {
				lblCon.setText("Chưa chọn danh mục nào");

				Timer timer = new Timer(3000, e1 -> {
				    lblCon.setText("");
				});
				timer.setRepeats(false);
				timer.start();
				
				return;
			}
			
			JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(container);
		    AddProductPopup popup = new AddProductPopup(frame);
			popup.setVisible(true);
			if (popup.stateExit == 0) {
				popup.p.category_id = Integer.parseInt(tableList.getValueAt(row, 0).toString());
				insertProduct(popup.p);
			}
			popup.dispose();
		}
		else if (o == btnUpd1) {
			JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(container);
			
			Product p = new Product();
			int row = tableProduct.getSelectedRow();
			
			if (row == -1) {
				lblCon.setText("Chưa chọn nhân viên nào");

				Timer timer = new Timer(3000, e1 -> {
				    lblCon.setText("");
				});
				timer.setRepeats(false);
				timer.start();
				
				return;
			}
			
			p.id_product = tableProduct.getValueAt(row, 0).toString();
			p.name = tableProduct.getValueAt(row, 1).toString();
			p.brand = tableProduct.getValueAt(row, 2).toString();
			p.category_id = Integer.parseInt(tableProduct.getValueAt(row, 3).toString());
			
		    UpdateProductPopup popup = new UpdateProductPopup(frame, p);
			popup.setVisible(true);
			if (popup.stateExit == 0) {
				updateProduct(popup.p);
			}
			popup.dispose();
		}
		else if (o == btnDel1) {
			JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(container);
			
			Product p = new Product();
			int row = tableProduct.getSelectedRow();
			
			if (row == -1) {
				lblCon.setText("Chưa chọn nhân viên nào");

				Timer timer = new Timer(3000, e1 -> {
				    lblCon.setText("");
				});
				timer.setRepeats(false);
				timer.start();
				
				return;
			}
			
			p.id_product = tableProduct.getValueAt(row, 0).toString();
			p.name = tableProduct.getValueAt(row, 1).toString();
			p.brand = tableProduct.getValueAt(row, 2).toString();
			p.category_id = Integer.parseInt(tableProduct.getValueAt(row, 3).toString());
			
			DeleteProductPopup popup = new DeleteProductPopup(frame);
			if (popup.stateExit == 0) {
				deleteProduct(p);
			}
			popup.dispose();
		}
		else if (o == btnAdd2) {
			int row = tableProduct.getSelectedRow();
			if (row == -1) {
				lblCon.setText("Chưa chọn sản phẩm nào");

				Timer timer = new Timer(3000, e1 -> {
				    lblCon.setText("");
				});
				timer.setRepeats(false);
				timer.start();
				
				return;
			}
			
			JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(container);
		    AddProductVariantPopup popup = new AddProductVariantPopup(frame);
			popup.setVisible(true);
			if (popup.stateExit == 0) {
				popup.p.id_product = tableProduct.getValueAt(row, 0).toString();
				insertProductVariant(popup.p);
			}
			popup.dispose();
		}
		else if (o == btnUpd2) {
			JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(container);
			
			ProductVariant p = new ProductVariant();
			int row = tableProductVariant.getSelectedRow();
			
			if (row == -1) {
				lblCon.setText("Chưa chọn biến thể sản phẩm nào");

				Timer timer = new Timer(3000, e1 -> {
				    lblCon.setText("");
				});
				timer.setRepeats(false);
				timer.start();
				
				return;
			}
			
			p.id_variant = tableProductVariant.getValueAt(row, 0).toString();
			p.id_product = tableProductVariant.getValueAt(row, 1).toString();
			p.size = tableProductVariant.getValueAt(row, 2).toString();
			p.color = tableProductVariant.getValueAt(row, 3).toString();
			p.price = new BigDecimal(tableProductVariant.getValueAt(row, 4).toString());
			p.number = Integer.parseInt(tableProductVariant.getValueAt(row, 5).toString());
			
		    UpdateProductVariantPopup popup = new UpdateProductVariantPopup(frame, p);
			popup.setVisible(true);
			if (popup.stateExit == 0) {
				updateProductVariant(p);
			}
			popup.dispose();
		}
		else if (o == btnDel2) {
			JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(container);
			
			ProductVariant p = new ProductVariant();
			int row = tableProductVariant.getSelectedRow();
			
			if (row == -1) {
				lblCon.setText("Chưa chọn biến thể sản phẩm nào");

				Timer timer = new Timer(3000, e1 -> {
				    lblCon.setText("");
				});
				timer.setRepeats(false);
				timer.start();
				
				return;
			}
			
			p.id_variant = tableProductVariant.getValueAt(row, 0).toString();
			p.id_product = tableProductVariant.getValueAt(row, 1).toString();
			p.size = tableProductVariant.getValueAt(row, 2).toString();
			p.color = tableProductVariant.getValueAt(row, 3).toString();
			p.price = new BigDecimal(tableProductVariant.getValueAt(row, 4).toString());
			p.number = Integer.parseInt(tableProductVariant.getValueAt(row, 5).toString());
			
		    DeleteProductVariantPopup popup = new DeleteProductVariantPopup(frame);
			popup.setVisible(true);
			if (popup.stateExit == 0) {
				deleteProductVariant(p);
			}
			popup.dispose();
		}
		else if (o == txt1) {
			if (rdList.isSelected()) findList(txt1.getText());
			else findProduct(txt1.getText());
			btnClear.setVisible(true);
		}
		else if (o == btnClear) {
			btnClear.setVisible(false);
			txt1.setText("");
			getAllCategories();
		}
	}
	@Override
	public void mouseClicked(MouseEvent e) {
		Object o = e.getSource();
		if (o == tableList) {
			int row = tableList.getSelectedRow();
			getProducts(Integer.parseInt(tableList.getValueAt(row, 0).toString()));
			JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(container);
			SelectionPopup popup = new SelectionPopup(frame);
			popup.dispose();
			int state = popup.getSelectedState();
			if (state == 0) {
			    AddCategoryPopup popup1 = new AddCategoryPopup(frame);
				popup1.setVisible(true);
				if (popup1.stateExit == 0) {
					insertCategory(popup1.c);
				}
				popup1.dispose();
			}
			else if (state == 1) {
				Category c = new Category();				
				if (row == -1) {
					lblCon.setText("Chưa chọn danh mục nào");

					Timer timer = new Timer(3000, e1 -> {
					    lblCon.setText("");
					});
					timer.setRepeats(false);
					timer.start();
					
					return;
				}
				
				c.category_id = Integer.parseInt(tableList.getValueAt(row, 0).toString());
				c.name = tableList.getValueAt(row, 1).toString();
				
			    UpdateCategoryPopup popup1 = new UpdateCategoryPopup(frame, c);
				popup1.setVisible(true);
				if (popup1.stateExit == 0) {
					updateCategory(popup1.c);
				}
				popup1.dispose();
			}
			else if (state == 2) {
				Category c = new Category();				
				if (row == -1) {
					lblCon.setText("Chưa chọn danh mục nào");

					Timer timer = new Timer(3000, e1 -> {
					    lblCon.setText("");
					});
					timer.setRepeats(false);
					timer.start();
					
					return;
				}
				
				c.category_id = Integer.parseInt(tableList.getValueAt(row, 0).toString());
				c.name = tableList.getValueAt(row, 1).toString();
				
			    DeleteCategoryPopup popup1 = new DeleteCategoryPopup(frame);
				if (popup1.stateExit == 0) {
					deleteCategory(c);
				}
				popup1.dispose();
			}
		}
		else if (o == tableProduct) {
			int row = tableProduct.getSelectedRow();
			getProductVariants(tableProduct.getValueAt(row, 0).toString());
		}
		
	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
}