package JavaProject2025;



import java.util.ArrayList;

public class SumStats {
	
	private setModel obj = new setModel();
	
	public SumStats() {
		
	}
	
	public int numOfPatients() {
	
		return obj.getCount();
		
	}
	
	public int averageAge() {
		ArrayList<setModel> Arr = obj.getArr();
		int ageTotal = 0;
		
		for(setModel obj: Arr) {
			ageTotal += obj.getAge();
		}
		
		return ageTotal / Arr.size();
	}
	
	public int BPSDischarged() {
		ArrayList<setModel> Arr = obj.getArr();
		int disCount = 0;
		
		for(setModel obj: Arr) {
			String outcome = obj.getOutcome();
			int BPS = obj.getBP_S();
			
			if(outcome.equalsIgnoreCase("Discharged") && BPS > 140) {
				++disCount;
			}
				
		}
		
		return disCount;
	}	
	
	public int cardiologyUnder65() {
		ArrayList<setModel> Arr = obj.getArr();
		int ageCount = 0;
		
		for(setModel obj: Arr) {
			int age = obj.getAge();
			String dept = obj.getDept();
			
			if(age < 65 && dept.equals("Cardiology")) {
				++ageCount;
			}
			
		}
		
		return ageCount;
	}
}