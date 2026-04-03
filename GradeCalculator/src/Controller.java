
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Controller {
	public static boolean verifyMap(HashMap<String, Float> check) {
		int sum = 0;
		for(String key : check.keySet()) {
			sum += check.get(key);
		}
		if(sum == 1) {
			return true;
		}
		return false;
	}
	public static boolean verifyWork(ArrayList<Work> workList, Course course) {
		for(int i = 0; i < workList.size(); i++) {
			if(!course.getDistribution().containsKey(workList.get(i).getCategory())) {
				return false;
			}
			else {
				continue;
			}
		}
		return true;
	}
	public static HashMap<String, Float> createDistribution(String rawString) throws FileNotFoundException{
		//assignment;.5 quiz;.10 midterm;.85
		HashMap<String, Float> result = new HashMap<String, Float>();
		String[] stringArr = rawString.split(" ");
		for(int i = 0; i < stringArr.length; i++) {
			String[] arrMap = stringArr[i].split(";");
			result.put(arrMap[0], Float.valueOf(arrMap[1]));
		}
		return result;
		
		
		
	}
	public static ArrayList<Work> createWorkArr(String rawString){
		// ex. assignment;90 quiz;90 exam;70 exam;80 
		ArrayList<Work> result = new ArrayList<Work>();
		String[] stringArr = rawString.split(" ");
		for(int i = 0; i < stringArr.length; i++) {
			String[] anotherArr = stringArr[i].split(";");
			result.add(new Work(anotherArr[0], Float.valueOf(anotherArr[1])));
		}
		return result;
	}
	public static int getClassNumber() throws FileNotFoundException {
		int result = 0;
		File file = new File("Grade.txt");
		Scanner scanner = new Scanner(file);
		String line = "";
		String[] lineArr;
		while(scanner.hasNextLine()) {
			line = scanner.nextLine();
			line = scanner.nextLine();
			result += 1;
		}
		return result;
		
	}
	public static ArrayList<Work> buildWorkArr(String workString) throws FileNotFoundException{
		
		
		return new ArrayList<Work>();
	}

}
