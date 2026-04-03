
public class Work {
	private float grade;
	private String category;
	
	Work(String category, float grade){
		this.grade = grade;
		this.category = category;
	}
	
	public float getGrade() {
		return this.grade;
	}
	public String getCategory() {
		return this.category;
	}
	public void setGrade(int grade) {
		this.grade = grade;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	
	
}
