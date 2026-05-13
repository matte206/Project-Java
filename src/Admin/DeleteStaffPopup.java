package Admin;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class DeleteStaffPopup extends JDialog implements ActionListener {

    private JLabel lblTitle;

    private JButton btnYes;
    private JButton btnNo;

    public int stateExit = -1;

    public DeleteStaffPopup(Frame parent) {

        super(parent, "Delete Staff", true);

        GUI();

        setLocationRelativeTo(parent);
        setVisible(true);
    }

    void GUI() {
        setSize(350, 150);
        setResizable(false);

        getContentPane().setBackground(Color.pink);

        // ================= LABEL =================

        lblTitle = new JLabel("Bạn có chắc muốn xóa nhân viên này không?");
        lblTitle.setForeground(Color.pink.darker().darker());

        JPanel p_Title = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 30));

        p_Title.add(lblTitle);
        p_Title.setBackground(Color.pink);

        // ================= BUTTON =================

        btnYes = new JButton("Yes");
        btnNo = new JButton("No");

        btnYes.setForeground(Color.pink.darker());
		btnYes.setBackground(Color.white);
		btnYes.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, Color.pink.darker()));
		btnYes.setPreferredSize(new Dimension(120, 30));

	    btnNo.setForeground(Color.pink.darker());
		btnNo.setBackground(Color.white);
		btnNo.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, Color.pink.darker()));
		btnNo.setPreferredSize(new Dimension(120, 30));

        btnYes.addActionListener(this);
        btnNo.addActionListener(this);

        JPanel p_Button = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));

        p_Button.add(btnYes);
        p_Button.add(btnNo);

        p_Button.setBackground(Color.pink);

        // ================= MAIN =================

        setLayout(new BorderLayout());

        add(p_Title, BorderLayout.CENTER);
        add(p_Button, BorderLayout.SOUTH);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == btnYes) {
            stateExit = 0;
            setVisible(false);
        }
        else if(e.getSource() == btnNo) {
            stateExit = 1;
            setVisible(false);
        }
    }
}