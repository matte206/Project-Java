package Admin;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SelectionPopup extends JDialog implements ActionListener {
    int stateIndex = -1;
    JButton btn1, btn2, btn3, btn4;

    void GUI() {
        // Chiều cao 350-400 là vừa đẹp cho 4 nút hàng dọc
        setSize(300, 300); 
        setResizable(false);
        getContentPane().setBackground(Color.pink);
        setLayout(new BorderLayout());

        // --- Panel chứa 4 nút chính xếp hàng dọc ---
        // 4 hàng, 1 cột, khoảng cách giữa các nút là 15
        JPanel p_Buttons = new JPanel(new GridLayout(4, 1, 0, 15)); 
        p_Buttons.setBackground(Color.pink);
        
        // Tăng padding trái/phải lên 50 để nút thon gọn, chuyên nghiệp hơn
        p_Buttons.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        btn1 = createStyledButton("Add");
        btn2 = createStyledButton("Update");
        btn3 = createStyledButton("Delete");
        
        // Nút thứ 4 khởi tạo thủ công theo style khác biệt của mày
        btn4 = new JButton("Cancel"); // Đổi tên thành Cancel hoặc Reset tùy mày
        btn4.setBackground(Color.pink.darker());
        btn4.setForeground(Color.white);
        btn4.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, Color.pink.darker()));
        btn4.setFocusPainted(false);
        btn4.addActionListener(this);

        p_Buttons.add(btn1);
        p_Buttons.add(btn2);
        p_Buttons.add(btn3);
        p_Buttons.add(btn4);

        // Add thẳng vào CENTER để nó chiếm trọn không gian Dialog
        add(p_Buttons, BorderLayout.CENTER);
    }

    // Hàm tạo nút để code nhìn gọn hơn
    private JButton createStyledButton(String text) {
    	JButton btn = new JButton(text);
	    btn.setForeground(Color.pink.darker());
		btn.setBackground(Color.white);
		btn.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, Color.pink.darker()));
		btn.setPreferredSize(new Dimension(120, 30));
	    btn.addActionListener(this);
	    return btn;
    }
    
    public SelectionPopup(JFrame parent) {
    	super(parent, "Select", true);
    	GUI();
    	setLocationRelativeTo(parent);
    	setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object o = e.getSource();
        if (o == btn1) stateIndex = 0;
        else if (o == btn2) stateIndex = 1;
        else if (o == btn3) stateIndex = 2;
        else stateIndex = -1;
        
        setVisible(false);
    }

    public int getSelectedState() {
        return stateIndex;
    }
}