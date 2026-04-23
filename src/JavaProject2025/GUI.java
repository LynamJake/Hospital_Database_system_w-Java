package JavaProject2025;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class GUI extends JFrame implements ActionListener{
	
	private setModel obj = new setModel();
	private SumStats sum = new SumStats();
	private ArrayList<setModel> dataset = obj.getArr();
	private String[] tableHeaders = {"patient_ID","dept","age","BP_S","BP_D","heartRate","outcome"};
	private Object[][] tableData = new Object[dataset.size()][tableHeaders.length];
	private JTable dataTable = new JTable(tableData, tableHeaders);	
	private JScrollPane scrollPane = new JScrollPane(dataTable);
    		

	
	JButton saveButton, sumButton, searchButton, deleteButton;
	JPanel panel1, panel2, panel3;
	JLabel label1, label2, label3, label4, label5, label6, label7, label8, searchLabel;
	JTextField textbox1, textbox2, textbox3, textbox4, textbox5, textbox6, textbox7, searchBox;
	
	GUI(String title)  {
		super(title);  
		setSize(800,1000);
		SetDataTable();

	
		setLayout(new BorderLayout());
		
		saveButton = new JButton("ADD ROW");
		saveButton.addActionListener(this);
		sumButton = new JButton("Summary Stats");
		sumButton.addActionListener(this);
		searchButton = new JButton("SEARCH");
		searchButton.addActionListener(this);
		searchButton.setAlignmentX(Component.CENTER_ALIGNMENT);
		deleteButton = new JButton("Delete Row");
		deleteButton.addActionListener(this);
		
		label1 = new JLabel("Patient I.D: ");
		label1.setFont(new Font("Arial", Font.PLAIN, 17));
		label2 = new JLabel("Department: ");
		label2.setFont(new Font("Arial", Font.PLAIN, 17));
		label3 = new JLabel("Age: ");
		label3.setFont(new Font("Arial", Font.PLAIN, 17));
		label4 = new JLabel("BP Systolic: ");
		label4.setFont(new Font("Arial", Font.PLAIN, 17));
		label5 = new JLabel("BP Disastolic: ");
		label5.setFont(new Font("Arial", Font.PLAIN, 17));
		label6 = new JLabel("Heart Rate: ");
		label6.setFont(new Font("Arial", Font.PLAIN, 17));
		label7 = new JLabel("Outcome: ");
		label7.setFont(new Font("Arial", Font.PLAIN, 17));
		label8 = new JLabel("");
		searchLabel = new JLabel("Search here ");
		searchLabel.setFont(new Font("Arial", Font.PLAIN, 17));
		searchLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		textbox1 = new JTextField();
		setTextBoxSize(textbox1, 150, 20);
		textbox2 = new JTextField();
		setTextBoxSize(textbox2, 150, 20);
		textbox3 = new JTextField();
		setTextBoxSize(textbox3, 150, 20);
		textbox4 = new JTextField();
		setTextBoxSize(textbox4, 150, 20);
		textbox5 = new JTextField();
		setTextBoxSize(textbox5, 150, 20);
		textbox6 = new JTextField();
		setTextBoxSize(textbox6, 150, 20);
		textbox7 = new JTextField();
		setTextBoxSize(textbox7, 150, 20);
		searchBox = new JTextField();
		setTextBoxSize(searchBox, 450, 20);
		
		panel1 = new JPanel();
		panel1.setLayout(new BoxLayout(panel1, BoxLayout.Y_AXIS));
		panel1.setBorder(new EmptyBorder(15,200,15,200));
			
	    scrollPane.setPreferredSize(new Dimension(850, 300));

	    JLabel tableTitle = new JLabel("Patient Data Table");
	    tableTitle.setFont(new Font("Arial", Font.BOLD, 18));
	    tableTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
	    
	    panel1.add(tableTitle);
	    panel1.add(scrollPane);
	    panel1.add(Box.createRigidArea(new Dimension(0, 20)));
	    panel1.add(searchLabel);
	    panel1.add(searchBox);
	    panel1.add(searchButton);
	    
	    
	    panel2 = new JPanel();
	    panel2.setLayout(new GridLayout(12, 2, 10, 1));  
	    panel2.setBorder(new EmptyBorder(10, 50, 10, 50)); 
	 	JPanel emptyPanel1 = new JPanel();
	 	JPanel emptyPanel2 = new JPanel();
	    
	 
	    panel2.add(label1); 
	    panel2.add(label2); 
	    panel2.add(textbox1);
	    panel2.add(textbox2);
	    panel2.add(label3);
	    panel2.add(label4); 
	    panel2.add(textbox3);
	    panel2.add(textbox4);
	    panel2.add(label5); 
	    panel2.add(label6); 
	    panel2.add(textbox5);
	    panel2.add(textbox6);
	    panel2.add(label7);
	    panel2.add(label8);
	    panel2.add(textbox7);
	    panel2.add(saveButton);
	    panel2.add(emptyPanel1);
	    panel2.add(emptyPanel2);
	   	panel2.add(deleteButton);
	    panel2.add(sumButton);
	   
	    panel1.add(panel2);
	    
		setVisible(true);

		add(panel1, BorderLayout.CENTER);
	    
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		
		Object source = e.getSource();
		
		
		if(source == saveButton) {
			
			String ID = textbox1.getText();
			String DP = textbox2.getText();
			String age = textbox3.getText();
			String BPS = textbox4.getText();
			String BPD = textbox5.getText();
			String HR = textbox6.getText();
			String OC = textbox7.getText();
			
			int new_age = ParseCheck(age);
			int new_BPS = ParseCheck(BPS);
			int new_BPD = ParseCheck(BPD);
			int new_HR = ParseCheck(HR);
			
			setModel newEntry = new setModel(ID,DP,new_age,new_BPS,new_BPD,new_HR,OC);
			SetDataTable();
		
		}
		
		if(source == sumButton) {
			String message = "Number of Patients: " + sum.numOfPatients() + " \nAverage age: " + sum.averageAge() + " \nPatients under 65 in Cardiology: " + sum.cardiologyUnder65();
			
		    JOptionPane.showMessageDialog(this, message);

		    String warning = "Warning " + sum.BPSDischarged() + " patients with a systolic BP above 140 have been discharged from the hospital!!!";
			
		    JOptionPane.showMessageDialog(this, warning);
		}
		
		if(source == searchButton) {
		    String value = searchBox.getText().trim();
		    
		    JOptionPane.showMessageDialog(this, "There is " + countSearch(value) + " appearences of: " + value);


		}
		
		if(source == deleteButton) {
			String input = JOptionPane.showInputDialog(this, "Enter patient ID you want to delete: ");
			obj.deleteRow(input);
			SetDataTable();
		}
	}
	
	

	private int ParseCheck(String txt) {
	txt = txt.trim();
	
	if(txt.isEmpty()) {
		return 0;
	}
	
	try {
		return Integer.parseInt(txt);
	}
	
	catch(NumberFormatException e){
		return 0;
	}
	}

	private void SetDataTable() {
	
	dataset = obj.getArr();
	
	Object[][] tableData = new Object[dataset.size()][tableHeaders.length];
	
	int x = 0;
	for(setModel s: dataset) {
		tableData[x][0] = s.getPatient_ID();
		tableData[x][1] = s.getDept();
		tableData[x][2] = s.getAge();
		tableData[x][3] = s.getBP_S();
		tableData[x][4] = s.getBP_D();
		tableData[x][5] = s.getHeartRate();
		tableData[x][6] = s.getOutcome();
		++x;
		
	}
	
	dataTable.setModel(new javax.swing.table.DefaultTableModel(tableData, tableHeaders));
	
	}

	private int countSearch(String value) {
		int count=0;

		for (int x=0; x<dataset.size(); x++) {
	        for (int y=0; y<tableHeaders.length; y++) {

	            Object cell = dataTable.getValueAt(x,y);

	            if (value.equalsIgnoreCase(String.valueOf(cell))) {
	                count++;
				}
			}
		}
	 	return count;
	}
	
	private void setTextBoxSize(JTextField field, int width, int height) {
	    field.setPreferredSize(new Dimension(width, height));
	    field.setMaximumSize(new Dimension(width, height));
	}
	
}





