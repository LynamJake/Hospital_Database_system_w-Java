package JavaProject2025;

import java.util.ArrayList;

public class setModel {

	private static ArrayList <setModel> patients = new ArrayList <setModel>();
	private String patient_ID;
	private String dept;
	private int age;
	private int BP_S;
	private int BP_D;
	private int heartRate;
	private String outcome;
	private static int count=0;
	
	public setModel(String patient_ID, String dept, int age, int bP_S, int bP_D, int heartRate, String outcome) {
		this.patient_ID = patient_ID;
		this.dept = dept;
		this.age = age;
		this.BP_S = bP_S;
		this.BP_D = bP_D;
		this.heartRate = heartRate;
		this.outcome = outcome;
		
		patients.add(this);
		++count;
	}
	
	
	public setModel(String line) {
		
		String lineParts[] = line.split(",");
	
		this.patient_ID = lineParts[0];
		this.dept = lineParts[1];
		this.age = Integer.parseInt(lineParts[2]);
		BP_S = Integer.parseInt(lineParts[3]);
		BP_D =Integer.parseInt(lineParts[4]);
		this.heartRate = Integer.parseInt(lineParts[5]);
		this.outcome = lineParts[6];
		
		patients.add(this);
		++count;
	}
	
	public setModel() {
		// empty for data access
	}
	
	public ArrayList<setModel> getArr() {
		  return new ArrayList<>(patients); //returns a copy of the array not the actual array
	}
	
	public int getCount() {
		return count;
	}
	public String getPatient_ID() {
		return patient_ID;
	}
	public void setPatient_ID(String patient_ID) {
		this.patient_ID = patient_ID;
	}
	public String getDept() {
		return dept;
	}
	public void setDept(String dept) {
		this.dept = dept;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public int getBP_S() {
		return BP_S;
	}
	public void setBP_S(int bP_S) {
		BP_S = bP_S;
	}
	public int getBP_D() {
		return BP_D;
	}
	public void setBP_D(int bP_D) {
		BP_D = bP_D;
	}
	public int getHeartRate() {
		return heartRate;
	}
	public void setHeartRate(int heartRate) {
		this.heartRate = heartRate;
	}
	public String getOutcome() {
		return outcome;
	}
	public void setOutcome(String outcome) {
		this.outcome = outcome;
	}
	
	@Override
	public String toString() {
	    return patient_ID + " | " + dept + " | " + age + " | " + BP_S + " | " + BP_D + " | " + heartRate + " | " + outcome + " | \n";
	}

	public void deleteRow(String ID) {
		
		patients.removeIf(row -> row.getPatient_ID().equalsIgnoreCase(ID));
	}
	
}

