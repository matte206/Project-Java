package Admin;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import Models.Staff;

import java.sql.*;
import javax.sql.*;

public class ManageStaff extends JPanel implements ActionListener{
	Connection conn;
	JPanel container;
	JButton btn1, btn2, btn3, btnAdd, btnUpd, btnDel, btnOut, btnClear;
	JTable table1;
	JLabel lbl1, lbl2, lblCon;
	JTextField txt1;
	
	private void getAllStaffs() {
		try {
			Statement stm = conn.createStatement();
			ResultSet re = stm.executeQuery("SELECT * FROM Staff");
			DefaultTableModel model = (DefaultTableModel)table1.getModel();
			model.setRowCount(0);
			while (re.next()) {
				model.addRow(new Object[]{re.getInt(1), re.getNString(2), re.getNString(3), re.getString(4), re.getString(5), re.getString(6)});
			}
		}
		catch (Exception e){
			System.out.println("Lỗi: " + e.toString());
		}
	}
	
	private void insertStaff(Staff s) {
		try {
	        PreparedStatement ps = conn.prepareStatement("INSERT INTO Staff(name, gender, cccd, numberPhone, password) VALUES (?, ?, ?, ?, ?)");
	        
            ps.setString(1, s.name);
            ps.setString(2, s.gender);
            ps.setString(3, s.cccd);
            ps.setString(4, s.numberPhone);
            ps.setString(5, s.password);
 
            ps.executeUpdate();
            
            ps.close();
		}
		catch (Exception e){
			System.out.println("Lỗi: " + e.toString());
		}
		
		getAllStaffs();
		lblCon.setText("Thêm nhân viên thành công");
		lblCon.setForeground(Color.green.darker().darker());

		Timer timer = new Timer(3000, e1 -> {
		    lblCon.setText("");
		    lblCon.setForeground(Color.red);
		});
		timer.setRepeats(false);
		timer.start();
	}
	
	private void updateStaff(Staff s) {
		try {
			PreparedStatement ps = conn.prepareStatement("UPDATE Staff SET name = ?, gender = ?, cccd = ?, numberPhone = ?, password = ? WHERE id_staff = ?");
			
			ps.setString(1, s.name);
			ps.setString(2, s.gender);
			ps.setString(3, s.cccd);
			ps.setString(4, s.numberPhone);
			ps.setString(5, s.password);
			ps.setInt(6, s.id_staff);

			ps.executeUpdate();
			
			ps.close();
		}
		catch (Exception e){
			System.out.println("Lỗi: " + e.toString());
		}
		
		getAllStaffs();
		lblCon.setText("Đã cập nhập thông tin nhân viên");
		lblCon.setForeground(Color.green.darker().darker());

		Timer timer = new Timer(3000, e1 -> {
		    lblCon.setText("");
		    lblCon.setForeground(Color.red);
		});
		timer.setRepeats(false);
		timer.start();
	}
	
	private void deleteStaff(Staff s) {
		try {
			Statement stm = conn.createStatement();

			stm.executeUpdate("DELETE FROM Staff WHERE id_staff = " + s.id_staff);

		}
		catch (Exception e){
			System.out.println("Lỗi: " + e.toString());
		}
		
		getAllStaffs();
		lblCon.setText("Xóa nhân viên thành công");
		lblCon.setForeground(Color.green.darker().darker());

		Timer timer = new Timer(3000, e1 -> {
		    lblCon.setText("");
		    lblCon.setForeground(Color.red);
		});
		timer.setRepeats(false);
		timer.start();
	}
	
	boolean isNameEqual(String name1, String name2) {
		String[] name1s = name1.toLowerCase().split(" ");
	    String[] name2s = name2.toLowerCase().split(" ");
		
		if (name1s.length < name2s.length || name1s.length == 0) return false;
		int i = 0;
		for ( ; i < name1s.length; i++) if (name1s[i].equals(name2s[0])) break;
		if (i == name1s.length) return false;
		for (int j = 0 ; j < name2s.length; i++, j++) if (!(name1s[i].equals(name2s[j]))) return false;
		return true;
		
	}
	
	private void findName(String name) {
		getAllStaffs();
		
		DefaultTableModel model = (DefaultTableModel) table1.getModel();
		for (int i = table1.getRowCount() - 1; i >= 0; i--) {
	        String _name = table1.getValueAt(i, 1).toString();
	        if (!isNameEqual(_name, name)) {
	            model.removeRow(i);
	        }
	    }
	}
	
	void GUI() {
		setSize(1500, 800);
		btn1 = new JButton("Manage Staffs");
		btn1.setBorder(BorderFactory.createMatteBorder(4, 4, 4, 4, new Color(255, 120, 160)));
		btn1.setBackground(Color.white);
		btn1.setForeground(new Color(255, 120, 160));
		btn1.addActionListener(this);
		btn2 = new JButton("Manage Products");
		btn2.setForeground(Color.pink.darker());
		btn2.setBorder(BorderFactory.createMatteBorder(2, 0, 2, 2, Color.pink.darker()));
		btn2.setBackground(Color.white);
		btn2.addActionListener(this);
		//btn2.setBorderPainted(false);
		btn3 = new JButton("Staticstic");
		btn3.setForeground(Color.pink.darker());
		btn3.setBorder(BorderFactory.createMatteBorder(2, 0, 2, 2, Color.pink.darker()));
		btn3.setBackground(Color.white);
		btn3.addActionListener(this);
		//btn3.setBorderPainted(false);
		table1 = new JTable();
		table1.setShowGrid(true);           
		table1.setGridColor(Color.pink.darker());
		table1.setBackground(Color.WHITE);
		table1.setGridColor(new Color(220, 220, 220));

		table1.getTableHeader().setBackground(Color.white);
		table1.getTableHeader().setForeground(Color.pink.darker().darker());
		table1.setRowHeight(25);      
		DefaultTableModel model = new DefaultTableModel();

		model.addColumn("Id");
		model.addColumn("Name");
		model.addColumn("Gender");
		model.addColumn("CCCD");
		model.addColumn("Phone Number");
		model.addColumn("Password");

		table1.setModel(model);
		lbl1 = new JLabel("Admin");
		lbl1.setForeground(Color.white);
		lbl2 = new JLabel("Search");
		lbl2.setForeground(Color.pink.darker().darker());
		lblCon = new JLabel("");
		lblCon.setForeground(Color.red);
		
		
		txt1 = new JTextField();
		txt1.setPreferredSize(new Dimension(400, 25));
		txt1.setFont(new Font("Arial", Font.PLAIN, 15));
		txt1.setBorder(null);
		txt1.addActionListener(this);
		
		btnAdd = new JButton("Add");
		btnAdd.setForeground(Color.pink.darker());
		btnAdd.setBackground(Color.white);
		btnAdd.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, Color.pink.darker()));
		btnAdd.setPreferredSize(new Dimension(120, 30));
		btnAdd.addActionListener(this);
		btnUpd = new JButton("Update");
		btnUpd.setForeground(Color.pink.darker());
		btnUpd.setBackground(Color.white);
		btnUpd.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, Color.pink.darker()));
		btnUpd.setPreferredSize(new Dimension(120, 30));
		btnUpd.addActionListener(this);
		btnDel = new JButton("Delete");
		btnDel.setForeground(Color.pink.darker());
		btnDel.setBackground(Color.white);
		btnDel.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, Color.pink.darker()));
		btnDel.setPreferredSize(new Dimension(120, 30));
		btnDel.addActionListener(this);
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
		
		ImageIcon icon = new ImageIcon(getClass().getResource("/image/admin.png"));
		lbl1.setIcon(icon);
		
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
		
		JPanel p2 = new JPanel(new GridLayout(1, 3));
		p2.add(btn1); 
		p2.add(btn2);
		p2.add(btn3);
		p2.setBackground(new Color(255, 209, 220));
		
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
		p3.setBackground(Color.pink);
		gbc2.gridx = 2;
		gbc2.weightx = 1;
		gbc2.insets = new Insets(0, 50, 0, 0);
		gbc2.fill = GridBagConstraints.HORIZONTAL;
		p3.add(lblCon, gbc2);
		gbc2.gridx = 3;
		gbc2.weightx = 0;
		gbc2.insets = new Insets(0, 50, 0, 50);
		gbc2.anchor = GridBagConstraints.EAST;
		p3.add(btnClear, gbc2);
		
		JPanel p4 = new JPanel(new BorderLayout());
		JScrollPane scroll = new JScrollPane(table1);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        scroll.getViewport().setBackground(Color.white);
		p4.add(scroll, BorderLayout.CENTER);
		JPanel p5 = new JPanel(new FlowLayout(FlowLayout.CENTER, 80, 5));
		p5.add(btnAdd);
		p5.add(btnUpd);
		p5.add(btnDel);
		p5.setBackground(Color.pink);
		
		getAllStaffs();
		
		setLayout(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.weightx = 1;
		gbc.fill = GridBagConstraints.BOTH;
		gbc.gridy = 0;
		gbc.weighty = 1;
		add(p1, gbc);
		gbc.gridy = 1;
		gbc.weighty = 1;
		add(p2, gbc);
		gbc.gridy = 2;
		gbc.weighty = 1;
		add(p3, gbc);
		gbc.gridy = 3;
		gbc.weighty = 6;
		add(p4, gbc);
		gbc.gridy = 4;
		gbc.weighty = 1;
		add(p5, gbc);
	}
	public ManageStaff(JPanel container, Connection conn) {
		this.conn = conn;
		this.container = container;
		GUI();
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		CardLayout cardLayout = (CardLayout)container.getLayout();
		Object o = e.getSource();
		if (o == btn1) return;
		if (o == btn2) cardLayout.show(container, "Manage Product");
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
		else if (o == btnAdd) {
			JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(container);
		    AddStaffPopup popup = new AddStaffPopup(frame);
			popup.setVisible(true);
			if (popup.stateExit == 0) {
				insertStaff(popup.staff);
			}
			popup.dispose();
		}
		else if (o == btnUpd) {
			JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(container);
			
			Staff staff = new Staff();
			int row = table1.getSelectedRow();
			
			if (row == -1) {
				lblCon.setText("Chưa chọn nhân viên nào");

				Timer timer = new Timer(3000, e1 -> {
				    lblCon.setText("");
				});
				timer.setRepeats(false);
				timer.start();
				
				return;
			}
			
			staff.id_staff = Integer.parseInt(table1.getValueAt(row, 0).toString());
			staff.name = table1.getValueAt(row, 1).toString();
			staff.gender = table1.getValueAt(row, 2).toString();
			staff.cccd = table1.getValueAt(row, 3).toString();
			staff.numberPhone = table1.getValueAt(row, 4).toString();
			staff.password = table1.getValueAt(row, 5).toString();
			
		    UpdateStaffPopup popup = new UpdateStaffPopup(frame, staff);
			popup.setVisible(true);
			if (popup.stateExit == 0) {
				System.out.println(popup.staff.id_staff);
				updateStaff(popup.staff);
			}
			popup.dispose();
		}
		else if (o == btnDel) {
			JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(container);
			
			Staff staff = new Staff();
			int row = table1.getSelectedRow();
			
			if (row == -1) {
				lblCon.setText("Chưa chọn nhân viên nào");

				Timer timer = new Timer(3000, e1 -> {
				    lblCon.setText("");
				});
				timer.setRepeats(false);
				timer.start();
				
				return;
			}
			
			staff.id_staff = Integer.parseInt(table1.getValueAt(row, 0).toString());
			staff.name = table1.getValueAt(row, 1).toString();
			staff.gender = table1.getValueAt(row, 2).toString();
			staff.cccd = table1.getValueAt(row, 3).toString();
			staff.numberPhone = table1.getValueAt(row, 4).toString();
			staff.password = table1.getValueAt(row, 5).toString();
			
			
			DeleteStaffPopup popup = new DeleteStaffPopup(frame);
			if (popup.stateExit == 0) {
				deleteStaff(staff);
			}
			popup.dispose();
		}
		else if (o == txt1) {
			findName(txt1.getText());
			btnClear.setVisible(true);
		}
		else if (o == btnClear) {
			btnClear.setVisible(false);
			txt1.setText("");
			getAllStaffs();
		}
		
	}
}
