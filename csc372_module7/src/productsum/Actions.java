package productsum;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Actions implements ActionListener{
	
	private CreateWindow window;
	
	public Actions(CreateWindow window) {
		this.window = window;
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == window.calcButton) {
			double[] numbs = new double[5];
			
			numbs[0] = ((Number) window.number1Field.getValue()).doubleValue();
			numbs[1] = ((Number) window.number2Field.getValue()).doubleValue();
			numbs[2] = ((Number) window.number3Field.getValue()).doubleValue();
			numbs[3] = ((Number) window.number4Field.getValue()).doubleValue();
			numbs[4] = ((Number) window.number5Field.getValue()).doubleValue();
			double result = ProductSum.sumProduct(numbs, 0, 1.0);	//why 1.0?
			window.productSumTotalField.setText(String.valueOf(result));
		}
		else if (e.getSource() == window.exitButton) {
			System.exit(0);
		}
	}
}

