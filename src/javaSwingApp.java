import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class javaSwingApp {
	public static void main(String[] args) {

		JFrame f = new JFrame("My Window");
		f.setSize(100, 200);
		f.setLayout(new FlowLayout());
		
		JLabel l1 = new JLabel("username :");
		f.add(l1);
		JTextField t1 = new JTextField(20);
		f.add(t1);
		JLabel l2 = new JLabel("password :");
		f.add(l2);
		JTextField t2 = new JTextField(20);
		f.add(t2);
		JButton b = new JButton("snjbhjnnmlnkoyjnlbjubmit");
		f.add(b);

		f.setVisible(true);
	}
}
