package JavaProject2025;
import java.util.*;

public class control {

	public static void main(String[] args) {
		
		DatasetReading file = new DatasetReading("Lynam_Jake.csv");
		file.fileWriter();
		setModel dataView = new setModel();
		GUI UI = new GUI("Patient Log");
		System.out.println(dataView.getArr());
		
		

	}

}
