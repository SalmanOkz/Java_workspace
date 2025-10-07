import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MyApp extends Application{
	
 public static void main(String[]args)
 {
	 launch(args);
 }
 Stage stage;
 Scene scene;
@Override
public void start(Stage PrimaryStage) throws Exception{
	
	stage = PrimaryStage;
	
	Label lblusername = new Label("Username");
	final TextField txtuser = new TextField();
	
	Label lblpass = new Label("Password");
	final PasswordField txtpass = new PasswordField();
	
	Button btnregister = new Button("Register");
	Button btnlogin = new Button("Login");
	
	//layout
	 HBox ha = new HBox(20,lblusername,txtuser);
	 HBox hb = new HBox(20,lblpass,txtpass);
	 HBox hc = new HBox(20,btnregister,btnlogin);
	 
	 VBox v = new VBox(ha,hc,hb);
	 
	 scene = new Scene(v);
	 stage.setScene(scene);
	 
	stage.show();
	
	btnlogin.setOnAction(new EventHandler <ActionEvent>(){
		
		@Override
		public void handle (ActionEvent event){
			String uname = txtuser.getText();
			String pass = txtpass.getText();
			
	if(uname.equalsIgnoreCase("Ali")&& pass.equals("23")){		
		Alert alert = new Alert(AlertType.INFORMATION);
		alert.setHeaderText(null);
		alert.setContentText("Login Successfull");
		alert.show();
	}
	else{	
		Alert alert = new Alert(AlertType.ERROR);
		alert.setHeaderText(null);
		alert.setContentText("Eroor");
		alert.show();
	}
		}
	});
	
btnregister.setOnAction(new EventHandler <ActionEvent>()
		{
	      @Override
	      public void handle(ActionEvent event){
	    	  getRegistrationForm();
	      }
		}
		
		);
	}
 void getRegistrationForm() {
	 
	 Label lblname = new Label("user name");
	 TextField txtuser = new TextField();
	 

	 Label lblemail = new Label("Email Address");
	 TextField txtemail= new TextField();
	 

	 Label lblgender = new Label("Gender");
	RadioButton rbmale = new RadioButton("Male");
	RadioButton rbfemale = new RadioButton("Female");
	
	ToggleGroup group = new ToggleGroup();
	rbmale.setToggleGroup(group);
	rbfemale.setToggleGroup(group);
	
	
	Label lblcity = new Label("City");
	ComboBox<String> cmbcity = new ComboBox<>();
	cmbcity.getItems().add("Karachi");
	cmbcity.getItems().add("Lahore");
	cmbcity.getItems().add("Islamabad");
	
	Label lblphone = new Label ("Phone No");
	TextField txtphone = new TextField();
	
	Button btnregister = new Button ("Registration");
	
	GridPane gp = new GridPane();
	gp.setAlignment(Pos.CENTER);
	gp.setVgap(20);
	gp.setHgap(20);

	gp.add(lblname, 1,2);
	gp.add(txtuser, 1,2);
	gp.add(lblname, 1,2);
	gp.add(lblname, 1,2);
	gp.add(lblname, 1,2);
	gp.add(lblname, 1,2);
	
}
	 
	 
	
}

