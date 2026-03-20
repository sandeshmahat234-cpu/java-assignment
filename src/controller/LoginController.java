package controller;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class LoginController extends Application {
	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage stage) throws Exception {
		
		Label lblTitle, lblUsername, lblPassword;
		PasswordField pwPassword;
		TextField txtUsername;
		Button btnLogin, btnClose;
		
		lblTitle = new Label("LOGIN/AUTHINCATOR");
		lblTitle.relocate(150, 20);
		
		lblUsername = new Label("USERNAME");
		lblUsername.relocate(40, 55);
		txtUsername = new TextField();
		txtUsername.relocate(120, 50);
		
		lblPassword = new Label("PASSWORD");
		lblPassword.relocate(40, 85);
		pwPassword = new PasswordField();
		pwPassword.relocate(120, 80);
		
		btnLogin = new Button("LOGIN");
		btnLogin.relocate(120, 120);
		btnLogin.setOnAction(event->{
			String username = txtUsername.getText();
			String password = pwPassword.getText();
			if(username.endsWith("admin") && password.equals("admin123")) {
				System.out.println("Login Sucessful");
				
				Dashboard dashboardApp = new Dashboard();
				Stage dashboardStage = new Stage();

				dashboardApp.start(dashboardStage);
				stage.close();
			}
			});
				
		btnClose = new Button("CLOSE");
		btnClose.relocate(200, 120);
		btnClose.setOnAction(event->{
			stage.close();
		});
		
		Pane pane = new Pane();
		Scene scene = new Scene(pane, 400, 200);
		stage.setScene(scene);
		stage.setTitle("LOGIN");
		
		
		pane.getChildren().addAll(lblTitle, lblUsername, lblPassword);
		pane.getChildren().addAll(pwPassword);
		pane.getChildren().addAll(txtUsername);
		pane.getChildren().addAll(btnLogin, btnClose);
		
		stage.show();
		
	}
	
	}

