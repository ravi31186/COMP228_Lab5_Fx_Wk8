package application;
	
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.stage.Stage;
import javafx.scene.layout.*;
import javafx.scene.control.*;
import javafx.scene.Scene;
import javafx.geometry.Pos;


public class Main extends Application {
	@Override
	public void start(Stage primaryStage) {
		
		BorderPane pane = new BorderPane();
	    // Place nodes in the pane
	    pane.setTop(new CustomHorizonalTop("Top")); 	    
	    pane.setRight(new CustomPane("Right"));
	    pane.setBottom(new CustomPane("Bottom"));
	    pane.setLeft(new CustomPane("Left"));
	    pane.setCenter(new CustomPane("Center"));
	    
	    // Create a scene and place it in the stage
	    Scene scene = new Scene(pane);
	    primaryStage.setTitle("ShowBorderPane");
	    primaryStage.setScene(scene);
	    primaryStage.show();
	    
	    // --- Employment Application Form ---
        GridPane formPane = new GridPane();
        formPane.setPadding(new Insets(20));
        formPane.setHgap(10);
        formPane.setVgap(10);
        formPane.setAlignment(Pos.TOP_LEFT);
        formPane.setStyle("-fx-border-color: red; -fx-border-width: 1;");

        // Form Title
        Label titleLabel = new Label("Employment Application Form Example");
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        formPane.add(titleLabel, 0, 0, 2, 1);

     // Name Fields (label on top)
        CreateFormPane(formPane, "First name *", 0, 1);
        CreateFormPane(formPane, "Last name *", 1, 1);

        // Email
        CreateFormPane(formPane, "Email *", 0, 2);

        // Portfolio website
        CreateFormPane(formPane, "Portfolio website", 0, 3);

        // Position applying for
        CreateFormPane(formPane, "Position you are applying for *", 0, 4);

        // Salary + Start date
        CreateFormPane(formPane, "Salary requirements", 0, 5);
        CreateFormPane(formPane, "When can you start?", 1, 5);

        // Phone / Fax
        CreateFormPane(formPane, "Phone *", 0, 6);
        CreateFormPane(formPane, "Fax", 1, 6);

        // Relocation
        formPane.add(new Label("Are you willing to relocate?"), 0, 10);
        ToggleGroup relocateGroup = new ToggleGroup();
        RadioButton yes = new RadioButton("Yes");
        RadioButton no = new RadioButton("No");
        RadioButton unsure = new RadioButton("Not sure");
        yes.setToggleGroup(relocateGroup);
        no.setToggleGroup(relocateGroup);
        unsure.setToggleGroup(relocateGroup);
        HBox relocateBox = new HBox(10, yes, no, unsure);
        formPane.add(relocateBox, 1, 10);

        // Last company
        formPane.add(new Label("Last company you worked for"), 0, 11);

        // Comments
        formPane.add(new Label("Reference / Comments / Questions"), 0, 12);

        // Row 10: Submit button
        Button sendBtn = new Button("Send Application");
        sendBtn.setOnAction(e -> System.out.println("Application Sent"));
        formPane.add(sendBtn, 1, 13);

        pane.setCenter(formPane);
	}
	
	public static void CreateFormPane(GridPane formPane, String label, int col, int row) {        
        Label lbl = new Label(label);
        TextField textField = new TextField();
        VBox box = new VBox(5, lbl, textField);
        formPane.add(box, col, row);
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}