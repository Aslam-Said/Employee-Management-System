package controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.BorderPane;
import javafx.scene.Node;
import model.Core.Login;
import model.Manager.Manager;

import java.io.IOException;


public class HomeController {

    @FXML
    private BorderPane contentPane;

    public <T> T loadPage(String path) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(path));
        Node page = loader.load();
        contentPane.setCenter(page);
        return loader.getController();
    }

    public  void showAdd() throws IOException {
        addController c=loadPage("/view/Add.fxml");
        c.setManger(Manager.getInstance());
    }

    public void showUpdate() throws IOException {
        UpdateController c = loadPage("/view/Update.fxml");
        c.setH(this);
    }

    public void showView()throws IOException{
        ViewController v=loadPage("/view/View.fxml");
        v.setManager(Manager.getInstance());
    }

    public void showHome()throws IOException{
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/Home.fxml"));
        Parent root = loader.load();
        contentPane.getScene().setRoot(root);
    }

    public void logoutButton() throws IOException {
        Boolean ret = Manager.getInstance().logoutButtonAction();
        if(ret){
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/Login.fxml"));
            Parent root = loader.load();
            contentPane.getScene().setRoot(root);
        }
    }

}
