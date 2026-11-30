package app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import model.Manager.Manager;
public class MainApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        Manager manager = null;
        manager.getInstance();
        Parent root = FXMLLoader.load(getClass().getResource("/view/Login.fxml"));
        stage.setTitle("Login");
        stage.setScene(new Scene(root, 900, 600));
        stage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}