


import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;

public class TextView {
	public static void launchText() throws FileNotFoundException {
		System.out.println("	    ---------------------		");
		System.out.println("	  | G r a d e s  V i e w  |		");
		System.out.println("	    -----+++----+++----++-		");
		Model game = new Model();
		ArrayList<Course> courseList = game.getClasses();
		for(int i = 0; i < courseList.size(); i++) {
			Course currCourse = courseList.get(i);
			System.out.println("	   Name: "+ currCourse.getName());
			System.out.println("	   Credits: " + currCourse.getCredits());
			System.out.println("	   Grade: " + currCourse.getGrade() + "\n\n");
			
		}
		
	}
}
