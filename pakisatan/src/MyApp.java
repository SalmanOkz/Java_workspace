import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;



public class MyApp extends Application{
	
		public static void main(String[]args){
			launch(args);
		
	}
		Stage stage;
		Scene scene;
		
     @Override
	public void start(Stage primaryStage) throws Exception {
		
		stage = primaryStage;
		
		Label lblusername = new Label ("username");
		TextField txtuser = new TextField();
		
		Label lblpas = new Label("Password");
		PasswordField txtpass = new PasswordField ();
		
		Button btnlogin = new Button ("Login");
		Button btnregister =new Button("Register");
		
	HBox ha = new HBox(20, lblusername, txtuser);
	HBox hb = new HBox(20,lblpas, txtpass);
	HBox hc = new HBox(20,btnlogin , btnregister);
	
	VBox v = new VBox (20,ha , hb ,hc);
	
	scene = new Scene(v);
	stage.setScene(scene);
	
	stage.show();
	
	btnlogin.setOnAction(new EventHandler<ActionEvent>(){
		@Override
		
		void publicvoidhandle(ActionEvent event){
			
			String uname = txtuser.getText();
			String uname = txtpass.getText();
			
			if(uname.equalsIgnoreCase("Ali")&& pass.equals ("234")){
				Alert alert = new Alert(Alert Type.INFORMATION);
				alert.setHeaderText(null);
				alert.setContentText("Login successfull");
				alert.show();
			}
			else
			{
				Alert alert = new Alert(Alert Type.ERROR);
				alert.setHeaderText(null);
				alert.setContentText("Login Failed");
				alert.show();
				
			}
		}
		btnregister.setOnAction(new EventHandler<ActionEvent>()
		@Override
		public void handle(ActionEvent event) {
			getRegisterationForm();
			
		}
		
		
	});
	btnregister.setOnAction(new EventHandler<ActionEvent>(){
		@Override
		public void handle(ActionEvent event){
			getRegisterationForm();
			
		}
		
		
		
		
		
	});
	
	
	
     }
 	
 	
 	protected void getRegisterationForm() {
		// TODO Auto-generated method stub
		
	}


	void getRegisterationForm() {
 		
 		Label lblname = new Label("Name");
 		TextField txtname = new TextField();
 		
 		Label lblemail = new Label("Email");
 		TextField txtemail = new TextField();

 		Label lblgender = new Label("Gender");
 		RadioButton rbmale = new RadioButton("MAle");
 		RadioButton rbfemale = new RadioButton("FeMAle");

 		Label lblcity = new Label("City");
 		ComboBox<String> cmbcity = new ComboBox<>();
 		cmbcity.getItems().add("Khi");
 		cmbcity.getItems().add("lahore");
 		cmbcity.getItems().add("Isl");

 		Label lblphone = new Label("Phone");
 		TextField txtphone = new TextField();
 		
 		Button btnreg = new Button("Register");
 		
 		GridPane gp = new GridPane();
 		
 		gp.add(lblname, 1, 1);
 		gp.add(txtname, 2, 1);

 		gp.add(lblemail, 1, 2);
 		gp.add(txtemail, 2, 2);
 		
 		Scene scene_register  = new Scene(gp);
 		stage.setScene(scene_register);
 		stage.show();
 		
 		
 	}
	
	

}
