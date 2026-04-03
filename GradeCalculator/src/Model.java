import java.io.File;
import java.io.FileNotFoundException;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Model {
	private ArrayList<Course> classes;
	
	/*
	 *  DataAnalysis 3
		assignment;.5 quiz;.10 midterm;.85
		Assignment;80 quiz;100 midterm;79 quiz; 100
		LinearAlgebra 4
		Assignment;.5 quiz;.1 exam;.4
		Assignment;90 quiz;90 exam;70 exam;80 
	 */
	Model() throws FileNotFoundException{
		this.classes = new ArrayList<Course>();
		File file = new File("Grade.txt");
		Scanner scanner = new Scanner(file);
		while(scanner.hasNextLine()) {
			String line = scanner.nextLine();
			String[] lineArr = line.split(" ");
			String name = lineArr[0];
			int credits = Integer.valueOf(lineArr[1]);
			line = scanner.nextLine();
			HashMap<String, Float> distributionMap= Controller.createDistribution(line);
			line = scanner.nextLine();
			ArrayList<Work> workArr = Controller.createWorkArr(line);
			Course currCourse = new Course(name, credits, distributionMap, workArr);
			classes.add(currCourse);
		}
	}
	
	public ArrayList<Course> getClasses(){
		return this.classes;
	}
	public int size() {
		return this.classes.size();
	}
	
}
