package JavaProject2025;

import java.util.*;
import java.io.*;

public class DatasetReading {
	
	
	private File dataSet;
	
	public DatasetReading(String fileName) {
		this.dataSet = new File(fileName);
	}
	
	
	
	public void fileWriter() {
		
		try(Scanner fileReader = new Scanner(dataSet)){
			
			if(fileReader.hasNextLine()) {	// skips header line for sufficent input 
				fileReader.nextLine();
			}
			
			while(fileReader.hasNextLine()) {
				
				String line = fileReader.nextLine();
				setModel lineAppend = new setModel(line);
			}
			
		}
		
		catch(FileNotFoundException e){
			System.out.println("error, dataset failed to load");
		}
			
	}
	
}


