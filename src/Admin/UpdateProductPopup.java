package Admin;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import Models.Product;

public class UpdateProductPopup extends JDialog implements ActionListener{
	public int stateExit = -1;
	public Product p;	
	
	JTextField txtName, txtBrand;
	JLabel lblName, lblBrand, lblCon;
	JButton btnOk;
	
	JLabel createLabel(String text) {
		JLabel lbl = new JLabel(text);
		lbl.setForeground(Color.pink.darker().darker());
		return lbl;
	}
	
	JTextField createTextField() {
		JTextField txt = new JTextField();
		txt.setForeground(Color.pink.darker().darker());
		txt.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, Color.pink.darker()));
		txt.setPreferredSize(new Dimension(200, 25));
		return txt;
	}
	
	boolean isValidName(String name) {
		if (name.equals("")) return false;
		return true;
	}
	boolean isValidBrand(String brand) {
		if (brand.equals("")) return false;
		return true;
	}
	
	void GUI() {        
	    setSize(500, 250);
	    setResizable(false);
	    getContentPane().setBackground(Color.pink);
	    setLayout(new BorderLayout(10, 10));

	    // 1. Khởi tạo Component
	    lblName = createLabel("Name");
	    lblBrand = createLabel("Brand");
	    
	    lblCon = new JLabel("");
	    lblCon.setForeground(Color.red);

	    txtName = createTextField();
	    txtBrand = createTextField();

	    btnOk = new JButton("OK");
	    btnOk.setForeground(Color.pink.darker());
	    btnOk.setBackground(Color.white);
	    btnOk.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, Color.pink.darker()));
	    btnOk.setPreferredSize(new Dimension(120, 30));
	    btnOk.addActionListener(this);

	    // 2. Panel chứa Form (Dùng GridBagLayout để thẳng hàng)
	    JPanel p_Form = new JPanel(new GridBagLayout());
	    p_Form.setBackground(Color.pink);
	    p_Form.setBorder(BorderFactory.createEmptyBorder(30, 40, 20, 40)); // Tạo lề xung quanh form

	    GridBagConstraints gbc = new GridBagConstraints();
	    gbc.fill = GridBagConstraints.HORIZONTAL; // Dãn component theo chiều ngang
	    gbc.insets = new Insets(10, 5, 10, 5);    // Khoảng cách giữa các ô (trên, trái, dưới, phải)

	    // Hàng 0: Name
	    gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.2; // Cột 1 chiếm 20% độ rộng
	    p_Form.add(lblName, gbc);
	    
	    gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 0.8; // Cột 2 chiếm 80% độ rộng
	    p_Form.add(txtName, gbc);

	    // Hàng 1: Brand
	    gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.2;
	    p_Form.add(lblBrand, gbc);
	    
	    gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 0.8;
	    p_Form.add(txtBrand, gbc);

	    // 3. Panel chứa Button
	    JPanel p_Button = new JPanel(new FlowLayout(FlowLayout.CENTER));
	    p_Button.setBackground(Color.pink);
	    p_Button.add(btnOk);

	    // 4. Gom cụm Form và Button vào vùng NORTH để không bị dãn ra giữa Frame
	    JPanel p_TopContainer = new JPanel(new BorderLayout());
	    p_TopContainer.setBackground(Color.pink);
	    p_TopContainer.add(p_Form, BorderLayout.NORTH);
	    p_TopContainer.add(p_Button, BorderLayout.CENTER);

	    // 5. Add vào Main Frame
	    add(p_TopContainer, BorderLayout.NORTH);
	    add(lblCon, BorderLayout.SOUTH); // Thông báo lỗi nằm dưới cùng
	    
	    txtName.setText(p.name);
	    txtBrand.setText(p.brand);
	}
	
    public UpdateProductPopup(JFrame parent, Product p) {
    	super(parent, "Update Product", true);
    	this.p = p;
    	GUI();
    	setLocationRelativeTo(parent);
    }

	@Override
	public void actionPerformed(ActionEvent e) {
		Object o = e.getSource();
		if (o == btnOk) 
		{
			boolean isValid = true;
			
			String name = txtName.getText();
			String brand = txtBrand.getText();
			
			if (!isValidName(name)) {
				txtName.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, Color.red));
				isValid = false;
			}
			else txtName.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, Color.pink.darker()));
			
			if (!isValidBrand(brand)) {
				txtBrand.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, Color.red));
				isValid = false;
			}
			else txtBrand.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, Color.pink.darker()));
						
			if (isValid) {
				stateExit = 0;
				p.name = txtName.getText();
				p.brand = txtBrand.getText();
				setVisible(false);
			}
			else {
				lblCon.setText("Invalid information!");
			}
		}
	}
}

