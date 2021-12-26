package math;

import java.util.Random;

public class M extends MathUI {

	
	static int random(int min, int max) {
		Random rand = new Random();
		return rand.nextInt((max - min) + 1) + min;
	}
	public static void ic() {
		
		lblBox.setText("Incorrect");
		ic++;
		progressBar.setMaximum(ac+ic);
		progressBar.setValue(ac);
	//	lblCounter.setText("" + ac + " / " + (ac+ic) + " Correct " + ((Double.parseDouble(Integer.toString(ac)))/Double.parseDouble(Integer.toString(ac+ic)))*100 + "%");
		lblCounter.setText("" + ac + " / " + (ac+ic) + " Correct");
		textField.setText("");
//	Box.Info.setText("Incorrect");
//	Box2.main1(null);
	//	JOptionPane.showMessageDialog(null, "Incorrect", "Answer", JOptionPane.ERROR_MESSAGE);
	}
	public static void ac() {
		
		mnQuestionType.setEnabled(true);
		lblBox.setText("Correct");
		btnS.setEnabled(false);
		btnarrow.setEnabled(true);
		ac++;
		progressBar.setMaximum(ac+ic);
		progressBar.setValue(ac);
	//	lblCounter.setText("" + ac + " / " + (ac+ic) + " Correct " + (Math.round((Double.parseDouble(Integer.toString(ac)))/Double.parseDouble(Integer.toString(ac+ic)))*100) + "%");
		lblCounter.setText("" + ac + " / " + (ac+ic) + " Correct");
	//	Box.main1(null);
		//JOptionPane.showMessageDialog(null, "Correct", "Answer", JOptionPane.INFORMATION_MESSAGE);
		
	}
}
