package productsum;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class CreateWindow extends JFrame {
	JButton exitButton;
	JButton calcButton;
	JFormattedTextField number1Field;
	JFormattedTextField number2Field;
	JFormattedTextField number3Field;
	JFormattedTextField number4Field;
	JFormattedTextField number5Field;
	JTextField productSumTotalField;
	JLabel number1Label;
	JLabel number2Label;
	JLabel number3Label;
	JLabel number4Label;
	JLabel number5Label;
	
	private JLabel productSumTotalLabel;
	
	public CreateWindow() {
		setSize(400, 600);						//Set the frame's width to 400 and height to 300 pixels
		setTitle("Product Sum");				//Set the frame's title
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);	//Set program to exit when the frame is closed

		setLayout(new GridBagLayout());
		GridBagConstraints layoutConst = new GridBagConstraints();
		
		//jPanel ---------------------------------------------
		JPanel jPanel = new JPanel(new GridBagLayout());

		//jPanel layout --------------------------------------
		GridBagConstraints panelConst = new GridBagConstraints();
		panelConst.gridx = 0;
		panelConst.gridy = 0;
		add(jPanel, panelConst);
		
		//Instructions -----------------------------------------
		AddJTextArea.jTextArea(jPanel, panelConst,
				"Instructions: Enter 5 numbers into fields below.",
				0, 0, 2, GridBagConstraints.HORIZONTAL,
				10, 10, 10, 10);
		
		//Number 1 -----------------------------------------------------------
		number1Label = AddJLabel.jLabel(number1Label, jPanel, panelConst,
				"Number 1:",
				0, 1, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		number1Field = AddJFormattedTextField.jFormattedTextField(number1Field, jPanel, panelConst,
				"0",
				10, 1, 1, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		//Number 2 -----------------------------------------------------------
		number2Label = AddJLabel.jLabel(number2Label, jPanel, panelConst,
				"Number 2:",
				0, 2, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		number2Field = AddJFormattedTextField.jFormattedTextField(number2Field, jPanel, panelConst,
				"0",
				10, 1, 2, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		//Number 3 -----------------------------------------------------------
		number3Label = AddJLabel.jLabel(number3Label, jPanel, panelConst,
				"Number 3:",
				0, 3, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		number3Field = AddJFormattedTextField.jFormattedTextField(number3Field, jPanel, panelConst,
				"0",
				10, 1, 3, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		//Number 4 -----------------------------------------------------------
		number4Label = AddJLabel.jLabel(number4Label, jPanel, panelConst,
				"Number 4:",
				0, 4, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		number4Field = AddJFormattedTextField.jFormattedTextField(number4Field, jPanel, panelConst,
				"0",
				10, 1, 4, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		//Number 5 -----------------------------------------------------------
		number5Label = AddJLabel.jLabel(number5Label, jPanel, panelConst,
				"Number 5:",
				0, 5, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		number5Field = AddJFormattedTextField.jFormattedTextField(number5Field, jPanel, panelConst,
				"0",
				10, 1, 5, 1, GridBagConstraints.NONE,
				10, 10, 10, 10);
		
		//Button to calculate product sum -------------------------------------------------------
		calcButton = new JButton("Calculate total product sum");
		Actions actions = new Actions(this);
		calcButton.addActionListener(actions);
		
		//Add button to panel ------------------------------------------------------------
		layoutConst.gridx = 0;
		layoutConst.gridy = 6;
		layoutConst.gridwidth = 2;
		layoutConst.fill = GridBagConstraints.NONE;
		layoutConst.insets = new Insets(10,10,10,10);
		jPanel.add(calcButton, layoutConst);
		
		//Product sum total -----------------------------------------------------------------
		productSumTotalField = new JTextField(10);
		productSumTotalLabel = new JLabel("Product sum Total:");
		
		//Positioning for currentBlance ---------------------------------------------------
		layoutConst.gridx = 0;
		layoutConst.gridy = 7;
		layoutConst.gridwidth = 1;
		layoutConst.fill = GridBagConstraints.NONE;
		jPanel.add(productSumTotalLabel, layoutConst);
	
		layoutConst.gridx = 1;
		layoutConst.gridy = 7;
		layoutConst.gridwidth = 1;
		layoutConst.fill = GridBagConstraints.NONE;
		jPanel.add(productSumTotalField, layoutConst);

		//Button to update account ------------------------------------------------------
		exitButton = new JButton("Exit program");
		exitButton.addActionListener(actions);
		
		//Add button to panel -----------------------------------------------------------
		layoutConst.gridx = 0;
		layoutConst.gridy = 8;
		layoutConst.gridwidth = 2;
		layoutConst.fill = GridBagConstraints.NONE;
		layoutConst.insets = new Insets(10,10,10,10);
		jPanel.add(exitButton, layoutConst);

		pack();								//Auto size the program to fit everything
		setVisible(true);
	}
}