

import javafx.application.Application;
import javafx.beans.InvalidationListener;
import javafx.beans.Observable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class GradeCalculatorGuiView extends Application implements Observable{
	
	@Override
	public void start(Stage stage) throws Exception {
		GridPane classGrid = new GridPane();
		classGrid.setVgap(8);
		classGrid.setHgap(10);
		Model mod = new Model();
		for (int i = 0; i < mod.size(); i++) {
			Label className = new Label("Class: " + mod.getClasses().get(i).getName());
			classGrid.add(className, i, 0);
			Label classCredits = new Label("Credits: " + mod.getClasses().get(i).getCredits());
			classGrid.add(classCredits, i, 1);
			Label classGrade = new Label("Grade: " + mod.getClasses().get(i).getGrade());
			classGrid.add(classGrade, i, 2);
			
		}
		Scene scene = new Scene(classGrid, 600, 400);
		stage.setScene(scene);
		stage.setTitle("Grade Calculator");
		stage.show();
	}

	@Override
	public void addListener(InvalidationListener arg0) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void removeListener(InvalidationListener arg0) {
		// TODO Auto-generated method stub
		
	}

}
