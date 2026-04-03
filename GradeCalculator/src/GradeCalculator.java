
import java.io.FileNotFoundException;

import javafx.application.Application;

public class GradeCalculator {
	public static void main(String[] args) throws FileNotFoundException {
		if(args.length > 0 && args[0].equals("-text")) {
			TextView.launchText();
		}else {
			Application.launch(GradeCalculatorGuiView.class, args);
		}
		
	}
}
