package pakisatan;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.event.ActionEvent;   
import javafx.event.EventHandler;
import javafx.stage.Stage;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.layout.GridPane;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.RadioButton;
public class MyAp extends Application{
	
	public static void main(String[]args)
	{
		launch(args);
	}
      Stage stage;
      Scene scene;
      
      @Override
      
      public void start (Stage primaryStage) throws Exception{
    	  
    	  stage = primaryStage;
    	  
    	  
    	  Label lblusername = new Label("user name");
    	  final TextField txtuser = new TextField();
    	  
    	  Label lblpass = new Label("Password");
    	  final PasswordField txtpass = new PasswordField();
    	  
    	  Button btnlogin = new Button ("Login");
    	  Button btnregister = new Button("Register");
    	  
    	  HBox ha = new HBox(20,lblusername,txtuser);
    	  HBox hb = new HBox(20,lblpass,txtpass);
    	  HBox hc = new HBox(20,btnlogin,btnregister);
    	  
    	  VBox v = new VBox(20,ha,hb,hc);
    	  
    	  scene = new Scene(v);
    	  stage.setScene(scene);
    	  
    		stage.show();
    		
    		btnlogin.setOnAction(new EventHandler<ActionEvent>(){
    		
    			@Override
    			public void handle(ActionEvent event){
    				String uname=txtuser.getText();
    				String pass = txtpass.getText();
    				
    				if (uname.equalsIgnoreCase("Ali")&&pass.equals("23")){
    					Alert alert = new Alert(AlertType.INFORMATION);
    					alert.setHeaderText(null);
    					alert.setContentText("Login Successfull");
    					alert.show();
    				}
    					else{
    						Alert alert = new Alert(AlertType.ERROR);
    						alert.setHeaderText(null);
    						alert.setContentText("Login Failed");
    						alert.show();
    					}
    					
    					
    				}
    			});
    		btnregister.setOnAction(new EventHandler<ActionEvent>(){
    			
    			@Override
    			public void handle(ActionEvent event){
    				getRegestrationForm();
    			}
    			
    			
    			
    		});
    				
    			
      }	
    	  
   void getRegestrationForm(){
	   
	    Label lblname = new Label("Name");
	    TextField txtname = TextField();
	    
	    Label lblemail = new Label("Email");
	    TextField txtemail = new TextField();
	    
	    Label lblgender = new Label("Gender");
	    RadioButton rbmale = new RadioButton("male");
	    RadioButton rbfemale = new RadioButton("Female");
	    
	    Label lblcity = new Label("City");
	    ComboBox<String> cmbcity = new ComboBox<>();
	    cmbcity.getItems().add("karachi");
	    cmbcity.getItems().add("Islamabad");
	    cmbcity.getItems().add("lahore");
	    
	    Label lblphone = new Label ("phone");
	    TextField txtphone = new TextField();
	    
	    Button btnreg = new Button("Resgiter");
	    GridPane gp = new GridPane();
	    
	    gp.add(lblname,1,1);
	    gp.add(txtname,2,1);

		gp.add(lblemail, 1, 2);
		gp.add(txtemail, 2, 2);
		
		Scene scene_register  = new Scene(gp);
		stage.setScene(scene_register);
		stage.show();
	    
	    
	    
	    
	    
	   
   }
    	  
      private TextField TextField() {
	// TODO Auto-generated method stub
	return null;
}

	

	protected void getRegestrationForm1() {
		
		
	}
}
