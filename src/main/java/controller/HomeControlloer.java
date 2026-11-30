package controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.BorderPane;
import javafx.scene.Node;
import model.Manager.Manager;

import java.io.IOException;


public class HomeControlloer {

    @FXML
    private BorderPane contentPane;
    private Manager manager=null;

    private <T> T loadPage(String path) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(path));
        Node page = loader.load();
        contentPane.setCenter(page);
        return loader.getController();
    }

    public  void showAdd() throws IOException {
        addController c=loadPage("/view/Add.fxml");
        c.setManger(manager.getInstance());
    }

}
