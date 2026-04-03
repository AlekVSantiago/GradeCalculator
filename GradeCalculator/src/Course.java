import java.util.ArrayList;
import java.util.HashMap;

public class Course {
	
	private String name;
	private int credits;
	private HashMap<String, Float> distributionMap;
	private ArrayList<Work> workArr;
	
	Course(){
		this.name = "default";
		this.credits = 0;
		this.distributionMap = new HashMap<String, Float>();
		this.workArr = new ArrayList<Work>();
	}
	
	Course(String name, int credits, HashMap<String, Float> map, ArrayList<Work> workArr){
		this.name = name;
		this.credits = credits;
		this.distributionMap = map;
		this.workArr = workArr;
	}
	public String getName() {
		return this.name;
	}
	public float getGrade() {
		float result = 0;
		for(String key : this.getDistribution().keySet()) {
			int count = 0;
			float sum = 0;
			float gradePercent = this.getDistribution().get(key);
			for(int i = 0; i < this.getWorkArr().size(); i++) {
				if(this.getWorkArr().get(i).getCategory().equals(key)) {
					float grade = this.getWorkArr().get(i).getGrade();
					sum += grade;
					count += 1;
				}
				else {
					continue;
				}
			}
			sum *= gradePercent;
			sum /= count;
			result += sum;
		}
		return result;
	}
	public int getCredits() {
		return this.credits;
	}
	public ArrayList<Work> getWorkArr(){
		return this.workArr;
	}
	public HashMap<String,Float> getDistribution(){
		return this.distributionMap;
	}
	
}
