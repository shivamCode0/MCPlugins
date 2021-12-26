package math;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;
import java.awt.Toolkit;
import javax.swing.JPopupMenu;
import java.awt.Component;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JMenu;
import javax.swing.ButtonGroup;
import javax.swing.JProgressBar;
import java.awt.SystemColor;
import javax.swing.JCheckBoxMenuItem;

public class MathUI extends JFrame {

	public static final ButtonGroup buttonGroup = new ButtonGroup();
	public static JMenu mnMaxNumber, mnMaxnumber, mnQuestionType;
	public static JTextField textField, textMax1, textMax2;
	public static JLabel lblQ1, lblQ2, lblBox, lblCounter;
	public static int xe = 999, ye = 999, ac = 0, ic = 0;
	public static JButton btnarrow, btnS, btnNewButton;
	public static JProgressBar progressBar;
	public static JPanel contentPane;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MathUI frame = new MathUI();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public MathUI() {
		setIconImage(Toolkit.getDefaultToolkit().getImage(MathUI.class.getResource("/res/plus_equal_icon_256.png")));
		setTitle("Math Helper 1.2");
		try {
			UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
		} catch (ClassNotFoundException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} catch (InstantiationException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} catch (IllegalAccessException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} catch (UnsupportedLookAndFeelException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 572, 688);
		
		JPopupMenu popupMenu = new JPopupMenu();
		addPopup(this, popupMenu);
		
		mnQuestionType = new JMenu("Question Type");
		popupMenu.add(mnQuestionType);
		
		JCheckBoxMenuItem rdbtnAddition = new JCheckBoxMenuItem("Addition");
		buttonGroup.add(rdbtnAddition);
		rdbtnAddition.setSelected(true);
		mnQuestionType.add(rdbtnAddition);
		
		JCheckBoxMenuItem rdbtnSubtraction = new JCheckBoxMenuItem("Subtraction");
		buttonGroup.add(rdbtnSubtraction);
		mnQuestionType.add(rdbtnSubtraction);
		
		JCheckBoxMenuItem rdbtnMultiplication = new JCheckBoxMenuItem("Multiplication");
		buttonGroup.add(rdbtnMultiplication);
		mnQuestionType.add(rdbtnMultiplication);
		
		mnMaxnumber = new JMenu("MaxNumber");
		popupMenu.add(mnMaxnumber);
		
		JMenu mnMaxNumber1 = new JMenu("Max number 1");
		mnMaxnumber.add(mnMaxNumber1);
		
		textMax1 = new JTextField();
		textMax1.setText("99");
		mnMaxNumber1.add(textMax1);
		textMax1.setColumns(10);
		
		mnMaxNumber = new JMenu("Max number 2");
		mnMaxnumber.add(mnMaxNumber);
		
		textMax2 = new JTextField();
		textMax2.setText("99");
		mnMaxNumber.add(textMax2);
		textMax2.setColumns(10);
		
		btnNewButton = new JButton("Reset Max numbers");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				textMax1.setText("" + 99);
				textMax2.setText("" + 99);
			}
		});
		mnMaxnumber.add(btnNewButton);
		contentPane =  new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblMath = new JLabel("Math");
		lblMath.setBounds(12, 0, 530, 92);
		lblMath.setHorizontalAlignment(SwingConstants.CENTER);
		lblMath.setFont(new Font("Comic Sans MS", Font.PLAIN, 55));
		contentPane.add(lblMath);
		
		JLabel lblQ = new JLabel("");
		lblQ.setBounds(260, 97, 49, 53);
		lblQ.setHorizontalAlignment(SwingConstants.CENTER);
		lblQ.setFont(new Font("Arial", Font.PLAIN, 36));
		contentPane.add(lblQ);
		
		btnarrow = new JButton("\u2192");
		btnarrow.setBounds(441, 401, 101, 95);
		btnarrow.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mnQuestionType.setEnabled(false);
				textField.setText("");
				btnarrow.setEnabled(false);
				btnS.setEnabled(true);
				int x = M.random(1, Integer.parseInt(textMax1.getText()));
				int y = M.random(1, Integer.parseInt(textMax2.getText()));
				//lblQ.setText("" + x + " + " + y + " =");
				lblQ1.setText("" + x);
				
				lblQ2.setText("" + y);
				
				if (rdbtnAddition.isSelected() == true) lblQ.setText("+");
				else if (rdbtnSubtraction.isSelected() == true) lblQ.setText("-");
				else if (rdbtnMultiplication.isSelected() == true) lblQ.setText("×");		
			}
		});
		btnarrow.setVerticalAlignment(SwingConstants.TOP);
		btnarrow.setFont(new Font("Tahoma", Font.BOLD, 54));
		contentPane.add(btnarrow);
		
		textField = new JTextField();
		textField.setBounds(12, 159, 530, 63);
		textField.setFont(new Font("Tahoma", Font.PLAIN, 39));
		textField.setVisible(true);
		contentPane.add(textField);
		textField.setColumns(10);
		
		lblQ1 = new JLabel("");
		lblQ1.setBounds(10, 97, 238, 53);
		lblQ1.setHorizontalAlignment(SwingConstants.RIGHT);
		lblQ1.setFont(new Font("Arial", Font.PLAIN, 36));
		contentPane.add(lblQ1);
		
		lblQ2 = new JLabel("");
		lblQ2.setBounds(319, 97, 223, 53);
		lblQ2.setHorizontalAlignment(SwingConstants.LEFT);
		lblQ2.setFont(new Font("Arial", Font.PLAIN, 36));
		contentPane.add(lblQ2);
		
		btnS = new JButton("Submit");
		btnS.setBounds(12, 401, 417, 95);
		btnS.setEnabled(false);
		btnS.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					int num = Integer.parseInt(textField.getText()), l1 = Integer.parseInt(lblQ1.getText()), l2 = Integer.parseInt(lblQ2.getText());
					int checkNum = rdbtnAddition.isSelected() ? l1 + l2 : rdbtnSubtraction.isSelected() ? l1 - l2 : rdbtnMultiplication.isSelected() ? l1 * l2 : 0;
					
					if (num == checkNum) M.ac();
					else M.ic();
				} catch (NumberFormatException err) {}
			}
		});
		btnS.setFont(new Font("Arial", Font.PLAIN, 52));
		contentPane.add(btnS);
		
		lblCounter = new JLabel("");
		lblCounter.setBounds(12, 235, 529, 54);
		lblCounter.setHorizontalAlignment(SwingConstants.CENTER);
		lblCounter.setFont(new Font("Tahoma", Font.PLAIN, 33));
		contentPane.add(lblCounter);
		
		lblBox = new JLabel("");
		lblBox.setBounds(12, 302, 530, 86);
		lblBox.setHorizontalAlignment(SwingConstants.CENTER);
		lblBox.setFont(new Font("Tahoma", Font.PLAIN, 51));
		contentPane.add(lblBox);
		
		progressBar = new JProgressBar();
		progressBar.setBounds(12, 580, 529, 48);
		progressBar.setFont(new Font("Tahoma", Font.BOLD, 27));
		progressBar.setStringPainted(true);
		progressBar.setForeground(SystemColor.textHighlight);
		contentPane.add(progressBar);
		
		JLabel lblLevel = new JLabel("Percent Correct");
		lblLevel.setBounds(12, 509, 529, 58);
		lblLevel.setHorizontalAlignment(SwingConstants.CENTER);
		lblLevel.setFont(new Font("Tahoma", Font.BOLD, 29));
		contentPane.add(lblLevel);
	}
	private static void addPopup(Component component, final JPopupMenu popup) {
		component.addMouseListener(new MouseAdapter() {
			public void mousePressed(MouseEvent e) {
				if (e.isPopupTrigger()) {
					showMenu(e);
				}
			}
			public void mouseReleased(MouseEvent e) {
				if (e.isPopupTrigger()) {
					showMenu(e);
				}
			}
			private void showMenu(MouseEvent e) {
				popup.show(e.getComponent(), e.getX(), e.getY());
			}
		});
	}
}
