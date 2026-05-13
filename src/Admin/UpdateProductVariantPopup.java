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
import java.math.BigDecimal;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import Models.ProductVariant;

public class UpdateProductVariantPopup extends JDialog implements ActionListener{
	public int stateExit = -1;
	public ProductVariant p;	
	
	JTextField txtSize, txtColor, txtPrice, txtNum;
	JLabel lblSize, lblColor, lblPrice, lblNum, lblCon;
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
	
	boolean isValidSize(String size) {
		if (size.equals("")) return false;
		char[] text = size.toCharArray();
		for (int i = 0; i < text.length; i++) if (!(Character.isLetter(text[i]) || (text[i] >= '0' || text[i] <= '9')))
			return false;
		return true;
	}
	boolean isValidColor(String color) {
		if (color.equals("")) return false;
		char[] text = color.toCharArray();
		for (int i = 0; i < text.length; i++) {
			if (!(Character.isLetter(text[i]) || text[i] == ' ')) {
				return false;	
			}
		}
		return true;
	}
	boolean isValidPrice(String price) {
		if (price.equals("")) return false;
		char[] text = price.toCharArray();
		for (int i = 0; i < text.length; i++) if (!((text[i] >= '0' && text[i] <= '9') || text[i] == '.')) return false;
		return true;
	}
	boolean isValidNumber(String num) {
		if (num.equals("")) return false;
		char[] text = num.toCharArray();
		for (int i = 0; i < text.length; i++) if (!(text[i] >= '0' && text[i] <= '9')) return false;
		return true;
	}
	
	void GUI() {		
	    setSize(600, 300); // Tăng chiều cao để form nhìn thoáng hơn
	    setResizable(false);
	    getContentPane().setBackground(Color.pink);
	    setLayout(new BorderLayout(10, 10));

	    // --- 1. Khởi tạo Component ---
	    lblSize = createLabel("Size");
	    lblColor = createLabel("Color");
	    lblPrice = createLabel("Price");
	    lblNum = createLabel("Quantity");
	    
	    lblCon = new JLabel("");
	    lblCon.setForeground(Color.red);

	    btnOk = new JButton("OK");
	    btnOk.setForeground(Color.pink.darker());
	    btnOk.setBackground(Color.white);
	    btnOk.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, Color.pink.darker()));
	    btnOk.setPreferredSize(new Dimension(120, 30));
	    btnOk.addActionListener(this);

	    txtSize = createTextField();
	    txtColor = createTextField();
	    txtPrice = createTextField();
	    txtNum = createTextField();
	    
	    txtSize.setText(p.size);
	    txtColor.setText(p.color);
	    txtPrice.setText(p.price.toString());
	    txtNum.setText(Integer.toString(p.number));

	    // --- 2. Panel FORM (Sử dụng GridBagLayout để gióng hàng chuẩn) ---
	    JPanel p_Form = new JPanel(new GridBagLayout());
	    p_Form.setBackground(Color.pink);
	    p_Form.setBorder(BorderFactory.createEmptyBorder(20, 40, 10, 40));

	    GridBagConstraints gbc = new GridBagConstraints();
	    gbc.fill = GridBagConstraints.HORIZONTAL; 
	    gbc.insets = new Insets(10, 5, 10, 5); // Khoảng cách giữa các dòng

	    // Hàng 0: Size
	    gbc.gridy = 0;
	    gbc.gridx = 0; gbc.weightx = 0.3; p_Form.add(lblSize, gbc);
	    gbc.gridx = 1; gbc.weightx = 0.7; p_Form.add(txtSize, gbc);

	    // Hàng 1: Color
	    gbc.gridy = 1;
	    gbc.gridx = 0; gbc.weightx = 0.3; p_Form.add(lblColor, gbc);
	    gbc.gridx = 1; gbc.weightx = 0.7; p_Form.add(txtColor, gbc);

	    // Hàng 2: Price
	    gbc.gridy = 2;
	    gbc.gridx = 0; gbc.weightx = 0.3; p_Form.add(lblPrice, gbc);
	    gbc.gridx = 1; gbc.weightx = 0.7; p_Form.add(txtPrice, gbc);

	    // Hàng 3: Quantity
	    gbc.gridy = 3;
	    gbc.gridx = 0; gbc.weightx = 0.3; p_Form.add(lblNum, gbc);
	    gbc.gridx = 1; gbc.weightx = 0.7; p_Form.add(txtNum, gbc);

	    // --- 3. Panel BUTTON ---
	    JPanel p_Button = new JPanel(new FlowLayout(FlowLayout.CENTER));
	    p_Button.setBackground(Color.pink);
	    p_Button.add(btnOk);

	    // --- 4. Giao diện tổng thể ---
	    // Gom Form và Button vào 1 Container để dồn tất cả lên phía trên (North)
	    JPanel p_Container = new JPanel(new BorderLayout());
	    p_Container.setBackground(Color.pink);
	    p_Container.add(p_Form, BorderLayout.NORTH);
	    p_Container.add(p_Button, BorderLayout.CENTER);

	    add(p_Container, BorderLayout.NORTH);
	    add(lblCon, BorderLayout.SOUTH);
	}
	
    public UpdateProductVariantPopup(JFrame parent, ProductVariant p) {
    	super(parent, "Update Product Variant", true);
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
			
			String size = txtSize.getText();
			String color = txtColor.getText();
			String price = txtPrice.getText();
			String number = txtNum.getText();
			
			if (!isValidSize(size)) {
				txtSize.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, Color.red));
				isValid = false;
			}
			else txtSize.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, Color.pink.darker()));
			
			if (!isValidColor(color)) {
				txtColor.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, Color.red));
				isValid = false;
			}
			else txtColor.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, Color.pink.darker()));
			
			if (!isValidPrice(price)) {
				txtPrice.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, Color.red));
				isValid = false;
			}
			else txtPrice.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, Color.pink.darker()));
			
			if (!isValidNumber(number)) {
				txtNum.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, Color.red));
				isValid = false;
			}
			else txtNum.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, Color.pink.darker()));
						
			if (isValid) {
				p.size = size;
				p.color = color;
				p.price = new BigDecimal(price);
				p.number = Integer.parseInt(number);
				stateExit = 0;
				
				setVisible(false);
			}
			else {
				lblCon.setText("Invalid information!");
			}
		}
	}
}

