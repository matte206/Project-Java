package Admin;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import Models.Staff;

public class UpdateStaffPopup extends JDialog implements ActionListener{
	public int stateExit = -1;
	public Staff staff;	
	
	JTextField txtName, txtCCCD, txtPhone, txtPass;
	JComboBox cbGen;
	JLabel lblName, lblGen, lblCCCD, lblPhone, lblPass, lblCon;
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
		return txt;
	}
	
	boolean isValidName(String name) {
		if (name.equals("")) return false;
		char[] text = name.toCharArray();
		for (int i = 0; i < text.length; i++) if (!(Character.isLetter(text[i]) || text[i] == ' '))
			return false;
		return true;
	}
	boolean isValidCCCD(String cccd) {
		if (cccd.equals("")) return false;
		char[] text = cccd.toCharArray();
		for (int i = 0; i < text.length; i++) if (!(text[i] >= '0' && text[i] <= '9')) return false;
		return true;
	}
	boolean isValidPhoneNumber(String phone) {
		if (phone.length() != 10) return false;
		char[] text = phone.toCharArray();
		for (int i = 0; i < text.length; i++) if (!(text[i] >= '0' && text[i] <= '9')) return false;
		return true;
	}
	boolean isValidPass(String pass) {
		if (pass.equals("")) return false;
		if (pass.length() > 33) return false;
		char[] text = pass.toCharArray();
		for (int i = 0; i < text.length; i++) if (text[i] == ' ') return false;
		return true;
	}
	
	void GUI() {		
		setSize(600, 300);
	    setResizable(false);
	    setBackground(Color.pink);
	    getContentPane().setBackground(Color.pink);

	    lblName = createLabel("Name");
	    lblGen = createLabel("Gender");
	    lblCCCD = createLabel("CCCD");
	    lblPhone = createLabel("Phone number");
	    lblPass = createLabel("Password");
	    
	    lblCon = new JLabel("");
	    lblCon.setForeground(Color.red);

	    btnOk = new JButton("OK");
	    btnOk.setForeground(Color.pink.darker());
		btnOk.setBackground(Color.white);
		btnOk.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, Color.pink.darker()));
		btnOk.setPreferredSize(new Dimension(120, 30));
	    btnOk.addActionListener(this);

	    txtName = createTextField();
	    txtName.setText(staff.name);
	    txtCCCD = createTextField();
	    txtCCCD.setText(staff.cccd);
	    txtPhone = createTextField();
	    txtPhone.setText(staff.numberPhone);
	    txtPass = createTextField();
	    txtPass.setText(staff.password);

	    cbGen = new JComboBox<String>();
	    cbGen.setForeground(Color.pink.darker());
		cbGen.setBackground(Color.white);
		cbGen.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, Color.pink.darker()));
		cbGen.setPreferredSize(new Dimension(120, 30));
		cbGen.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, Color.pink.darker()));
	    cbGen.addActionListener(this);
	    cbGen.addItem("Nam");
	    cbGen.addItem("Nữ");
	    if (staff.gender.equals("Nam")) cbGen.setSelectedIndex(0);
	    else cbGen.setSelectedIndex(1);

	    // ================= LABEL =================

	    JPanel p_Label = new JPanel(new GridLayout(5, 1));
	    p_Label.setBorder(BorderFactory.createEmptyBorder(10, 40, 10, 40));

	    JPanel p_Label1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 10));
	    JPanel p_Label2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 10));
	    JPanel p_Label3 = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 10));
	    JPanel p_Label4 = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 10));
	    JPanel p_Label5 = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 10));

	    p_Label1.add(lblName);
	    p_Label2.add(lblGen);
	    p_Label3.add(lblCCCD);
	    p_Label4.add(lblPhone);
	    p_Label5.add(lblPass);
	    
	    p_Label1.setBackground(Color.pink);
	    p_Label2.setBackground(Color.pink);
	    p_Label3.setBackground(Color.pink);
	    p_Label4.setBackground(Color.pink);
	    p_Label5.setBackground(Color.pink);

	    p_Label.add(p_Label1);
	    p_Label.add(p_Label2);
	    p_Label.add(p_Label3);
	    p_Label.add(p_Label4);
	    p_Label.add(p_Label5);
	    p_Label.setBackground(Color.pink);

	    // ================= TEXTFIELD =================

	    JPanel p_Text = new JPanel(new GridLayout(5, 1, 0, 10));
	    p_Text.setBorder(BorderFactory.createEmptyBorder(10, 40, 10, 40));

	    JPanel p_Cb = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
	    p_Cb.add(cbGen);
	    p_Cb.setBackground(Color.pink);

	    p_Text.add(txtName);
	    p_Text.add(p_Cb);
	    p_Text.add(txtCCCD);
	    p_Text.add(txtPhone);
	    p_Text.add(txtPass);
	    p_Text.setBackground(Color.pink);

	    // ================= FORM =================
	    p_Label.setPreferredSize(new Dimension(150, 200));
	    p_Text.setPreferredSize(new Dimension(450, 200));

	    JPanel p_Form = new JPanel(new GridBagLayout());

	    GridBagConstraints gbc = new GridBagConstraints();

	    gbc.gridx = 0;
	    gbc.gridy = 0;
	    gbc.weightx = 1;
	    gbc.weighty = 1;
	    gbc.anchor = GridBagConstraints.CENTER;
	    gbc.fill = GridBagConstraints.HORIZONTAL;

	    p_Form.add(p_Label, gbc);

	    gbc.gridx = 1;
	    gbc.weightx = 3;

	    p_Form.add(p_Text, gbc);
	    p_Form.setBackground(Color.pink);

	    // ================= BUTTON =================

	    JPanel p_Button = new JPanel(new GridBagLayout());
	    p_Button.setBackground(Color.pink);

	    GridBagConstraints gbc1 = new GridBagConstraints();

	    // lblCon bên trái
	    gbc1.gridx = 0;
	    gbc1.gridy = 0;
	    gbc1.weightx = 1;
	    gbc1.anchor = GridBagConstraints.WEST;
	    gbc1.insets = new Insets(0, 20, 0, 0);

	    p_Button.add(lblCon, gbc1);

	    // button chính giữa
	    gbc1.gridx = 0;
	    gbc1.gridy = 0;
	    gbc1.weightx = 1;
	    gbc1.anchor = GridBagConstraints.CENTER;

	    p_Button.add(btnOk, gbc1);

	    // ================= MAIN =================

	    setLayout(new BorderLayout(10, 10));

	    add(p_Form, BorderLayout.NORTH);
	    add(p_Button, BorderLayout.CENTER);
	    
	}
	
    public UpdateStaffPopup(JFrame parent, Staff s) {
    	super(parent, "Update staff id = " + s.id_staff, true);
    	staff = s;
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
			String gender = cbGen.getSelectedItem().toString();
			String cccd = txtCCCD.getText();
			String phone = txtPhone.getText();
			String pass = txtPass.getText();
			
			if (!isValidName(name)) {
				txtName.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, Color.red));
				isValid = false;
			}
			else txtName.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, Color.pink.darker()));
			
			if (!isValidPhoneNumber(phone)) {
				txtPhone.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, Color.red));
				isValid = false;
			}
			else txtPhone.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, Color.pink.darker()));
			
			if (!isValidCCCD(cccd)) {
				txtCCCD.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, Color.red));
				isValid = false;
			}
			else txtCCCD.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, Color.pink.darker()));
			
			if (!isValidPass(pass)) {
				txtPass.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, Color.red));
				isValid = false;
			}
			else txtPass.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, Color.pink.darker()));
						
			if (isValid) {
				staff.name = name;
				staff.cccd = cccd;
				staff.gender = gender;
				staff.numberPhone = phone;
				staff.password = pass;
				stateExit = 0;
				
				setVisible(false);
			}
			else {
				lblCon.setText("Invalid information!");
			}
		}
	}
}
